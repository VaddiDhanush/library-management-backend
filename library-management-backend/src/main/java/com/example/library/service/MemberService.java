package com.example.library.service;

import com.example.library.dto.MemberRequest;
import com.example.library.model.Member;
import com.example.library.repository.MemberRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Page<Member> list(Pageable pageable) {
        return memberRepository.findAll(pageable);
    }

    @Transactional
    public Member create(MemberRequest req) {
        if (memberRepository.existsByEmail(req.email())) throw new BadRequestException("Email already exists");
        Member m = Member.builder()
                .fullName(req.fullName())
                .email(req.email())
                .membershipDate(LocalDate.now())
                .build();
        return memberRepository.save(m);
    }

    public Member get(Long id) {
        return memberRepository.findById(id).orElseThrow(() -> new NotFoundException("Member not found"));
    }

    @Transactional
    public Member update(Long id, MemberRequest req) {
        Member m = get(id);
        if (!m.getEmail().equals(req.email()) && memberRepository.existsByEmail(req.email()))
            throw new BadRequestException("Email already exists");
        m.setFullName(req.fullName());
        m.setEmail(req.email());
        return m;
    }

    @Transactional
    public void delete(Long id) {
        memberRepository.delete(get(id));
    }
}