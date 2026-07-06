package com.example.hotel.dto;

import com.example.hotel.entity.Hotel;

public record HotelShortDto(Long id, String name, String description, String address, String phone) {
    public static HotelShortDto fromEntity(Hotel h) {
        return new HotelShortDto(
                h.getId(), h.getName(), h.getDescription(),
                h.getAddress() != null ? h.getAddress().getFormattedAddress() : null,
                h.getContacts() != null ? h.getContacts().getPhone() : null
        );
    }
}