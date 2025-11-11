/**
 * Spring Boot 애플리케이션의 기본적인 'Hello' 메시지를 제공하는 컨트롤러입니다.
 * API 테스트 및 애플리케이션 상태 확인 용도로 사용될 수 있습니다.
 */
package com.example.bookmanager.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * RESTful API 엔드포인트를 정의하는 컨트롤러 클래스입니다.
 * 모든 요청은 "/api" 경로를 기본으로 합니다.
 */
@RestController
@RequestMapping("/api")
public class HelloController {

    /**
     * "/api/hello" GET 요청을 처리하여 간단한 환영 메시지를 반환합니다.
     *
     * @return "Hello from Spring Boot Backend!" 문자열
     */
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot Backend!";
    }
} 