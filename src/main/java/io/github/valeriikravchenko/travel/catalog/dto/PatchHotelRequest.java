package io.github.valeriikravchenko.travel.catalog.dto;

import io.github.valeriikravchenko.travel.catalog.model.Country;
import io.github.valeriikravchenko.travel.common.validation.NullOrNotBlank;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record PatchHotelRequest(
    @NullOrNotBlank @Size(max = 200) String name,
    Country country,
    @NullOrNotBlank @Size(max = 100) String region,
    @NullOrNotBlank @Size(max = 100) String city,
    @Min(1) @Max(5) Integer stars
) {
}
