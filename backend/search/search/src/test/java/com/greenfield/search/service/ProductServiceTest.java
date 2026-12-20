package com.greenfield.search.service;

import com.greenfield.search.dto.SearchResponse;
import com.greenfield.search.model.Product;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    private MongoTemplate mongoTemplate;
    private ProductService productService;

    @BeforeEach
    void setUp() {

        mongoTemplate = mock(MongoTemplate.class);

        productService = new ProductService(mongoTemplate);
    }

    @Test
    void shouldReturnProductsSuccessfully() {

        Product product = new Product(
                "FIX-001",
                "Alpha Drill",
                "alpha drill",
                "TOOLS",
                10000,
                true
        );

        when(mongoTemplate.count(
                any(Query.class),
                eq(Product.class)
        )).thenReturn(1L);

        when(mongoTemplate.find(
                any(Query.class),
                eq(Product.class)
        )).thenReturn(List.of(product));

        SearchResponse response = productService.search(
                "alpha",
                "TOOLS",
                0,
                10
        );

        assertEquals(1, response.total());
        assertEquals(1, response.items().size());
        assertEquals("FIX-001", response.items().get(0).id());
        assertEquals("Alpha Drill", response.items().get(0).name());
    }

    @Test
    void shouldRejectInvalidPage() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.search("", "", -1, 10)
        );
    }

    @Test
    void shouldRejectInvalidSize() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.search("", "", 0, 101)
        );
    }

    @Test
    void shouldRejectInvalidCategory() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.search("", "TO", 0, 10)
        );
    }

    @Test
    void shouldRejectQueryLongerThan80Characters() {

        String query = "a".repeat(81);

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.search(query, "", 0, 10)
        );
    }
}