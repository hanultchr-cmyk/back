/**
 * 도서의 표지 이미지 URL 업데이트 요청 시 사용되는 데이터 전송 객체(DTO)입니다.
 * 클라이언트로부터 새로운 표지 이미지 URL을 받아 서버로 전달하는 역할을 합니다.
 */
package com.example.bookmanager.api.dto;

/**
 * 도서 표지 이미지 URL 업데이트를 위한 요청 데이터를 담는 클래스입니다.
 * <p>
 * 이 클래스는 {@code coverImageUrl} 필드 하나만을 가집니다.
 * Lombok의 {@code @Data}, {@code @Getter}, {@code @Setter}, {@code @NoArgsConstructor}, {@code @AllArgsConstructor}
 * 어노테이션을 사용하면 Getter, Setter, 생성자 등을 자동으로 생성하여 코드를 더 간결하게 만들 수 있습니다.
 * 여기서는 명시적인 이해를 돕기 위해 직접 Getter, Setter 및 생성자를 정의했습니다.
 * </p>
 */
public class CoverImageUpdateRequest {
    private String coverImageUrl;

    /**
     * 기본 생성자입니다.
     * Jackson 등 JSON 직렬화/역직렬화 라이브러리에서 객체 생성 시 사용될 수 있습니다.
     */
    public CoverImageUpdateRequest() {
    }

    /**
     * 모든 필드를 초기화하는 생성자입니다.
     *
     * @param coverImageUrl 업데이트할 새로운 표지 이미지 URL
     */
    public CoverImageUpdateRequest(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }

    /**
     * 현재 설정된 표지 이미지 URL을 반환합니다.
     *
     * @return 표지 이미지 URL 문자열
     */
    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    /**
     * 새로운 표지 이미지 URL을 설정합니다.
     *
     * @param coverImageUrl 설정할 표지 이미지 URL 문자열
     */
    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }
} 