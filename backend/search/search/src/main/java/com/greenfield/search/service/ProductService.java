package com.greenfield.search.service;

import com.greenfield.search.dto.ProductResponse;
import com.greenfield.search.dto.SearchResponse;
import com.greenfield.search.model.Product;

import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class ProductService {

    private final MongoTemplate mongoTemplate;

    public ProductService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }
    
    private String escapeRegex(String value) {

        StringBuilder escaped = new StringBuilder();

        String specialCharacters = "\\.^$|?*+()[]{}";

        for (char character : value.toCharArray()) {

            if (specialCharacters.indexOf(character) >= 0) {
                escaped.append('\\');
            }

            escaped.append(character);
        }

        return escaped.toString();
    }

    public SearchResponse search(
            String q,
            String category,
            int page,
            int size) {

        // Normalize search query
        String normalizedQuery = q == null
                ? ""
                : q.trim().toLowerCase(Locale.ROOT);

        // Validate query length
        if (normalizedQuery.length() > 80) {
            throw new IllegalArgumentException(
                    "Search query cannot exceed 80 characters");
        }

        // Validate pagination
        if (page < 0 || page > 1000) {
            throw new IllegalArgumentException(
                    "Page must be between 0 and 1000");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Size must be between 1 and 100");
        }

        // Build MongoDB query
        Query query = new Query();

        // Only active products
        query.addCriteria(
                Criteria.where("active").is(true)
        );

        // Literal prefix search
        if (!normalizedQuery.isEmpty()) {

        	String escapedQuery = escapeRegex(normalizedQuery);

        	query.addCriteria(
        	        Criteria.where("nameKey")
        	                .regex("^" + escapedQuery)
        	);
        }

        // Category filter
        if (category != null && !category.trim().isEmpty()) {

            String selectedCategory = category.trim();

            if (!List.of(
                    "TOOLS",
                    "OFFICE",
                    "ELECTRONICS"
            ).contains(selectedCategory)) {

                throw new IllegalArgumentException(
                        "Invalid category");
            }

            query.addCriteria(
                    Criteria.where("category")
                            .is(selectedCategory)
            );
        }

        // Count before pagination
        long total = mongoTemplate.count(
                query,
                Product.class
        );

        // Deterministic sorting
        query.with(
                Sort.by(
                        Sort.Order.asc("nameKey"),
                        Sort.Order.asc("_id")
                )
        );

        // Database-level pagination
        query.skip((long) page * size);
        query.limit(size);

        List<ProductResponse> items =
                mongoTemplate.find(query, Product.class)
                        .stream()
                        .map(product -> new ProductResponse(
                                product.getId(),
                                product.getName(),
                                product.getCategory(),
                                product.getPriceCents()
                        ))
                        .toList();

        int totalPages = total == 0
                ? 0
                : (int) Math.ceil(
                        (double) total / size
                );

        return new SearchResponse(
                items,
                page,
                size,
                total,
                totalPages
        );
    }
}