package io.github.valeriikravchenko.travel.catalog.dto;

public record CreateHotelRequest(
    String name,
    String country,
    String region,
    String city,
    int stars
) {
}
