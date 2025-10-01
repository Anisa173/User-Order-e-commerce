package com.ecommmerce.demoApp.dto;

import com.ecommmerce.demoApp.model.UserRole;
import lombok.Data;

@Data
public class UserRequest {

    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String phone;
    private UserRole userRole ;
    private AddressDto address;


}

