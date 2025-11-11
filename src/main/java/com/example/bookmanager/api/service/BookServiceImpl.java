/**
 * BookService 인터페이스의 구현체 클래스입니다.
 * 도서 데이터 관리를 위한 실제 비즈니스 로직을 수행하며, 데이터베이스 연동은 BookRepository를 통해 이루어집니다.
 */
package com.example.bookmanager.api.service;

import com.example.bookmanager.api.entity.Book;
import com.example.bookmanager.api.exception.ResourceNotFoundException;
import com.example.bookmanager.api.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * {@link BookService} 인터페이스의 구현체입니다.
 * 도서 관련 비즈니스 로직의 실제 처리를 담당합니다.
 * 모든 public 메소드는 기본적으로 트랜잭션 내에서 실행됩니다 (클래스 레벨 @Transactional).
 */
@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    /**
     * BookRepository에 대한 의존성 주입을 위한 생성자입니다.
     * @param bookRepository 도서 데이터 접근을 위한 리포지토리
     */
    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * {@inheritDoc}
     * 이 메소드는 읽기 전용 트랜잭션으로 실행됩니다.
     */
    @Override
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    /**
     * {@inheritDoc}
     * 이 메소드는 읽기 전용 트랜잭션으로 실행됩니다.
     * 제목 검색 시 대소문자를 구분하지 않습니다.
     */
    @Override
    @Transactional(readOnly = true)
    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    /**
     * {@inheritDoc}
     * 이 메소드는 읽기 전용 트랜잭션으로 실행됩니다.
     * ID로 도서를 찾지 못하면 {@link ResourceNotFoundException}을 발생시킵니다.
     */
    @Override
    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Book createBook(Book book) {
        // ISBN과 같은 필수 값 검증 로직 또는 중복 방지 로직이 필요하다면 여기에 추가할 수 있습니다.
        return bookRepository.save(book);
    }

    /**
     * {@inheritDoc}
     * 업데이트 전 해당 ID의 도서가 존재하는지 확인합니다.
     */
    @Override
    public Book updateBook(Long id, Book bookDetails) {
        Book existingBook = getBookById(id); // 해당 ID의 책이 없으면 ResourceNotFoundException 발생
        
        // 변경할 필드만 선택적으로 업데이트 하도록 수정 가능 (예: DTO 사용)
        existingBook.setTitle(bookDetails.getTitle());
        existingBook.setContent(bookDetails.getContent());
        existingBook.setCoverImageUrl(bookDetails.getCoverImageUrl());
        // 여기에 추가적으로 lastModifiedDate 등을 업데이트 하는 로직을 넣을 수 있습니다.
        return bookRepository.save(existingBook);
    }

    /**
     * {@inheritDoc}
     * 삭제 전 해당 ID의 도서가 존재하는지 확인합니다.
     */
    @Override
    public void deleteBook(Long id) {
        Book bookToDelete = getBookById(id); // 해당 ID의 책이 없으면 ResourceNotFoundException 발생
        bookRepository.delete(bookToDelete);
    }

    /**
     * {@inheritDoc}
     * 표지 이미지 URL이 null이거나 비어있는 경우, 또는 유효한 URL 형식이 아닌 경우 {@link IllegalArgumentException}을 발생시킵니다.
     */
    @Override
    public Book updateCoverUrl(Long id, String newCoverImageUrl) {
        Book book = getBookById(id); // 해당 ID의 책이 없으면 ResourceNotFoundException 발생

        if (newCoverImageUrl == null || newCoverImageUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("요청에 표지 이미지 URL이 필요합니다. URL은 null이거나 비어 있을 수 없습니다.");
        }

        // 간단한 URL 형식 검증 (정규 표현식 사용)
        // 필요에 따라 더 정교한 URL 유효성 검사 라이브러리 사용을 고려할 수 있습니다.
        if (!newCoverImageUrl.matches("^https?://[\\w\\-]+(\\.[\\w\\-]+)+([\\w\\-\\.,@?^=%&:/~\\+#]*[\\w\\-\\@?^=%&/~\\+#])?$")) {
            throw new IllegalArgumentException("유효하지 않은 URL 형식입니다. (예: http://example.com/image.png 또는 https://example.co.kr)");
        }

        book.setCoverImageUrl(newCoverImageUrl);
        return bookRepository.save(book);
        // System.out.println("Book ID " + id + " cover image URL updated to: " + newCoverImageUrl); // 디버깅 코드 제거
    }
} 