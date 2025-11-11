/**
 * 도서 정보 관리를 위한 RESTful API 엔드포인트를 제공하는 컨트롤러입니다.
 * 도서의 CRUD (생성, 조회, 수정, 삭제) 작업을 처리하며, 표지 이미지 URL 업데이트 기능도 포함합니다.
 */
package com.example.bookmanager.api.controller;

import com.example.bookmanager.api.dto.CoverImageUpdateRequest;
import com.example.bookmanager.api.entity.Book;
import com.example.bookmanager.api.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 도서 관련 HTTP 요청을 처리하는 REST 컨트롤러입니다.
 * "/api/books" 경로로 들어오는 요청을 담당합니다.
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    /**
     * BookService에 대한 의존성 주입을 위한 생성자입니다.
     * @param bookService 도서 관련 비즈니스 로직을 처리하는 서비스
     */
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * 새 도서 정보를 생성합니다.
     * HTTP POST 요청을 "/api/books" 경로로 받아 처리합니다.
     *
     * @param book 요청 본문에 포함된 생성할 도서 정보 (JSON 형식)
     * @return 생성된 도서 정보와 HTTP 상태 코드 201 (Created)
     */
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book createdBook = bookService.createBook(book);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }

    /**
     * 모든 도서 목록을 조회하거나, 제목으로 특정 도서를 검색합니다.
     * HTTP GET 요청을 "/api/books" 경로로 받아 처리합니다.
     *
     * @param title (선택 사항) 검색할 도서 제목
     * @return 조회된 도서 목록과 HTTP 상태 코드 200 (OK)
     */
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(@RequestParam(required = false) String title) {
        List<Book> books;
        if (title != null && !title.isEmpty()) {
            books = bookService.getBooksByTitle(title);
        } else {
            books = bookService.getAllBooks();
        }
        return ResponseEntity.ok(books);
    }

    /**
     * 특정 ID를 가진 도서 정보를 조회합니다.
     * HTTP GET 요청을 "/api/books/{id}" 경로로 받아 처리합니다.
     *
     * @param id 조회할 도서의 ID
     * @return 조회된 도서 정보와 HTTP 상태 코드 200 (OK)
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    /**
     * 특정 ID를 가진 도서 정보를 수정합니다.
     * HTTP PUT 요청을 "/api/books/{id}" 경로로 받아 처리합니다.
     *
     * @param id 수정할 도서의 ID
     * @param bookDetails 요청 본문에 포함된 수정할 도서 정보 (JSON 형식)
     * @return 수정된 도서 정보와 HTTP 상태 코드 200 (OK)
     */
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        Book updatedBook = bookService.updateBook(id, bookDetails);
        return ResponseEntity.ok(updatedBook);
    }

    /**
     * 특정 ID를 가진 도서 정보를 삭제합니다.
     * HTTP DELETE 요청을 "/api/books/{id}" 경로로 받아 처리합니다.
     *
     * @param id 삭제할 도서의 ID
     * @return HTTP 상태 코드 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 특정 ID를 가진 도서의 표지 이미지 URL을 수정합니다.
     * HTTP POST 요청을 "/api/books/{id}/update-cover-url" 경로로 받아 처리합니다.
     *
     * @param id 표지 이미지 URL을 수정할 도서의 ID
     * @param request 요청 본문에 포함된 새로운 표지 이미지 URL 정보 (JSON 형식)
     * @return 표지 이미지 URL이 수정된 도서 정보와 HTTP 상태 코드 200 (OK)
     */
    @PostMapping("/{id}/update-cover-url")
    public ResponseEntity<Book> updateCoverUrl(@PathVariable Long id, @RequestBody CoverImageUpdateRequest request) {
        Book updatedBook = bookService.updateCoverUrl(id, request.getCoverImageUrl());
        return ResponseEntity.ok(updatedBook);
    }
} 