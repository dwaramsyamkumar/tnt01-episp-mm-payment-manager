package com.lbg.episp.payment.manager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment_details")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class PaymentDetails {

    @Id
    @Column(name = "payment_details_id")
    private String paymentDetailsId;

    @Column(name = "payment_id")
    private String paymentId;

    @Column(name = "payment_req")
    private String paymentReq;

    @Column(name = "payment_res")
    private String paymentRes;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}