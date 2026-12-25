package io.github.valeriikravchenko.travel.catalog.dto;

public record HotelFilter(
    String city,
    String country,
    String region,
    Integer minStars
) {
}
