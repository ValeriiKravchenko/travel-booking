package io.github.valeriikravchenko.travel.catalog.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Objects;

@Entity
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(nullable = false, length = 2)
    private Country country;

    @Column(length = 100)
    private String region;

    @Column(nullable = false, length = 100)
    private String city;

    @JdbcTypeCode(SqlTypes.SMALLINT)
    @Column(nullable = false)
    private int stars;

    protected Hotel() {
    }

    public Hotel(String name, Country country, String region, String city, int stars) {
        this.name = name;
        this.country = country;
        this.region = region;
        this.city = city;
        this.stars = stars;
    }

    public void update(String name, Country country, String region, String city, int stars) {
        this.name = name;
        this.country = country;
        this.region = region;
        this.city = city;
        this.stars = stars;
    }

    public void patch(String name, Country country, String region, String city, Integer stars) {
        this.name = Objects.requireNonNullElse(name, this.name);
        this.country = Objects.requireNonNullElse(country, this.country);
        this.region = Objects.requireNonNullElse(region, this.region);
        this.city = Objects.requireNonNullElse(city, this.city);
        this.stars = Objects.requireNonNullElse(stars, this.stars);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Country getCountry() {
        return country;
    }

    public String getRegion() {
        return region;
    }

    public String getCity() {
        return city;
    }

    public int getStars() {
        return stars;
    }
}
