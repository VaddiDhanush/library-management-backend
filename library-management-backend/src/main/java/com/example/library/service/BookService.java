package com.example.library.service;

import com.example.library.dto.BookRequest;
import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Page<Book> list(String q, Pageable pageable) {
        if (q == null || q.isBlank()) return bookRepository.findAll(pageable);
        return bookRepository.search(q, pageable);
    }

    @Transactional
    public Book create(BookRequest req) {
        if (bookRepository.existsByIsbn(req.isbn())) throw new BadRequestException("ISBN already exists");
        Book b = Book.builder()
                .title(req.title())
                .author(req.author())
                .isbn(req.isbn())
                .totalCopies(req.totalCopies())
                .availableCopies(req.totalCopies())
                .build();
        return bookRepository.save(b);
    }

    public Book get(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
    }

    @Transactional
    public Book update(Long id, BookRequest req) {
        Book b = get(id);
        if (!b.getIsbn().equals(req.isbn()) && bookRepository.existsByIsbn(req.isbn()))
            throw new BadRequestException("ISBN already exists");
        b.setTitle(req.title());
        b.setAuthor(req.author());
        b.setIsbn(req.isbn());
        int delta = req.totalCopies() - b.getTotalCopies();
        b.setTotalCopies(req.totalCopies());
        b.setAvailableCopies(Math.max(0, b.getAvailableCopies() + delta));
        return b;
    }

    @Transactional
    public void delete(Long id) {
        bookRepository.delete(get(id));
    }
}