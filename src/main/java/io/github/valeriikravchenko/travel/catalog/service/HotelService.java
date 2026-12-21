package io.github.valeriikravchenko.travel.catalog.service;

import io.github.valeriikravchenko.travel.catalog.dto.CreateHotelRequest;
import io.github.valeriikravchenko.travel.catalog.dto.HotelFilter;
import io.github.valeriikravchenko.travel.catalog.dto.HotelResponse;
import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import io.github.valeriikravchenko.travel.catalog.repository.HotelRepository;
import io.github.valeriikravchenko.travel.catalog.repository.HotelSpecifications;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<HotelResponse> getAll(HotelFilter filter) {
        Specification<Hotel> spec = Specification.allOf(
            HotelSpecifications.inCity(filter.city()),
            HotelSpecifications.inCountry(filter.country()),
            HotelSpecifications.inRegion(filter.region()),
            HotelSpecifications.withMinStars(filter.minStars())
        );
        return hotelRepository.findAll(spec).stream()
            .map(HotelResponse::from)
            .toList();
    }

    public Optional<HotelResponse> getById(Long id) {
        return hotelRepository.findById(id)
            .map(HotelResponse::from);
    }

    public HotelResponse create(CreateHotelRequest request) {
        Hotel hotel = new Hotel(
            request.name(),
            request.country(),
            request.region(),
            request.city(),
            request.stars()
        );
        return HotelResponse.from(hotelRepository.save(hotel));
    }

    public boolean deleteById(Long id) {
        if (!hotelRepository.existsById(id)) {
            return false;
        }
        hotelRepository.deleteById(id);
        return true;
    }
}
