package com.inspirecamp7.myspringboot4lab.entity;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

    // ISBN으로 도서 한 권 조회
    Optional<Book> findByIsbn(String isbn);

    // 저자명으로 도서 목록 조회
    List<Book> findByAuthor(String author);
}