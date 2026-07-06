package com.example.hotel.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Address {
    private String houseNumber;
    private String street;
    private String city;
    private String country;
    private String postCode;

    public String getFormattedAddress() {
        return houseNumber + " " + street + ", " + city + ", " + postCode + ", " + country;
    }
}