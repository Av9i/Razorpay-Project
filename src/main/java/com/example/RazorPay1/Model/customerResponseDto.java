package com.example.RazorPay1.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data

public class customerResponseDto {
    private String id;
    private String entity;
    private String name;
    private String email;
    private String contact;
    private String gstin;

    private Map<String, String> notes;

    @JsonProperty("shipping_address")
    private List<Object> shippingAddress;

    @JsonProperty("created_at")
    private Long createdAt;
}
