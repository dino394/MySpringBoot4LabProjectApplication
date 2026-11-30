package com.inspirecamp7.myspringboot4lab.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import com.inspirecamp7.myspringboot4lab.entity.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void setUp() {

        bookRepository.deleteAll();

        Book book1 = new Book();
        book1.setTitle("스프링 부트 입문");
        book1.setAuthor("홍길동");
        book1.setIsbn("9788956746425");
        book1.setPrice(30000);
        book1.setPublishDate(LocalDate.of(2025, 5, 7));

        Book book2 = new Book();
        book2.setTitle("JPA 프로그래밍");
        book2.setAuthor("박둘리");
        book2.setIsbn("9788956746432");
        book2.setPrice(35000);
        book2.setPublishDate(LocalDate.of(2025, 4, 30));

        bookRepository.save(book1);
        bookRepository.save(book2);
    }

    // 1. 도서 등록 테스트
    @Test
    void testCreateBook() {

        Book book = new Book();

        book.setTitle("자바 프로그래밍");
        book.setAuthor("김철수");
        book.setIsbn("9788956746449");
        book.setPrice(40000);
        book.setPublishDate(LocalDate.of(2025, 6, 1));

        Book savedBook = bookRepository.save(book);

        assertNotNull(savedBook.getId());
        assertEquals("자바 프로그래밍", savedBook.getTitle());
        assertEquals("김철수", savedBook.getAuthor());
    }

    // 2. ISBN으로 도서 조회 테스트
    @Test
    void testFindByIsbn() {

        Optional<Book> result =
                bookRepository.findByIsbn("9788956746425");

        assertTrue(result.isPresent());

        Book book = result.get();

        assertEquals("스프링 부트 입문", book.getTitle());
        assertEquals("홍길동", book.getAuthor());
    }

    // 3. 저자명으로 도서 목록 조회 테스트
    @Test
    void testFindByAuthor() {

        List<Book> books =
                bookRepository.findByAuthor("홍길동");

        assertNotNull(books);
        assertEquals(1, books.size());

        assertEquals("스프링 부트 입문", books.get(0).getTitle());
    }

    // 4. 도서 정보 수정 테스트
    @Test
    void testUpdateBook() {

        Optional<Book> result =
                bookRepository.findByIsbn("9788956746425");

        assertTrue(result.isPresent());

        Book book = result.get();

        book.setTitle("스프링 부트 완벽 가이드");
        book.setPrice(45000);

        bookRepository.save(book);

        Optional<Book> updatedBook =
                bookRepository.findByIsbn("9788956746425");

        assertTrue(updatedBook.isPresent());

        assertEquals("스프링 부트 완벽 가이드",
                updatedBook.get().getTitle());

        assertEquals(45000, updatedBook.get().getPrice());
    }

    // 5. 도서 삭제 테스트
    @Test
    void testDeleteBook() {

        Optional<Book> result =
                bookRepository.findByIsbn("9788956746425");

        assertTrue(result.isPresent());

        Book book = result.get();

        Long id = book.getId();

        bookRepository.delete(book);

        Optional<Book> deletedBook =
                bookRepository.findById(id);

        assertFalse(deletedBook.isPresent());
    }
}