package com.example.hotel.service;

import com.example.hotel.dto.*;
import com.example.hotel.entity.*;
import com.example.hotel.repository.HotelRepository;
import com.example.hotel.repository.HotelSpecification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Set;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @Transactional(readOnly = true)
    public List<HotelShortDto> getAllHotels() {
        return hotelRepository.findAll().stream().map(HotelShortDto::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public HotelFullDto getHotelById(Long id) {
        return hotelRepository.findById(id)
                .map(HotelFullDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<HotelShortDto> searchHotels(String name, String brand, String city, String country, String amenities) {
        return hotelRepository.findAll(HotelSpecification.filterBy(name, brand, city, country, amenities))
                .stream().map(HotelShortDto::fromEntity).toList();
    }

    @Transactional
    public HotelShortDto createHotel(HotelCreateDto dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.name());
        hotel.setDescription(dto.description());
        hotel.setBrand(dto.brand());

        if (dto.address() != null) {
            hotel.setAddress(Address.builder()
                    .houseNumber(dto.address().houseNumber())
                    .street(dto.address().street())
                    .city(dto.address().city())
                    .country(dto.address().country())
                    .postCode(dto.address().postCode()).build());
        }
        if (dto.contacts() != null) {
            hotel.setContacts(Contacts.builder()
                    .phone(dto.contacts().phone())
                    .email(dto.contacts().email()).build());
        }
        if (dto.arrivalTime() != null) {
            hotel.setArrivalTime(ArrivalTime.builder()
                    .checkIn(dto.arrivalTime().checkIn())
                    .checkOut(dto.arrivalTime().checkOut()).build());
        }

        Hotel saved = hotelRepository.save(hotel);
        return HotelShortDto.fromEntity(saved);
    }

    @Transactional
    public void addAmenities(Long id, Set<String> newAmenities) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + id));
        hotel.getAmenities().addAll(newAmenities);
        hotelRepository.save(hotel);
    }
}