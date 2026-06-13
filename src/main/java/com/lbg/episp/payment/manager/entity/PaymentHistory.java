package com.lbg.episp.payment.manager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment_history")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class PaymentHistory {

    @Id
    @Column(name = "payment_history_id")
    private String paymentHistoryId;

    @Column(name = "payment_id")
    private String paymentId;

    @Column(name = "status")
    private String status;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

}