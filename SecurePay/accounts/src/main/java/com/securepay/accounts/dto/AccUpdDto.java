package com.securepay.accounts.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data 
public class AccUpdDto {
     
    @NotEmpty()
    private String name;
    @NotEmpty()
    private String mobileNumber;
}
