package com.ecommerce.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserPatchDto {

    @Size(min = 3, max = 50, message = "name must be btw 3 & 50 characters")
    private String name;

    @Email(message = "enter valid mail")
    private String email;

    @Size(min = 10, max = 10, message = "must be 10 numbers")
    @Pattern(regexp = "^[0-9]{10}$", message = "must be 10 characters")
    private String phone;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
