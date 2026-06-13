package com.lbg.episp.payment.manager.client;

import com.lbg.episp.payment.manager.model.PaymentRequest;
import com.lbg.episp.payment.manager.model.PaymentStatusResponseList;
import com.lbg.episp.payment.manager.model.PaymentTSPResponse;

import feign.QueryMap;
import feign.RequestLine;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestHeader;

import java.util.Map;

@FeignClient(name = "tspAdopterClient", url = "${feignConfigurations.tsp-adaptor-enterprise.url}")
public interface TspAdopterClient {

    @RequestLine("POST /episp-moneymovement/ob-payments/v1/payment-creation-request")
    PaymentTSPResponse createPayment(@RequestBody PaymentRequest payment);

    @RequestLine("GET /episp-moneymovement/ob-payments/v1/payment-status-requests")
    PaymentStatusResponseList getStatus(@QueryMap Map<String, String> queryParams);

}