package com.lbg.episp.payment.manager.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {
private String paymentId;
private String status;
private PaymentData paymentData;
private String url;
}