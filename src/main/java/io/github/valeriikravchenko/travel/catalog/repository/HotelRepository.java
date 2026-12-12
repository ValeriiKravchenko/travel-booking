package io.github.valeriikravchenko.travel.catalog.repository;

import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class HotelRepository {

    private final Map<Long, Hotel> storage = new ConcurrentHashMap<>();

    public HotelRepository() {
        save(new Hotel(1L, "Ocean Drive Suites", "Miami", 5));
        save(new Hotel(2L, "Golden Gate Inn", "San Francisco", 4));
        save(new Hotel(3L, "Biscayne Bay Hotel", "Miami", 3));
        save(new Hotel(4L, "Lakeshore Lodge", "Chicago", 4));
    }

    public List<Hotel> findAll() {
        return List.copyOf(storage.values());
    }

    public Optional<Hotel> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Hotel save(Hotel hotel) {
        storage.put(hotel.id(), hotel);
        return hotel;
    }
}
