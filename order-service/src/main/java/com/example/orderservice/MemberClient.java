package com.example.orderservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.example.common.Member;

@FeignClient(name = "member-service")
public interface MemberClient {
    @GetMapping("/member/{id}")
    Member getMember(@PathVariable("id") Long id);
}