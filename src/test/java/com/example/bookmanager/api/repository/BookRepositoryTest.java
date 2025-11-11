package com.example.bookmanager.api.repository;

import com.example.bookmanager.api.entity.Book;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
// import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager; // 필요한 경우 사용

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest // JPA 관련 컴포넌트만 테스트. 인메모리 DB 자동 설정 (보통 H2)
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    // TestEntityManager는 데이터를 준비하거나 flush, clear 등을 직접 제어할 때 유용합니다.
    // @Autowired
    // private TestEntityManager entityManager;

    @Test
    @DisplayName("새로운 책을 저장하면 ID가 생성되고 해당 ID로 조회되어야 한다")
    void saveAndFindByIdTest() {
        // given
        Book newBook = new Book();
        newBook.setTitle("JPA 프로그래밍");
        newBook.setContent("자바 ORM 표준 JPA 프로그래밍 기본편");
        newBook.setCoverImageUrl("http://example.com/jpa-cover.jpg");
        // createdAt, updatedAt은 @PrePersist, @PreUpdate에 의해 자동 설정됩니다.

        // when
        Book savedBook = bookRepository.save(newBook);
        Optional<Book> foundBookOptional = bookRepository.findById(savedBook.getId());

        // then
        assertThat(savedBook.getId()).isNotNull(); // ID가 생성되었는지 확인
        assertThat(foundBookOptional).isPresent(); // 조회 결과가 있는지 확인
        foundBookOptional.ifPresent(foundBook -> {
            assertThat(foundBook.getTitle()).isEqualTo("JPA 프로그래밍");
            assertThat(foundBook.getContent()).isEqualTo("자바 ORM 표준 JPA 프로그래밍 기본편");
            assertThat(foundBook.getCoverImageUrl()).isEqualTo("http://example.com/jpa-cover.jpg");
            assertThat(foundBook.getCreatedAt()).isNotNull();
            assertThat(foundBook.getUpdatedAt()).isNotNull();
        });
    }

    @Test
    @DisplayName("findByTitleContainingIgnoreCase는 제목에 키워드가 포함된 책들을 대소문자 구분 없이 반환해야 한다")
    void findByTitleContainingIgnoreCaseTest() {
        // given
        Book book1 = new Book(null, "Spring Boot Quick Start", "스프링 부트 기본", "url1", null, null);
        Book book2 = new Book(null, "Learning SPRING Security", "스프링 시큐리티 학습", "url2", null, null);
        Book book3 = new Book(null, "Another Awesome Book", "다른 멋진 책", "url3", null, null);

        bookRepository.save(book1);
        bookRepository.save(book2);
        bookRepository.save(book3);

        // when
        List<Book> booksContainingSpring = bookRepository.findByTitleContainingIgnoreCase("spring");
        List<Book> booksContainingBoot = bookRepository.findByTitleContainingIgnoreCase("boot");
        List<Book> booksContainingBook = bookRepository.findByTitleContainingIgnoreCase("book");

        // then
        assertThat(booksContainingSpring).hasSize(2);
        assertThat(booksContainingSpring).extracting(Book::getTitle).containsExactlyInAnyOrder("Spring Boot Quick Start", "Learning SPRING Security");

        assertThat(booksContainingBoot).hasSize(1);
        assertThat(booksContainingBoot.get(0).getTitle()).isEqualTo("Spring Boot Quick Start");
        
        assertThat(booksContainingBook).hasSize(1);
        assertThat(booksContainingBook.get(0).getTitle()).isEqualTo("Another Awesome Book");
    }

    @Test
    @DisplayName("책을 저장하고 삭제하면 해당 책이 조회되지 않아야 한다")
    void saveAndDeleteBookTest() {
        // given
        Book bookToDelete = new Book();
        bookToDelete.setTitle("To Be Deleted");
        bookToDelete.setContent("This book will be deleted.");
        Book savedBook = bookRepository.save(bookToDelete);
        Long bookId = savedBook.getId();

        // when
        bookRepository.deleteById(bookId);
        Optional<Book> foundBookOptional = bookRepository.findById(bookId);

        // then
        assertThat(foundBookOptional).isNotPresent(); // 삭제 후 조회되지 않아야 함
    }
} 