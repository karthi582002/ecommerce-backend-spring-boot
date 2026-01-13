package com.karthi.ecommerce;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLOutput;

@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().directory("./").ignoreIfMalformed().ignoreIfMissing().load();
		System.out.println(System.getProperty("PDB_PASSWORD"));
		System.out.println(System.getProperty("PDB_URL"));

		if(dotenv.get("JWT_SECRET") != null) {
			System.setProperty("JWT_SECRET", dotenv.get("JWT_SECRET"));
		}
		if(dotenv.get("PDB_PASSWORD") != null) {
			System.setProperty("PDB_PASSWORD", dotenv.get("PDB_PASSWORD"));
		}
		if (dotenv.get("PDB_URL") != null) {
			System.setProperty("PDB_URL", dotenv.get("PDB_URL"));
		}
		if (dotenv.get("PDB_USERNAME") != null) {
			System.setProperty("PDB_USERNAME", dotenv.get("PDB_USERNAME"));
		}
		SpringApplication.run(EcommerceApplication.class, args);
	}

}
