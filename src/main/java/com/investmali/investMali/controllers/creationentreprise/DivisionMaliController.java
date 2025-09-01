package com.investmali.investMali.controllers.creationentreprise;

import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import com.investmali.investMali.DTO.request.DivisionRequestDto;
import com.investmali.investMali.model.entreprise.DivisionMali;
import com.investmali.investMali.model.entreprise.TypeDivision;
import com.investmali.investMali.repository.DivisionMaliRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/divisions")
public class DivisionMaliController {

    @Autowired
    private DivisionMaliRepository divisionRepository;

    @GetMapping
    public ResponseEntity<String> getAllDivisions() {
        try {
            List<DivisionMali> divisions = divisionRepository.findAll();
            return ResponseEntity.ok("Found " + divisions.size() + " divisions");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<DivisionMali> getDivisionById(@PathVariable String id) {
        Optional<DivisionMali> division = divisionRepository.findById(id);
        return division.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<DivisionMali> getDivisionByCode(@PathVariable String code) {
        Optional<DivisionMali> division = divisionRepository.findByCode(code);
        return division.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<DivisionMali>> getDivisionsByType(@PathVariable TypeDivision type) {
        List<DivisionMali> divisions = divisionRepository.findByTypeDivision(type);
        return ResponseEntity.ok(divisions);
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<DivisionMali>> getDivisionsByParent(@PathVariable String parentId) {
        List<DivisionMali> divisions = divisionRepository.findByParentId(parentId);
        return ResponseEntity.ok(divisions);
    }

    @GetMapping("/roots")
    public ResponseEntity<List<DivisionMali>> getRootDivisions() {
        List<DivisionMali> divisions = divisionRepository.findRootDivisions();
        return ResponseEntity.ok(divisions);
    }

    @GetMapping("/parent/{parentId}/type/{type}")
    public ResponseEntity<List<DivisionMali>> getDivisionsByParentAndType(
            @PathVariable String parentId, 
            @PathVariable TypeDivision type) {
        List<DivisionMali> divisions = divisionRepository.findByParentIdAndType(parentId, type);
        return ResponseEntity.ok(divisions);
    }

    @PostMapping
    public ResponseEntity<DivisionMali> createDivision(@Valid @RequestBody DivisionRequestDto request) {
        DivisionMali division = new DivisionMali();
        division.setCode(request.getCode());
        division.setNom(request.getNom());
        division.setTypeDivision(request.getTypeDivision());
        
        // Lier le parent soit par parentId, soit par parentCode (plus pratique depuis un fichier tableur)
        if (request.getParentId() != null && !request.getParentId().isEmpty()) {
            Optional<DivisionMali> parent = divisionRepository.findById(request.getParentId());
            parent.ifPresent(division::setParent);
        } else if (request.getParentCode() != null && !request.getParentCode().isEmpty()) {
            Optional<DivisionMali> parentByCode = divisionRepository.findByCode(request.getParentCode());
            parentByCode.ifPresent(division::setParent);
        }
        
        DivisionMali savedDivision = divisionRepository.save(division);
        return ResponseEntity.ok(savedDivision);
    }

    @PostMapping(value = "/import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> importDivisionsCsv(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        int created = 0, updated = 0, lines = 0;

        // cache simple par code pour limiter les hits DB
        Map<String, DivisionMali> cache = new HashMap<>();
        String filename = file.getOriginalFilename() != null ? file.getOriginalFilename().toLowerCase() : "";

        // Route Excel si xls/xlsx
        if (filename.endsWith(".xlsx") || filename.endsWith(".xls")) {
            try {
                ExcelImportStats st = importFromExcel(file, cache);
                created += st.created; updated += st.updated; errors.addAll(st.errors);
            } catch (Exception e) {
                result.put("created", created);
                result.put("updated", updated);
                result.put("errors", List.of("Erreur Excel: " + e.getMessage()));
                return ResponseEntity.badRequest().body(result);
            }
            result.put("created", created);
            result.put("updated", updated);
            result.put("errors", errors);
            return ResponseEntity.ok(result);
        }

        // Sinon, route CSV
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String header = br.readLine(); // première ligne en-têtes
            if (header == null) {
                result.put("created", 0);
                result.put("updated", 0);
                result.put("errors", List.of("Fichier vide"));
                return ResponseEntity.badRequest().body(result);
            }

            // indices des colonnes attendues (codes optionnels)
            String[] heads = header.split(",");
            int iCODE_REGION = indexOf(heads, "CODE_REGION");
            int iREGION = indexOf(heads, "REGION");
            int iCODE_CERCLE = indexOf(heads, "CODE_CERCLE");
            int iCERCLE = indexOf(heads, "CERCLE");
            int iCODE_ARR = indexOf(heads, "CODE_ARRONDISSEMENT");
            int iARR = indexOf(heads, "ARRONDISSEMENT");
            int iCODE_COMMUNE = indexOf(heads, "CODE_COMMUNE");
            int iCOMMUNE = indexOf(heads, "COMMUNE");

            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                if (line.isBlank()) continue;
                String[] cols = line.split(",", -1);
                try {
                    // Region
                    String nomRegion = safe(cols, iREGION);
                    String codeRegion = safe(cols, iCODE_REGION);
                    if (codeRegion.isBlank() && !nomRegion.isBlank()) {
                        codeRegion = ensureUniqueCode(cache, generateCode(null, nomRegion, TypeDivision.REGION));
                    }
                    if (!codeRegion.isBlank() && !nomRegion.isBlank()) {
                        UpsertResult r = upsertDivision(cache, codeRegion, nomRegion, TypeDivision.REGION, null);
                        created += r.created; updated += r.updated;
                    }

                    // Cercle
                    String nomCercle = safe(cols, iCERCLE);
                    String codeCercle = safe(cols, iCODE_CERCLE);
                    if (codeCercle.isBlank() && !nomCercle.isBlank()) {
                        codeCercle = ensureUniqueCode(cache, generateCode(codeRegion, nomCercle, TypeDivision.CERCLE));
                    }
                    if (!codeCercle.isBlank() && !nomCercle.isBlank()) {
                        UpsertResult r = upsertDivision(cache, codeCercle, nomCercle, TypeDivision.CERCLE, codeRegion);
                        created += r.created; updated += r.updated;
                    }

                    // Arrondissement (optionnel)
                    String nomArr = safe(cols, iARR);
                    String codeArr = safe(cols, iCODE_ARR);
                    if (codeArr.isBlank() && !nomArr.isBlank()) {
                        codeArr = ensureUniqueCode(cache, generateCode(codeCercle, nomArr, TypeDivision.ARRONDISSEMENT));
                    }
                    if (!codeArr.isBlank() && !nomArr.isBlank()) {
                        UpsertResult r = upsertDivision(cache, codeArr, nomArr, TypeDivision.ARRONDISSEMENT, codeCercle);
                        created += r.created; updated += r.updated;
                    }

                    // Commune (parent = arrondissement si présent, sinon cercle)
                    String nomComm = safe(cols, iCOMMUNE);
                    String codeComm = safe(cols, iCODE_COMMUNE);
                    if (codeComm.isBlank() && !nomComm.isBlank()) {
                        String parentForComm = !safe(cols, iCODE_ARR).isBlank() || !nomArr.isBlank() ? codeArr : codeCercle;
                        codeComm = ensureUniqueCode(cache, generateCode(parentForComm, nomComm, TypeDivision.COMMUNE));
                    }
                    if (!codeComm.isBlank() && !nomComm.isBlank()) {
                        String parentForComm = !codeArr.isBlank() ? codeArr : codeCercle;
                        UpsertResult r = upsertDivision(cache, codeComm, nomComm, TypeDivision.COMMUNE, parentForComm);
                        created += r.created; updated += r.updated;
                    }
                } catch (Exception ex) {
                    errors.add("Ligne " + lines + ": " + ex.getMessage());
                }
            }

        } catch (Exception e) {
            result.put("created", created);
            result.put("updated", updated);
            result.put("errors", List.of("Erreur de lecture: " + e.getMessage()));
            return ResponseEntity.badRequest().body(result);
        }

        result.put("created", created);
        result.put("updated", updated);
        result.put("errors", errors);
        return ResponseEntity.ok(result);
    }

    private static class ExcelImportStats { int created; int updated; List<String> errors = new ArrayList<>(); }

    private ExcelImportStats importFromExcel(MultipartFile file, Map<String, DivisionMali> cache) throws Exception {
        ExcelImportStats stats = new ExcelImportStats();
        try (org.apache.poi.ss.usermodel.Workbook wb = org.apache.poi.ss.usermodel.WorkbookFactory.create(file.getInputStream())) {
            org.apache.poi.ss.usermodel.Sheet sheet = wb.getNumberOfSheets() > 0 ? wb.getSheetAt(0) : null;
            if (sheet == null) throw new IllegalArgumentException("Feuille Excel vide");

            // Lire l'en-tête
            org.apache.poi.ss.usermodel.Row header = sheet.getRow(0);
            if (header == null) throw new IllegalArgumentException("En-tête Excel manquante");
            Map<String,Integer> idx = new HashMap<>();
            for (int c = 0; c < header.getLastCellNum(); c++) {
                String h = getCellString(header.getCell(c));
                if (h != null && !h.isBlank()) idx.put(h.trim().toUpperCase(), c);
            }

            int rLast = sheet.getLastRowNum();
            for (int r = 1; r <= rLast; r++) {
                org.apache.poi.ss.usermodel.Row row = sheet.getRow(r);
                if (row == null) continue;
                try {
                    String region = getCellStringByKey(row, idx, "REGION");
                    String cercle = getCellStringByKey(row, idx, "CERCLE");
                    String arr = getCellStringByKey(row, idx, "ARRONDISSEMENT");
                    String commune = getCellStringByKey(row, idx, "COMMUNE");

                    String codeRegion = getCellStringByKey(row, idx, "CODE_REGION");
                    String codeCercle = getCellStringByKey(row, idx, "CODE_CERCLE");
                    String codeArr = getCellStringByKey(row, idx, "CODE_ARRONDISSEMENT");
                    String codeComm = getCellStringByKey(row, idx, "CODE_COMMUNE");

                    // Générer codes si absents
                    if ((codeRegion == null || codeRegion.isBlank()) && region != null && !region.isBlank())
                        codeRegion = ensureUniqueCode(cache, generateCode(null, region, TypeDivision.REGION));
                    if ((codeCercle == null || codeCercle.isBlank()) && cercle != null && !cercle.isBlank())
                        codeCercle = ensureUniqueCode(cache, generateCode(codeRegion, cercle, TypeDivision.CERCLE));
                    if ((codeArr == null || codeArr.isBlank()) && arr != null && !arr.isBlank())
                        codeArr = ensureUniqueCode(cache, generateCode(codeCercle, arr, TypeDivision.ARRONDISSEMENT));
                    if ((codeComm == null || codeComm.isBlank()) && commune != null && !commune.isBlank()) {
                        String parentForComm = (codeArr != null && !codeArr.isBlank()) ? codeArr : codeCercle;
                        codeComm = ensureUniqueCode(cache, generateCode(parentForComm, commune, TypeDivision.COMMUNE));
                    }

                    if (region != null && !region.isBlank() && codeRegion != null && !codeRegion.isBlank()) {
                        UpsertResult ur = upsertDivision(cache, codeRegion, region, TypeDivision.REGION, null);
                        stats.created += ur.created; stats.updated += ur.updated;
                    }
                    if (cercle != null && !cercle.isBlank() && codeCercle != null && !codeCercle.isBlank()) {
                        UpsertResult ur = upsertDivision(cache, codeCercle, cercle, TypeDivision.CERCLE, codeRegion);
                        stats.created += ur.created; stats.updated += ur.updated;
                    }
                    if (arr != null && !arr.isBlank() && codeArr != null && !codeArr.isBlank()) {
                        UpsertResult ur = upsertDivision(cache, codeArr, arr, TypeDivision.ARRONDISSEMENT, codeCercle);
                        stats.created += ur.created; stats.updated += ur.updated;
                    }
                    if (commune != null && !commune.isBlank() && codeComm != null && !codeComm.isBlank()) {
                        String parentForComm = (codeArr != null && !codeArr.isBlank()) ? codeArr : codeCercle;
                        UpsertResult ur = upsertDivision(cache, codeComm, commune, TypeDivision.COMMUNE, parentForComm);
                        stats.created += ur.created; stats.updated += ur.updated;
                    }
                } catch (Exception ex) {
                    stats.errors.add("Ligne " + (r+1) + ": " + ex.getMessage());
                }
            }
        }
        return stats;
    }

    private String getCellStringByKey(org.apache.poi.ss.usermodel.Row row, Map<String,Integer> idx, String key) {
        Integer i = idx.get(key);
        if (i == null) return null;
        return getCellString(row.getCell(i));
    }

    private String getCellString(org.apache.poi.ss.usermodel.Cell cell) {
        if (cell == null) return null;
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> {
                double d = cell.getNumericCellValue();
                long l = (long) d;
                if (Math.abs(d - l) < 1e-9) yield Long.toString(l);
                yield Double.toString(d);
            }
            case BOOLEAN -> Boolean.toString(cell.getBooleanCellValue());
            case FORMULA -> {
                try { yield cell.getStringCellValue().trim(); }
                catch (Exception e) { yield Double.toString(cell.getNumericCellValue()); }
            }
            default -> null;
        };
    }

    private static int indexOf(String[] heads, String key) {
        for (int i = 0; i < heads.length; i++) {
            if (key.equalsIgnoreCase(heads[i].trim())) return i;
        }
        return -1; // non trouvé
    }

    private static String safe(String[] cols, int idx) {
        if (idx < 0 || idx >= cols.length) return "";
        return cols[idx].trim();
    }

    private static class UpsertResult { int created; int updated; }

    private String generateCode(String parentCode, String name, TypeDivision type) {
        String base = sanitize(name);
        if (base.isBlank()) base = type.name();
        String code = (parentCode == null || parentCode.isBlank()) ? base : (parentCode + "_" + base);
        if (code.length() > 64) code = code.substring(0, 64);
        return code;
    }

    private String ensureUniqueCode(Map<String, DivisionMali> cache, String candidate) {
        String code = candidate;
        int suffix = 1;
        while (existsByCode(cache, code)) {
            String tryCode = candidate;
            String sfx = "_" + suffix;
            if (tryCode.length() + sfx.length() > 64) {
                tryCode = tryCode.substring(0, Math.max(1, 64 - sfx.length()));
            }
            code = tryCode + sfx;
            suffix++;
        }
        return code;
    }

    private boolean existsByCode(Map<String, DivisionMali> cache, String code) {
        if (cache.containsKey(code)) return true;
        return divisionRepository.findByCode(code).isPresent();
    }

    private String sanitize(String input) {
        String up = input.toUpperCase();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < up.length(); i++) {
            char c = up.charAt(i);
            if ((c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) sb.append(c);
            else if (c == ' ' || c == '-' || c == '_' ) sb.append('_');
        }
        String out = sb.toString().replaceAll("_+", "_");
        if (out.startsWith("_")) out = out.substring(1);
        if (out.endsWith("_")) out = out.substring(0, out.length()-1);
        if (out.isBlank()) out = "DIV";
        return out;
    }

    private UpsertResult upsertDivision(Map<String, DivisionMali> cache, String code, String nom, TypeDivision type, String parentCode) {
        UpsertResult res = new UpsertResult();
        DivisionMali existing = cache.get(code);
        if (existing == null) {
            existing = divisionRepository.findByCode(code).orElse(null);
            if (existing != null) cache.put(code, existing);
        }

        if (existing == null) {
            DivisionMali div = new DivisionMali();
            div.setCode(code);
            div.setNom(nom);
            div.setTypeDivision(type);
            if (parentCode != null && !parentCode.isBlank()) {
                DivisionMali parent = cache.computeIfAbsent(parentCode, c -> divisionRepository.findByCode(c).orElse(null));
                if (parent != null) div.setParent(parent);
            }
            DivisionMali saved = divisionRepository.save(div);
            cache.put(code, saved);
            res.created = 1;
        } else {
            boolean needUpdate = false;
            if (!nom.equals(existing.getNom())) { existing.setNom(nom); needUpdate = true; }
            if (existing.getTypeDivision() != type) { existing.setTypeDivision(type); needUpdate = true; }
            if (parentCode != null && !parentCode.isBlank()) {
                DivisionMali parent = cache.computeIfAbsent(parentCode, c -> divisionRepository.findByCode(c).orElse(null));
                if (parent != null && (existing.getParent() == null || !parent.getCode().equals(existing.getParent().getCode()))) {
                    existing.setParent(parent);
                    needUpdate = true;
                }
            }
            if (needUpdate) {
                DivisionMali saved = divisionRepository.save(existing);
                cache.put(code, saved);
                res.updated = 1;
            }
        }
        return res;
    }

    @GetMapping("/cercles/{cercleId}/arrondissements")
    public ResponseEntity<List<DivisionMali>> getArrondissementsByCercle(@PathVariable String cercleId) {
        List<DivisionMali> arrondissements = divisionRepository.findByParentIdAndType(cercleId, TypeDivision.ARRONDISSEMENT);
        return ResponseEntity.ok(arrondissements);
    }

    @GetMapping("/arrondissements/{arrondissementId}/communes")
    public ResponseEntity<List<DivisionMali>> getCommunesByArrondissement(@PathVariable String arrondissementId) {
        List<DivisionMali> communes = divisionRepository.findByParentIdAndType(arrondissementId, TypeDivision.COMMUNE);
        return ResponseEntity.ok(communes);
    }
}
