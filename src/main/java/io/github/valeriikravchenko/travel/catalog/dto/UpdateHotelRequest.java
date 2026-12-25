package io.github.valeriikravchenko.travel.catalog.dto;

public record UpdateHotelRequest(
    String name,
    String country,
    String region,
    String city,
    int stars
) {
}
