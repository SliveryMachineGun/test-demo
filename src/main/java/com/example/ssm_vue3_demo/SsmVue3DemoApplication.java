package com.example.ssm_vue3_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@MapperScan("com.example.ssm_vue3_demo.mapper")
@SpringBootApplication
public class SsmVue3DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SsmVue3DemoApplication.class, args);
	}

}
