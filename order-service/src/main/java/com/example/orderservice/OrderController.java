package com.example.orderservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.common.Product;
import com.example.common.Member;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private ProductClient productClient;

    @Autowired
    private MemberClient memberClient;

    @GetMapping("/{id}")
    public String getOrder(@PathVariable("id") Long id) {
        Product p = productClient.getProduct(100L);
        Member m = memberClient.getMember(200L);
        return "訂單#" + id + " 包含商品：" + p.getName() + "，會員：" + m.getName();
    }
}