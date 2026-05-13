package com.example.demo.model.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CardDetails {

    @NotBlank(message = "Card number is required")
    @Size(min = 16, max = 19)
    private String cardNumber;

    @NotBlank(message = "Expiry Date is required")
    private String expiryDate;

    @NotBlank(message = "CVV is required")
    @Size(min = 16, max = 19)
    private String cvv;


    @NotBlank(message = "Card Holder Name is required")
    private String cardHolderName;

    @NotBlank(message = "Card Type is required")
    private String cardType;


}
