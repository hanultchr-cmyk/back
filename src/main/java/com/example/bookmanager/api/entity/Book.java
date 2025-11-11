/**
 * 데이터베이스의 'books' 테이블과 매핑되는 도서 엔티티 클래스입니다.
 * JPA(Java Persistence API)를 사용하여 객체-관계 매핑(ORM)을 정의합니다.
 * Lombok 라이브러리를 사용하여 Getter, Setter, 생성자 등의 반복적인 코드를 줄였습니다.
 */
package com.example.bookmanager.api.entity;

import jakarta.persistence.*; // JPA 어노테이션 (javax.persistence에서 jakarta.persistence로 변경됨)
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 도서 정보를 나타내는 JPA 엔티티입니다.
 * {@code @Data} Lombok 어노테이션은 {@code @Getter}, {@code @Setter}, {@code @ToString}, 
 * {@code @EqualsAndHashCode}, {@code @RequiredArgsConstructor}를 자동으로 생성합니다.
 * {@code @NoArgsConstructor}는 파라미터 없는 기본 생성자를 생성합니다.
 * {@code @AllArgsConstructor}는 모든 필드를 파라미터로 받는 생성자를 생성합니다.
 */
@Entity
@Table(name = "books") // 데이터베이스 테이블 이름을 'books'로 지정
@Data 
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    /**
     * 도서의 고유 식별자(Primary Key)입니다.
     * {@code @GeneratedValue(strategy = GenerationType.IDENTITY)}는 데이터베이스가 ID를 자동으로 생성하고 관리하도록 합니다.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 도서의 제목입니다.
     * {@code @Column(nullable = false)}는 이 필드가 null 값을 가질 수 없음을 나타냅니다.
     */
    @Column(nullable = false)
    private String title;

    /**
     * 도서의 내용 또는 설명입니다.
     * {@code @Column(columnDefinition = "TEXT")}는 데이터베이스에서 TEXT 타입으로 매핑되도록 지정하며, 긴 문자열을 저장할 수 있습니다.
     * {@code nullable = false}는 이 필드가 null 값을 가질 수 없음을 나타냅니다.
     */
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    /**
     * 도서 표지 이미지의 URL입니다.
     * {@code @Column(name = "cover_image_url")}는 데이터베이스 컬럼명을 'cover_image_url'로 지정합니다.
     * {@code columnDefinition = "TEXT"}는 긴 URL을 저장할 수 있도록 합니다.
     */
    @Column(name = "cover_image_url", columnDefinition = "TEXT")
    private String coverImageUrl;

    /**
     * 도서 정보가 생성된 시간입니다.
     * {@code @Column(name = "created_at", updatable = false)}는 데이터베이스 컬럼명을 'created_at'으로 지정하고,
     * 한 번 생성된 후에는 업데이트되지 않도록 설정합니다.
     */
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    /**
     * 도서 정보가 마지막으로 수정된 시간입니다.
     * {@code @Column(name = "updated_at")}는 데이터베이스 컬럼명을 'updated_at'으로 지정합니다.
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * 엔티티가 영속화되기 전 (INSERT SQL 실행 전) 호출되는 JPA 생명주기 콜백 메소드입니다.
     * 생성 시간(createdAt)과 수정 시간(updatedAt)을 현재 시간으로 초기화합니다.
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    /**
     * 엔티티가 업데이트되기 전 (UPDATE SQL 실행 전) 호출되는 JPA 생명주기 콜백 메소드입니다.
     * 수정 시간(updatedAt)을 현재 시간으로 갱신합니다.
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
} 