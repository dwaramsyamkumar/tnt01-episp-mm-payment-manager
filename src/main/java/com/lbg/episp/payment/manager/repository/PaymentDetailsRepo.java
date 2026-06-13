package com.lbg.episp.payment.manager.repository;

import com.lbg.episp.payment.manager.entity.PaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentDetailsRepo extends JpaRepository<PaymentDetails, String> {
    Optional<PaymentDetails> findByPaymentId(String paymentId);
}