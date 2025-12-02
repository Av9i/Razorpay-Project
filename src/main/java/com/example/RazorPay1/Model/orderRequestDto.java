package com.example.RazorPay1.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class orderRequestDto
{
    private Integer amount;     // amount in paise
    private String currency;    // e.g. "INR"
    private String receipt;     // your receipt identifier
    private Map<String, String> notes;  // custom notes
}
