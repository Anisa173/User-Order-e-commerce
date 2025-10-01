package com.ecommmerce.demoApp.dto;

import com.ecommmerce.demoApp.model.User;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
public class AddressDto {

    private Long id;
    @Column(name = "city")
    private String city;
    @Column(name = "street")
    private String street;
    @Column(name = "zipcode")
    private String zipCode;
    @Column(name = "country")
    private String country;
    @Column(name = "state")
    private String state;

    private User useri;


}
