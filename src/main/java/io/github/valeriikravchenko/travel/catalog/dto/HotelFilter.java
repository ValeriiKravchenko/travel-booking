package io.github.valeriikravchenko.travel.catalog.dto;

import io.github.valeriikravchenko.travel.catalog.model.Country;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record HotelFilter(
    String city,
    Country country,
    String region,
    @Min(1) @Max(5) Integer minStars
) {
}
