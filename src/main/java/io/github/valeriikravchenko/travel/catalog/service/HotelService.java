package io.github.valeriikravchenko.travel.catalog.service;

import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import io.github.valeriikravchenko.travel.catalog.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<Hotel> getAll(String city) {
        if (city == null || city.isBlank()) {
            return hotelRepository.findAll();
        }
        return hotelRepository.findAll().stream()
            .filter(hotel -> city.equalsIgnoreCase(hotel.city()))
            .toList();
    }

    public Optional<Hotel> getById(Long id) {
        return hotelRepository.findById(id);
    }
}
