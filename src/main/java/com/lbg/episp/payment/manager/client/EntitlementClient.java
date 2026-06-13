package com.lbg.episp.payment.manager.client;

import com.lbg.episp.payment.manager.model.EntitlementResponse;

import feign.HeaderMap;
import feign.QueryMap;
import feign.RequestLine;

import java.util.Map;

public interface EntitlementClient {

    @RequestLine("GET /customers/entitlements/v2/all")
    EntitlementResponse getInternalAccounts(@HeaderMap Map<String, Object> headers, @QueryMap Map<String, String> queryParam);

}