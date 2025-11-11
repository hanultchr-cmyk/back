/**
 * 애플리케이션에서 특정 리소스를 찾을 수 없을 때 발생하는 커스텀 예외 클래스입니다.
 * 이 예외가 컨트롤러 레벨까지 전파되면 HTTP 404 (Not Found) 상태 코드를 반환하도록 {@link ResponseStatus} 어노테이션이 설정되어 있습니다.
 */
package com.example.bookmanager.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * 요청된 리소스를 찾을 수 없을 경우 발생하는 런타임 예외입니다.
 * <p>
 * 예를 들어, 존재하지 않는 ID로 도서를 조회하려고 할 때 이 예외를 사용할 수 있습니다.
 * {@code @ResponseStatus(HttpStatus.NOT_FOUND)} 어노테이션에 의해
 * 이 예외가 처리되지 않고 컨트롤러 밖으로 던져지면, 클라이언트에게 HTTP 404 응답이 자동으로 전송됩니다.
 * </p>
 */
@ResponseStatus(HttpStatus.NOT_FOUND) // 이 예외는 HTTP 404 상태 코드와 매핑됩니다.
public class ResourceNotFoundException extends RuntimeException {

    /**
     * 지정된 상세 메시지를 사용하여 새로운 {@code ResourceNotFoundException}을 생성합니다.
     *
     * @param message 예외에 대한 상세 메시지. {@link #getMessage()} 메소드를 통해 접근 가능합니다.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * 지정된 상세 메시지와 원인(cause)을 사용하여 새로운 {@code ResourceNotFoundException}을 생성합니다.
     * <p>참고: {@code cause}와 관련된 메시지는 이 예외의 상세 메시지에 자동으로 통합되지 않습니다.</p>
     *
     * @param message 예외에 대한 상세 메시지. {@link #getMessage()} 메소드를 통해 접근 가능합니다.
     * @param cause 이 예외의 원인이 되는 예외. (null 값이 허용되며, 원인이 존재하지 않거나 알 수 없음을 나타냅니다.)
     *              {@link #getCause()} 메소드를 통해 접근 가능합니다.
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
} 