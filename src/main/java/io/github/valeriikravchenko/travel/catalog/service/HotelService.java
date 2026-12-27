package io.github.valeriikravchenko.travel.catalog.service;

import io.github.valeriikravchenko.travel.catalog.dto.CreateHotelRequest;
import io.github.valeriikravchenko.travel.catalog.dto.HotelFilter;
import io.github.valeriikravchenko.travel.catalog.dto.HotelResponse;
import io.github.valeriikravchenko.travel.catalog.dto.PatchHotelRequest;
import io.github.valeriikravchenko.travel.catalog.dto.UpdateHotelRequest;
import io.github.valeriikravchenko.travel.catalog.model.Hotel;
import io.github.valeriikravchenko.travel.catalog.repository.HotelRepository;
import io.github.valeriikravchenko.travel.catalog.repository.HotelSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public Page<HotelResponse> getAll(HotelFilter filter, Pageable pageable) {
        Specification<Hotel> spec = Specification.allOf(
            HotelSpecifications.inCity(filter.city()),
            HotelSpecifications.inCountry(filter.country()),
            HotelSpecifications.inRegion(filter.region()),
            HotelSpecifications.withMinStars(filter.minStars())
        );
        return hotelRepository.findAll(spec, withTieBreaker(pageable)).map(HotelResponse::from);
    }

    private static Pageable withTieBreaker(Pageable pageable) {
        Sort sort = pageable.getSort().and(Sort.by("id"));
        return PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);
    }

    public Optional<HotelResponse> getById(Long id) {
        return hotelRepository.findById(id)
            .map(HotelResponse::from);
    }

    @Transactional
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

    @Transactional
    public Optional<HotelResponse> update(Long id, UpdateHotelRequest request) {
        Optional<Hotel> found = hotelRepository.findById(id);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        Hotel hotel = found.orElseThrow();
        hotel.update(request.name(), request.country(), request.region(), request.city(), request.stars());
        return Optional.of(HotelResponse.from(hotel));
    }

    @Transactional
    public Optional<HotelResponse> patch(Long id, PatchHotelRequest request) {
        Optional<Hotel> found = hotelRepository.findById(id);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        Hotel hotel = found.orElseThrow();
        hotel.patch(request.name(), request.country(), request.region(), request.city(), request.stars());
        return Optional.of(HotelResponse.from(hotel));
    }

    @Transactional
    public boolean deleteById(Long id) {
        Optional<Hotel> hotel = hotelRepository.findById(id);
        if (hotel.isEmpty()) {
            return false;
        }
        hotelRepository.delete(hotel.orElseThrow());
        return true;
    }
}
