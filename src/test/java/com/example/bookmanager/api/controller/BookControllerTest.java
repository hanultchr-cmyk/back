package com.example.bookmanager.api.controller;

import com.example.bookmanager.api.entity.Book;
import com.example.bookmanager.api.exception.ResourceNotFoundException;
import com.example.bookmanager.api.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class) // BookController만 테스트, GlobalExceptionHandler도 자동 스캔
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper; // JSON 직렬화/역직렬화

    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        book1 = new Book();
        book1.setTitle("Test Book 1");
        book1.setContent("Content 1");
        book1.setId(1L);
        book1.setCoverImageUrl("http://example.com/cover1.jpg");
        book1.setCreatedAt(LocalDateTime.now());
        book1.setUpdatedAt(LocalDateTime.now());

        book2 = new Book();
        book2.setTitle("Another Test Book");
        book2.setContent("Content 2");
        book2.setId(2L);
        book2.setCreatedAt(LocalDateTime.now());
        book2.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    @DisplayName("모든 도서 조회 시 - 성공")
    void getAllBooks_Success() throws Exception {
        // given
        List<Book> allBooks = Arrays.asList(book1, book2);
        given(bookService.getAllBooks()).willReturn(allBooks);

        // when
        ResultActions resultActions = mockMvc.perform(get("/api/books")
                .contentType(MediaType.APPLICATION_JSON));

        // then
        resultActions.andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(book1.getId().intValue())))
                .andExpect(jsonPath("$[0].title", is(book1.getTitle())))
                .andExpect(jsonPath("$[1].id", is(book2.getId().intValue())))
                .andExpect(jsonPath("$[1].title", is(book2.getTitle())));

        verify(bookService, times(1)).getAllBooks();
    }

    @Test
    @DisplayName("모든 도서 조회 시 - 결과 없음")
    void getAllBooks_Empty() throws Exception {
        // given
        given(bookService.getAllBooks()).willReturn(Collections.emptyList());

        // when
        ResultActions resultActions = mockMvc.perform(get("/api/books")
                .contentType(MediaType.APPLICATION_JSON));

        // then
        resultActions.andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(0)));

        verify(bookService, times(1)).getAllBooks();
    }

    @Test
    @DisplayName("ID로 특정 도서 조회 시 - 성공")
    void getBookById_Success() throws Exception {
        // given
        Long bookId = 1L;
        given(bookService.getBookById(bookId)).willReturn(book1);

        // when
        ResultActions resultActions = mockMvc.perform(get("/api/books/{id}", bookId)
                .contentType(MediaType.APPLICATION_JSON));

        // then
        resultActions.andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(book1.getId().intValue())))
                .andExpect(jsonPath("$.title", is(book1.getTitle())))
                .andExpect(jsonPath("$.content", is(book1.getContent())))
                .andExpect(jsonPath("$.coverImageUrl", is(book1.getCoverImageUrl())));

        verify(bookService, times(1)).getBookById(bookId);
    }

    @Test
    @DisplayName("ID로 특정 도서 조회 시 - 해당 ID 없음 (404 Not Found)")
    void getBookById_NotFound() throws Exception {
        // given
        Long nonExistentId = 999L;
        String errorMessage = "Book not found with id: " + nonExistentId;
        given(bookService.getBookById(nonExistentId)).willThrow(new ResourceNotFoundException(errorMessage));

        // when
        ResultActions resultActions = mockMvc.perform(get("/api/books/{id}", nonExistentId)
                .contentType(MediaType.APPLICATION_JSON));

        // then
        resultActions.andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.timestamp", is(notNullValue())))
                .andExpect(jsonPath("$.status", is(HttpStatus.NOT_FOUND.value())))
                .andExpect(jsonPath("$.error", is(HttpStatus.NOT_FOUND.getReasonPhrase())))
                .andExpect(jsonPath("$.message", is(errorMessage)))
                .andExpect(jsonPath("$.path", is("/api/books/" + nonExistentId)));

        verify(bookService, times(1)).getBookById(nonExistentId);
    }

    @Test
    @DisplayName("새 도서 생성 시 - 성공")
    void createBook_Success() throws Exception {
        // given
        Book newBookRequest = new Book();
        newBookRequest.setTitle("New Book");
        newBookRequest.setContent("New Content");

        // ID, createdAt, updatedAt은 서비스에서 설정된다고 가정
        Book savedBook = new Book();
        savedBook.setTitle("New Book");
        savedBook.setContent("New Content");
        savedBook.setId(3L);
        savedBook.setCreatedAt(LocalDateTime.now());
        savedBook.setUpdatedAt(LocalDateTime.now());

        given(bookService.createBook(any(Book.class))).willReturn(savedBook);

        // when
        ResultActions resultActions = mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newBookRequest)));

        // then
        resultActions.andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(savedBook.getId().intValue())))
                .andExpect(jsonPath("$.title", is(savedBook.getTitle())))
                .andExpect(jsonPath("$.content", is(savedBook.getContent())));

        verify(bookService, times(1)).createBook(any(Book.class));
    }

    @Test
    @DisplayName("ID로 특정 도서 수정 시 - 성공")
    void updateBook_Success() throws Exception {
        // given
        Long bookId = 1L;
        Book updatedDetailsRequest = new Book();
        updatedDetailsRequest.setTitle("Updated Title");
        updatedDetailsRequest.setContent("Updated Content");
        updatedDetailsRequest.setCoverImageUrl("http://example.com/updated_cover.jpg");

        Book updatedBookResponse = new Book();
        updatedBookResponse.setTitle("Updated Title");
        updatedBookResponse.setContent("Updated Content");
        updatedBookResponse.setId(bookId);
        updatedBookResponse.setCoverImageUrl("http://example.com/updated_cover.jpg");
        updatedBookResponse.setCreatedAt(book1.getCreatedAt());
        updatedBookResponse.setUpdatedAt(LocalDateTime.now());

        given(bookService.updateBook(eq(bookId), any(Book.class))).willReturn(updatedBookResponse);

        // when
        ResultActions resultActions = mockMvc.perform(put("/api/books/{id}", bookId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedDetailsRequest)));

        // then
        resultActions.andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(updatedBookResponse.getId().intValue())))
                .andExpect(jsonPath("$.title", is(updatedBookResponse.getTitle())))
                .andExpect(jsonPath("$.content", is(updatedBookResponse.getContent())))
                .andExpect(jsonPath("$.coverImageUrl", is(updatedBookResponse.getCoverImageUrl())));

        verify(bookService, times(1)).updateBook(eq(bookId), any(Book.class));
    }

    @Test
    @DisplayName("ID로 특정 도서 수정 시 - 해당 ID 없음 (404 Not Found)")
    void updateBook_NotFound() throws Exception {
        // given
        Long nonExistentId = 999L;
        Book bookDetailsRequest = new Book();
        bookDetailsRequest.setTitle("Any Title");
        bookDetailsRequest.setContent("Any Content");
        String errorMessage = "Book not found with id: " + nonExistentId;
        given(bookService.updateBook(eq(nonExistentId), any(Book.class))).willThrow(new ResourceNotFoundException(errorMessage));

        // when
        ResultActions resultActions = mockMvc.perform(put("/api/books/{id}", nonExistentId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(bookDetailsRequest)));

        // then
        resultActions.andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.timestamp", is(notNullValue())))
                .andExpect(jsonPath("$.status", is(HttpStatus.NOT_FOUND.value())))
                .andExpect(jsonPath("$.error", is(HttpStatus.NOT_FOUND.getReasonPhrase())))
                .andExpect(jsonPath("$.message", is(errorMessage)))
                .andExpect(jsonPath("$.path", is("/api/books/" + nonExistentId)));

        verify(bookService, times(1)).updateBook(eq(nonExistentId), any(Book.class));
    }

    @Test
    @DisplayName("ID로 특정 도서 삭제 시 - 성공")
    void deleteBook_Success() throws Exception {
        // given
        Long bookId = 1L;
        doNothing().when(bookService).deleteBook(bookId);

        // when
        ResultActions resultActions = mockMvc.perform(delete("/api/books/{id}", bookId)
                .contentType(MediaType.APPLICATION_JSON));

        // then
        resultActions.andExpect(status().isNoContent());

        verify(bookService, times(1)).deleteBook(bookId);
    }

    @Test
    @DisplayName("ID로 특정 도서 삭제 시 - 해당 ID 없음 (404 Not Found)")
    void deleteBook_NotFound() throws Exception {
        // given
        Long nonExistentId = 999L;
        String errorMessage = "Book not found with id: " + nonExistentId;
        doThrow(new ResourceNotFoundException(errorMessage)).when(bookService).deleteBook(nonExistentId);

        // when
        ResultActions resultActions = mockMvc.perform(delete("/api/books/{id}", nonExistentId)
                .contentType(MediaType.APPLICATION_JSON));

        // then
        resultActions.andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.timestamp", is(notNullValue())))
                .andExpect(jsonPath("$.status", is(HttpStatus.NOT_FOUND.value())))
                .andExpect(jsonPath("$.error", is(HttpStatus.NOT_FOUND.getReasonPhrase())))
                .andExpect(jsonPath("$.message", is(errorMessage)))
                .andExpect(jsonPath("$.path", is("/api/books/" + nonExistentId)));

        verify(bookService, times(1)).deleteBook(nonExistentId);
    }
} 