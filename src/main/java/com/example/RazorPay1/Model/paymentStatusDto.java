package com.example.RazorPay1.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
@Data

public class paymentStatusDto {
        String id;
        private String status;
        @JsonProperty("refund_status")
        private String refundStatus;
    }


