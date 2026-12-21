package io.github.valeriikravchenko.travel.catalog.controller;

import io.github.valeriikravchenko.travel.catalog.dto.CreateHotelRequest;
import io.github.valeriikravchenko.travel.catalog.dto.HotelFilter;
import io.github.valeriikravchenko.travel.catalog.dto.HotelResponse;
import io.github.valeriikravchenko.travel.catalog.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping
    public List<HotelResponse> getAll(HotelFilter filter) {
        return hotelService.getAll(filter);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelResponse> getById(@PathVariable Long id) {
        return hotelService.getById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HotelResponse> create(@RequestBody CreateHotelRequest request) {
        HotelResponse created = hotelService.create(request);
        return ResponseEntity
            .created(URI.create("/api/hotels/" + created.id()))
            .body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        return hotelService.deleteById(id)
            ? ResponseEntity.noContent().build()
            : ResponseEntity.notFound().build();
    }
}
