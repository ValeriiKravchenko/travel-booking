package io.github.valeriikravchenko.travel.catalog.repository;

import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import org.springframework.data.jpa.domain.Specification;

import java.util.Locale;

public final class HotelSpecifications {

    private HotelSpecifications() {
    }

    public static Specification<Hotel> inCity(String city) {
        return (root, query, cb) ->
            cb.equal(cb.lower(root.get("city")),
                city.toLowerCase(Locale.ROOT));
    }

    public static Specification<Hotel> withMinStars(int minStars) {
        return (root, query, cb) ->
            cb.greaterThanOrEqualTo(root.get("stars"), minStars);
    }

    public static Specification<Hotel> inCountry(String country) {
        return (root, query, cb) ->
            cb.equal(root.get("country"), country.toUpperCase(Locale.ROOT));
    }

    public static Specification<Hotel> inRegion(String region) {
        return (root, query, cb) ->
            cb.equal(cb.lower(root.get("region")),
                region.toLowerCase(Locale.ROOT));
    }
}
