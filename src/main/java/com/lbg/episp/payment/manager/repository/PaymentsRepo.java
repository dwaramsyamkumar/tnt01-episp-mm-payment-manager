package com.lbg.episp.payment.manager.repository;

import com.lbg.episp.payment.manager.entity.PaymentHistory;
import com.lbg.episp.payment.manager.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PaymentsRepo extends JpaRepository<Payments, String> {

    Optional<Payments> findByExtPaymentId(String extPaymentId);

    List<Payments> findByStatusInAndCreatedAtBeforeAndExtPaymentIdIsNotNull(List<String> statuses, LocalDateTime cutoffTime);

}