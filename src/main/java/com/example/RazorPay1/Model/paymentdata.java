package com.example.RazorPay1.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("payment")

public class paymentdata {
    @Id
    @Column("id")
    private String id;

    @Column("payment_id")
    private String paymentId;

    @Column("order_id")
    private String orderId;

    @Column("payment_status")
    private String paymentStatus;

    @Column("amount")
    private Integer amount;

    @Column("refund_id")
    private String refundId;

    @Column("refund_status")
    private String refundStatus;
}
