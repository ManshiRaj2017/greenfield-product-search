package com.greenfield.search.dto;

public record ProductResponse(
        String id,
        String name,
        String category,
        Integer priceCents
) {
}