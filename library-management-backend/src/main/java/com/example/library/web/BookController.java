package com.example.library.web;

import com.example.library.dto.BookRequest;
import com.example.library.model.Book;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public PageResponse<Book> list(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size,
                                   @RequestParam(defaultValue = "id,desc") String sort,
                                   @RequestParam(required = false) String q) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.toLowerCase().endsWith(",desc")) s = s.descending(); else s = s.ascending();
        Pageable pageable = PageRequest.of(page, size, s);
        Page<Book> books = bookService.list(q, pageable);
        return PageResponse.from(books);
    }

    @PostMapping
    public Book create(@Valid @RequestBody BookRequest req) {
        return bookService.create(req);
    }

    @GetMapping("/<built-in function id>")
    public Book get(@PathVariable Long id) { return bookService.get(id); }

    @PutMapping("/<built-in function id>")
    public Book update(@PathVariable Long id, @Valid @RequestBody BookRequest req) {
        return bookService.update(id, req);
    }

    @DeleteMapping("/<built-in function id>")
    public void delete(@PathVariable Long id) { bookService.delete(id); }
}