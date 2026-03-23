package com.NearBuy.dto;

import jakarta.persistence.Column;
import lombok.*;

@Setter
@Getter
public class InviteAdminDto extends InviteUserDto {
    private String name;
    private String email;
    private Long phoneNumber;
    private int pincode;
    private String addressLine1;
    private String addressLine2;
    private String addressLine3;
    private String gender;

    public InviteAdminDto(String name, String email, Long phoneNumber, int pincode, String addressLine1, String addressLine2, String addressLine3, String gender) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.pincode = pincode;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.addressLine3 = addressLine3;
        this.gender = gender;
    }
}
