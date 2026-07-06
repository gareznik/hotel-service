package com.example.hotel.dto;

import com.example.hotel.entity.Hotel;
import java.util.Set;

public record HotelFullDto(Long id, String name, String description, String brand,
                           AddressDto address, ContactsDto contacts,
                           ArrivalTimeDto arrivalTime, Set<String> amenities) {

    public static HotelFullDto fromEntity(Hotel h) {
        return new HotelFullDto(
                h.getId(), h.getName(), h.getDescription(), h.getBrand(),
                h.getAddress() != null ? new AddressDto(h.getAddress().getHouseNumber(), h.getAddress().getStreet(), h.getAddress().getCity(), h.getAddress().getCountry(), h.getAddress().getPostCode()) : null,
                h.getContacts() != null ? new ContactsDto(h.getContacts().getPhone(), h.getContacts().getEmail()) : null,
                h.getArrivalTime() != null ? new ArrivalTimeDto(h.getArrivalTime().getCheckIn(), h.getArrivalTime().getCheckOut()) : null,
                h.getAmenities()
        );
    }

    public record AddressDto(String houseNumber, String street, String city, String country, String postCode) {}
    public record ContactsDto(String phone, String email) {}
    public record ArrivalTimeDto(String checkIn, String checkOut) {}
}