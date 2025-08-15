package com.example.library.web;

import com.example.library.dto.MemberRequest;
import com.example.library.model.Member;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public PageResponse<Member> list(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size,
                                     @RequestParam(defaultValue = "id,desc") String sort) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.toLowerCase().endsWith(",desc")) s = s.descending(); else s = s.ascending();
        Pageable pageable = PageRequest.of(page, size, s);
        return PageResponse.from(memberService.list(pageable));
    }

    @PostMapping
    public Member create(@Valid @RequestBody MemberRequest req) {
        return memberService.create(req);
    }

    @GetMapping("/<built-in function id>")
    public Member get(@PathVariable Long id) { return memberService.get(id); }

    @PutMapping("/<built-in function id>")
    public Member update(@PathVariable Long id, @Valid @RequestBody MemberRequest req) {
        return memberService.update(id, req);
    }

    @DeleteMapping("/<built-in function id>")
    public void delete(@PathVariable Long id) { memberService.delete(id); }
}