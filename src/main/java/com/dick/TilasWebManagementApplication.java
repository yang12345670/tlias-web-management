package com.dick;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan(basePackages = "com.dick") // 扫描你写的 TokenFilter
public class TilasWebManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(TilasWebManagementApplication.class, args);
	}
}
