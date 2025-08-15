package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.model.Member;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LoanRepository;
import com.example.library.repository.MemberRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final MemberRepository memberRepository;
    private final BookRepository bookRepository;

    public LoanService(LoanRepository loanRepository, MemberRepository memberRepository, BookRepository bookRepository) {
        this.loanRepository = loanRepository;
        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
    }

    public Page<Loan> list(Pageable pageable) {
        return loanRepository.findAll(pageable);
    }

    @Transactional
    public Loan issue(Long memberId, Long bookId, int days) {
        Member m = memberRepository.findById(memberId).orElseThrow(() -> new NotFoundException("Member not found"));
        Book b = bookRepository.findById(bookId).orElseThrow(() -> new NotFoundException("Book not found"));

        if (b.getAvailableCopies() <= 0) throw new BadRequestException("No available copies to loan");

        b.setAvailableCopies(b.getAvailableCopies() - 1);
        LocalDateTime now = LocalDateTime.now();
        Loan loan = Loan.builder()
                .member(m)
                .book(b)
                .issuedAt(now)
                .dueAt(now.plusDays(Math.max(1, days)))
                .status(Loan.LoanStatus.ISSUED)
                .build();
        return loanRepository.save(loan);
    }

    @Transactional
    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new NotFoundException("Loan not found"));
        if (loan.getStatus() == Loan.LoanStatus.RETURNED) throw new BadRequestException("Loan already returned");

        loan.setReturnedAt(LocalDateTime.now());
        if (loan.getDueAt().isBefore(loan.getReturnedAt())) {
            loan.setStatus(Loan.LoanStatus.OVERDUE);
        } else {
            loan.setStatus(Loan.LoanStatus.RETURNED);
        }
        // increment availability
        Book b = loan.getBook();
        b.setAvailableCopies(b.getAvailableCopies() + 1);
        return loan;
    }
}