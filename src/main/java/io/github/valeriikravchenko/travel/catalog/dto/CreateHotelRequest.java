package io.github.valeriikravchenko.travel.catalog.dto;

import io.github.valeriikravchenko.travel.catalog.model.Country;
import io.github.valeriikravchenko.travel.common.validation.NullOrNotBlank;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateHotelRequest(
    @NotBlank @Size(max = 200) String name,
    @NotNull Country country,
    @NullOrNotBlank @Size(max = 100) String region,
    @NotBlank @Size(max = 100) String city,
    @NotNull @Min(1) @Max(5) Integer stars
) {
}
