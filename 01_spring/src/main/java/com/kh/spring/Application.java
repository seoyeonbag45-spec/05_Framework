package com.kh.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * @SpringBootApplication 어노테이션
 * => @Configuration          : 이 클래스 설정 클래스
 *  +@EnableAutoConfiguration : Spring Boot 의 자동 설정 기능 활성화
 *  +@ComponenetScan          : 이 클래스가 위치한 패키지  (및 하뤼 패키지)에서
 *                             @Component, @Controller 등 자동으로 찾아서 Bean 으로 등록
 * 
 */

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
