package com.example.library.web;

import com.example.library.model.Loan;
import com.example.library.service.LoanService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public PageResponse<Loan> list(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size,
                                   @RequestParam(defaultValue = "id,desc") String sort) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.toLowerCase().endsWith(",desc")) s = s.descending(); else s = s.ascending();
        Pageable pageable = PageRequest.of(page, size, s);
        return PageResponse.from(loanService.list(pageable));
    }

    @PostMapping("/issue")
    public Loan issue(@RequestParam Long memberId, @RequestParam Long bookId, @RequestParam(defaultValue = "14") int days) {
        return loanService.issue(memberId, bookId, days);
    }

    @PostMapping("/{loanId}/return")
    public Loan returnBook(@PathVariable Long loanId) {
        return loanService.returnBook(loanId);
    }
}