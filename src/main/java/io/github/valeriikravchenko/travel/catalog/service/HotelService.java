package io.github.valeriikravchenko.travel.catalog.service;

import io.github.valeriikravchenko.travel.catalog.dto.CreateHotelRequest;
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

    public List<Hotel> getAll(String city, Integer minStars) {
        return hotelRepository.findAll().stream()
            .filter(hotel -> city == null || city.isBlank() || city.equalsIgnoreCase(hotel.city()))
            .filter(hotel -> minStars == null || hotel.stars() >= minStars)
            .toList();
    }

    public Optional<Hotel> getById(Long id) {
        return hotelRepository.findById(id);
    }

    public Hotel create(CreateHotelRequest request) {
        Hotel hotel = new Hotel(null, request.name(), request.city(), request.stars());
        return hotelRepository.save(hotel);
    }
}
