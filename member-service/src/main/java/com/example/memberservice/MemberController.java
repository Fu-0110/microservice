package com.example.memberservice;
import com.example.common.Member;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/member")
public class MemberController {

    @GetMapping("/{id}")
    public Member getMember(@PathVariable("id") Long id) {
        return new Member(id, "王小明");
    }
}