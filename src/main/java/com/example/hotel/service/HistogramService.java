package com.example.hotel.service;

import com.example.hotel.repository.HotelRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HistogramService {

    private final HotelRepository repository;

    public HistogramService(HotelRepository repository) {
        this.repository = repository;
    }

    public Map<String, Long> getHistogram(String param) {
        List<Object[]> results = switch (param.toLowerCase()) {
            case "brand" -> repository.countByBrand();
            case "city" -> repository.countByCity();
            case "country" -> repository.countByCountry();
            case "amenities" -> repository.countByAmenities();
            default -> throw new IllegalArgumentException("Invalid param for histogram: " + param);
        };

        return results.stream()
                .filter(row -> row[0] != null)
                .collect(Collectors.toMap(
                        row -> String.valueOf(row[0]),
                        row -> (Long) row[1]
                ));
    }
}