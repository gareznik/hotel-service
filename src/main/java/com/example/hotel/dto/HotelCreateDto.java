package com.example.hotel.dto;

public record HotelCreateDto(String name, String description, String brand,
                             HotelFullDto.AddressDto address,
                             HotelFullDto.ContactsDto contacts,
                             HotelFullDto.ArrivalTimeDto arrivalTime) {}