package com.securepay.accounts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data 
public class CustomerDto {

    @NotEmpty(message = "Name should not be Empty")
    @Size(min=2,max=30,message = "Length of Name should be between 2 and 30")
    private String name;

    @NotEmpty(message = "Email Address cannot be empty or null")
    @Email(message = "Email address should be a valid value")
    private String email;

    @NotEmpty
    @Pattern(regexp = "(^$|[0-9]{10})" , message = "Mobile number should be valid numeric field with size 10")
    private String mobileNumber;

    private AccountsDto accountDto;


}
