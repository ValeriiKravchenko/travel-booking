package io.github.valeriikravchenko.travel.catalog.repository;

import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class HotelRepository {

    private final Map<Long, Hotel> storage = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong();

    public HotelRepository() {
        save(new Hotel(null, "Ocean Drive Suites", "Miami", 5));
        save(new Hotel(null, "Golden Gate Inn", "San Francisco", 4));
        save(new Hotel(null, "Biscayne Bay Hotel", "Miami", 3));
        save(new Hotel(null, "Lakeshore Lodge", "Chicago", 4));
    }

    public List<Hotel> findAll() {
        return List.copyOf(storage.values());
    }

    public Optional<Hotel> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Hotel save(Hotel hotel) {
        Hotel toSave = hotel.id() == null
            ? new Hotel(idSequence.incrementAndGet(), hotel.name(), hotel.city(), hotel.stars())
            : hotel;
        storage.put(toSave.id(), toSave);
        return toSave;
    }
}
