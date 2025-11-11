/**
 * 애플리케이션 전역에서 발생하는 예외를 처리하는 클래스입니다.
 * {@link ControllerAdvice} 어노테이션을 사용하여 모든 컨트롤러에서 발생하는 특정 예외들을 이곳에서 중앙 집중적으로 관리합니다.
 */
package com.example.bookmanager.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 애플리케이션 전반에 걸쳐 발생하는 예외를 일관된 방식으로 처리하기 위한 핸들러입니다.
 * {@code @ControllerAdvice}는 이 클래스가 모든 컨트롤러에 대한 공통적인 예외 처리 로직을 제공함을 나타냅니다.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * {@link ResourceNotFoundException} 타입의 예외를 처리합니다.
     * 이 예외가 발생하면 HTTP 404 (Not Found) 상태 코드와 함께 오류 세부 정보를 JSON 형식으로 응답합니다.
     *
     * @param ex 발생한 {@link ResourceNotFoundException} 객체
     * @param request 현재 웹 요청에 대한 정보
     * @return 오류 정보를 담은 {@link ResponseEntity} 객체
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> handleResourceNotFoundException(
            ResourceNotFoundException ex, WebRequest request) {
        
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", HttpStatus.NOT_FOUND.getReasonPhrase());
        body.put("message", ex.getMessage());
        body.put("path", request.getDescription(false).replace("uri=", ""));

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    /**
     * {@link IllegalArgumentException} 타입의 예외를 처리합니다.
     * 이 예외가 발생하면 HTTP 400 (Bad Request) 상태 코드와 함께 오류 세부 정보를 JSON 형식으로 응답합니다.
     * 예: 서비스 레이어에서 유효하지 않은 URL 형식 등으로 인해 발생할 수 있습니다.
     *
     * @param ex 발생한 {@link IllegalArgumentException} 객체
     * @param request 현재 웹 요청에 대한 정보
     * @return 오류 정보를 담은 {@link ResponseEntity} 객체
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgumentException(
            IllegalArgumentException ex, WebRequest request) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("error", HttpStatus.BAD_REQUEST.getReasonPhrase());
        body.put("message", ex.getMessage());
        body.put("path", request.getDescription(false).replace("uri=", ""));

        // 개발 환경에서는 스택 트레이스를 콘솔에 출력하여 디버깅에 도움을 줄 수 있습니다.
        // 프로덕션 환경에서는 로깅 프레임워크(예: SLF4J, Logback)를 사용하여 로그 파일에 기록하는 것이 좋습니다.
        ex.printStackTrace(); 

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    /**
     * 위에서 명시적으로 처리되지 않은 모든 {@link Exception} 타입의 예외를 처리하는 일반적인 핸들러입니다.
     * 이 예외가 발생하면 HTTP 500 (Internal Server Error) 상태 코드와 함께 오류 세부 정보를 JSON 형식으로 응답합니다.
     * 가장 마지막에 위치하여 다른 특정 예외 핸들러에서 놓친 예외들을 처리하는 역할을 합니다.
     *
     * @param ex 발생한 {@link Exception} 객체
     * @param request 현재 웹 요청에 대한 정보
     * @return 오류 정보를 담은 {@link ResponseEntity} 객체
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGlobalException(
            Exception ex, WebRequest request) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.put("error", HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        // 사용자에게 너무 상세한 내부 오류 메시지 대신 일반적인 메시지를 보여주는 것이 좋을 수 있습니다.
        // ex.getMessage()는 내부적인 오류 스택을 포함할 수 있어 보안상 민감할 수 있습니다.
        body.put("message", "An unexpected internal server error occurred. Please try again later."); 
        body.put("path", request.getDescription(false).replace("uri=", ""));
        
        // 개발 환경에서는 스택 트레이스를 콘솔에 출력하여 디버깅에 도움을 줄 수 있습니다.
        // 프로덕션 환경에서는 로깅 프레임워크(예: SLF4J, Logback)를 사용하여 심각도 높은 로그로 기록하는 것이 좋습니다.
        // 민감한 정보가 로그에 포함되지 않도록 주의해야 합니다.
        System.err.println("Unhandled Exception: " + ex.getMessage());
        ex.printStackTrace();

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
} 