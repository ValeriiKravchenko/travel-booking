package io.github.valeriikravchenko.travel.catalog.repository;

import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.Locale;

public final class HotelSpecifications {

    private HotelSpecifications() {
    }

    public static Specification<Hotel> inCity(String city) {
        if (!StringUtils.hasText(city)) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(
            cb.lower(root.get("city")),
            city.toLowerCase(Locale.ROOT)
        );
    }

    public static Specification<Hotel> inCountry(String country) {
        if (!StringUtils.hasText(country)) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(
            root.get("country"),
            country.toUpperCase(Locale.ROOT)
        );
    }

    public static Specification<Hotel> inRegion(String region) {
        if (!StringUtils.hasText(region)) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(
            cb.lower(root.get("region")),
            region.toLowerCase(Locale.ROOT)
        );
    }

    public static Specification<Hotel> withMinStars(Integer minStars) {
        if (minStars == null) {
            return Specification.unrestricted();
        }
        return (root, query, cb) ->
            cb.greaterThanOrEqualTo(root.get("stars"), minStars);
    }
}
