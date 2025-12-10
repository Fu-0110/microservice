package com.example.productservice;
import com.example.common.Product;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable("id") Long id) {
        return new Product(id, "蘋果", 99);
    }
}