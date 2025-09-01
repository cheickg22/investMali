package com.investmali.investMali;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.investmali.investMali")
public class InvestMaliApplication {

	public static void main(String[] args) {
		SpringApplication.run(InvestMaliApplication.class, args);
	}

}
