package com.lbg.episp.payment.manager.client;

import com.lbg.episp.payment.manager.model.AuditRequest;
import com.lbg.episp.payment.manager.model.AuditResponse;
import feign.RequestLine;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuditEnterpriseClient {

    @RequestLine("POST /v1/audits")
    AuditResponse createAuditEvent(@RequestBody AuditRequest auditRequest);

}