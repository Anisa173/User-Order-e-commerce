package com.ecommmerce.demoApp.dto;

import com.ecommmerce.demoApp.model.Address;
import com.ecommmerce.demoApp.model.UserRole;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
public class UserResponse {
    private Integer id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String phone;
    private UserRole userRole ;

    private AddressDto address;



}
