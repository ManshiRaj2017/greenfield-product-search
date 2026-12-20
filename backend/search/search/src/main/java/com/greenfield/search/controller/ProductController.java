package com.greenfield.search.controller;

import com.greenfield.search.dto.SearchResponse;
import com.greenfield.search.service.ProductService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:1234")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/search")
    public ResponseEntity<SearchResponse> search(

            @RequestParam(defaultValue = "") String q,

            @RequestParam(required = false) String category,

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "20") int size) {

        SearchResponse response = productService.search(
                q,
                category,
                page,
                size
        );

        return ResponseEntity.ok(response);
    }
}