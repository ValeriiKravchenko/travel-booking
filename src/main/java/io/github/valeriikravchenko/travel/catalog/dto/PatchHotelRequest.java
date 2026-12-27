package io.github.valeriikravchenko.travel.catalog.dto;

public record PatchHotelRequest(
    String name,
    String country,
    String region,
    String city,
    Integer stars
) {
}
