package io.github.valeriikravchenko.travel.catalog.repository;

import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
