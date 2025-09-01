package com.investmali.investMali.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.investmali.investMali.model.entreprise.DivisionMali;
import com.investmali.investMali.model.entreprise.TypeDivision;

@Repository
public interface DivisionMaliRepository extends JpaRepository<DivisionMali, String> {
    
    List<DivisionMali> findByTypeDivision(TypeDivision typeDivision);
    
    Optional<DivisionMali> findByCode(String code);
    
    List<DivisionMali> findByParentId(String parentId);
    
    @Query("SELECT d FROM DivisionMali d WHERE d.parent IS NULL")
    List<DivisionMali> findRootDivisions();
    
    @Query("SELECT d FROM DivisionMali d WHERE d.parent.id = :parentId AND d.typeDivision = :type")
    List<DivisionMali> findByParentIdAndType(@Param("parentId") String parentId, @Param("type") TypeDivision type);
}