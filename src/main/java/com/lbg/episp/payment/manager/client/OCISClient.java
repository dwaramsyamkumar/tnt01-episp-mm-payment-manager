package com.lbg.episp.payment.manager.client;

import com.lbg.episp.payment.manager.model.OCISResponse;

import feign.HeaderMap;
import feign.Param;
import feign.RequestLine;

import java.util.Map;

public interface OCISClient {

    @RequestLine("GET /v2/parties/{partyId}")
    OCISResponse getOCISResponse(
            @Param("partyId") String partyId,
            @HeaderMap Map<String, Object> headers
    );
}