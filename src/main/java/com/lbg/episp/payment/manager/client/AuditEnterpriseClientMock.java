package com.lbg.episp.payment.manager.client;

import com.lbg.episp.payment.manager.model.AuditRequest;
import com.lbg.episp.payment.manager.model.AuditResponse;

public class AuditEnterpriseClientMock implements AuditEnterpriseClient {

    @Override
    public AuditResponse createAuditEvent(AuditRequest auditRequest) {

        AuditResponse mockResponse = new AuditResponse();
        mockResponse.setStatus("OK");
        return mockResponse;

    }
}