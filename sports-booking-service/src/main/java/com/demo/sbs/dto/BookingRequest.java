package com.demo.sbs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
public class BookingRequest {

    @NotNull(message = "Slot Id required")
    private Long slotId;

    @Email(message = "User's Email is Required")
    private String userEmail;

}
