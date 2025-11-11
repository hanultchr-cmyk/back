/**
 * 도서 정보 관리를 위한 비즈니스 로직을 정의하는 서비스 인터페이스입니다.
 * 도서 데이터에 대한 CRUD 연산 및 특정 비즈니스 규칙을 포함합니다.
 */
package com.example.bookmanager.api.service;

import com.example.bookmanager.api.entity.Book;
// import java.util.Map; // Map 더 이상 필요 없음

import java.util.List;

/**
 * 도서 관련 비즈니스 로직 처리를 위한 서비스 인터페이스입니다.
 * 컨트롤러와 리포지토리 사이의 중간 계층 역할을 수행합니다.
 */
public interface BookService {

    /**
     * 시스템에 등록된 모든 도서 목록을 반환합니다.
     *
     * @return 도서 엔티티의 리스트
     */
    List<Book> getAllBooks();

    /**
     * 주어진 ID에 해당하는 도서 정보를 반환합니다.
     *
     * @param id 조회할 도서의 고유 ID
     * @return 해당 ID의 도서 엔티티. 없을 경우 예외 발생 가능 (구현에 따라 다름)
     */
    Book getBookById(Long id);

    /**
     * 주어진 제목을 포함하는 도서 목록을 검색하여 반환합니다.
     *
     * @param title 검색할 도서 제목 또는 제목의 일부
     * @return 제목 검색 조건에 맞는 도서 엔티티의 리스트
     */
    List<Book> getBooksByTitle(String title);

    /**
     * 새로운 도서 정보를 시스템에 등록합니다.
     *
     * @param book 등록할 도서 정보가 담긴 엔티티
     * @return 성공적으로 등록된 도서 엔티티 (ID 포함)
     */
    Book createBook(Book book);

    /**
     * 기존 도서 정보를 주어진 정보로 업데이트합니다.
     *
     * @param id 업데이트할 도서의 고유 ID
     * @param bookDetails 업데이트할 내용을 담고 있는 도서 엔티티
     * @return 성공적으로 업데이트된 도서 엔티티
     */
    Book updateBook(Long id, Book bookDetails);

    /**
     * 주어진 ID에 해당하는 도서 정보를 시스템에서 삭제합니다.
     *
     * @param id 삭제할 도서의 고유 ID
     */
    void deleteBook(Long id);

    /**
     * 특정 도서의 표지 이미지 URL을 업데이트합니다.
     *
     * @param id 표지 이미지 URL을 업데이트할 도서의 고유 ID
     * @param coverImageUrl 새로운 표지 이미지 URL 문자열
     * @return 성공적으로 업데이트된 도서 엔티티
     */
    Book updateCoverUrl(Long id, String coverImageUrl);
} 