package com.lbg.episp.payment.manager.exception;

import com.lbg.episp.payment.manager.client.AuditEnterpriseClient;
import com.lbg.episp.payment.manager.model.AuditRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class PostAuditAsyncExecutor {

    private static final Logger log = LoggerFactory.getLogger(PostAuditAsyncExecutor.class);

    private final AuditEnterpriseClient auditEnterpriseClient;

    public PostAuditAsyncExecutor(AuditEnterpriseClient auditEnterpriseClient) {
        this.auditEnterpriseClient = auditEnterpriseClient;
    }

    @Async
    public void executePostAuditAsync(AuditRequest auditRequest) {
        try {
            log.info("Executing async audit request: {}", auditRequest);
            auditEnterpriseClient.createAuditEvent(auditRequest);
            log.info("Audit request executed successfully");
        } catch (Exception e) {
            log.error("Failed to execute audit request asynchronously", e);
        }
    }
}
