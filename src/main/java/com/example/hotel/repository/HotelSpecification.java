package com.example.hotel.repository;

import com.example.hotel.entity.Hotel;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Join;

public class HotelSpecification {
    public static Specification<Hotel> filterBy(String name, String brand, String city, String country, String amenity) {
        return Specification.where(equals("name", name))
                .and(equals("brand", brand))
                .and(equalsNested("address", "city", city))
                .and(equalsNested("address", "country", country))
                .and(hasAmenity(amenity));
    }

    private static Specification<Hotel> equals(String field, String value) {
        return (root, query, cb) -> value == null ? null : cb.equal(cb.lower(root.get(field)), value.toLowerCase());
    }

    private static Specification<Hotel> equalsNested(String parent, String field, String value) {
        return (root, query, cb) -> value == null ? null : cb.equal(cb.lower(root.get(parent).get(field)), value.toLowerCase());
    }

    private static Specification<Hotel> hasAmenity(String amenity) {
        return (root, query, cb) -> {
            if (amenity == null) return null;
            Join<Hotel, String> amenities = root.join("amenities");
            return cb.equal(cb.lower(amenities), amenity.toLowerCase());
        };
    }
}