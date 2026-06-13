package com.lbg.episp.payment.manager.repository;

import com.lbg.episp.payment.manager.entity.PaymentHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentHistoryRepo extends JpaRepository<PaymentHistory, String> {
}