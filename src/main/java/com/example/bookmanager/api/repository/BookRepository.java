/**
 * 도서 엔티티({@link Book})에 대한 데이터 접근 계층(DAL)을 정의하는 리포지토리 인터페이스입니다.
 * Spring Data JPA의 {@link JpaRepository}를 확장하여 기본적인 CRUD 연산 및 페이징, 정렬 기능을 제공받습니다.
 */
package com.example.bookmanager.api.repository;

import com.example.bookmanager.api.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * {@link Book} 엔티티를 위한 Spring Data JPA 리포지토리입니다.
 * {@link JpaRepository}를 상속함으로써 기본적인 CRUD 메소드(save, findById, findAll, delete 등)를 자동으로 제공받습니다.
 * {@code @Repository} 어노테이션은 {@link JpaRepository}를 확장하는 인터페이스에서는 선택 사항이지만,
 * 명시적으로 이 인터페이스가 리포지토리 역할을 함을 나타내기 위해 추가할 수 있습니다.
 */
@Repository 
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * 도서 제목에 특정 키워드가 포함된 모든 도서를 대소문자 구분 없이 검색합니다.
     * 이 메소드는 JPQL(Java Persistence Query Language)을 사용하여 구현되었습니다.
     *
     * @param titleKeyword 검색할 도서 제목의 키워드
     * @return 키워드를 포함하는 도서 엔티티의 리스트. 결과가 없으면 빈 리스트를 반환합니다.
     */
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :titleKeyword, '%'))")
    List<Book> findByTitleContainingIgnoreCase(@Param("titleKeyword") String titleKeyword);

    // 필요에 따라 제목, 저자, ISBN 등 다양한 조건으로 도서를 검색하는 커스텀 쿼리 메소드를 추가할 수 있습니다.
    // 예: List<Book> findByAuthor(String author);
    // 예: Optional<Book> findByIsbn(String isbn);
} 