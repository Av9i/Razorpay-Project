package com.example.RazorPay1.Model;

import lombok.Data;

import java.util.List;

public class refundResponseDto
{
        private AcquirerData acquirer_data;
        private Integer amount;
        private Integer base_amount;
        private String batch_id;
        private Long created_at;
        private String currency;
        private String entity;
        private String id; // refund ID
        private List<String> notes;
        private String payment_id;
        private String receipt;
        private String speed_processed;
        private String speed_requested;
        private String status;

        @Data
        public static class AcquirerData
        {
            private String arn; // can be null
        }
}
