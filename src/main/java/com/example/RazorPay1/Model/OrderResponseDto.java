package com.example.RazorPay1.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data

public class OrderResponseDto {
    private Integer amount;

    @JsonProperty("amount_due")
    private Integer amountDue;

    @JsonProperty("amount_paid")
    private Integer amountPaid;

    private String currency;
    private String receipt;
    private String status;

    @JsonProperty("created_at")
    private Long createdAt;

    private String id;   // this gives you getId()

    private String entity;

    @JsonProperty("offer_id")
    private String offerId;

    private Map<String, String> notes;

    @JsonProperty("payment_id")
    private String paymentId;

    @JsonProperty("order_id")
    private String orderId;  // this gives you getOrderId()

    private String signature;
}
