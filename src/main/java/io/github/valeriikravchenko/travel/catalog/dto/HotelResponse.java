package io.github.valeriikravchenko.travel.catalog.dto;

import io.github.valeriikravchenko.travel.catalog.model.Country;
import io.github.valeriikravchenko.travel.catalog.model.Hotel;

public record HotelResponse(
    Long id,
    String name,
    Country country,
    String region,
    String city,
    int stars
) {

    public static HotelResponse from(Hotel hotel) {
        return new HotelResponse(
            hotel.getId(),
            hotel.getName(),
            hotel.getCountry(),
            hotel.getRegion(),
            hotel.getCity(),
            hotel.getStars()
        );
    }
}
