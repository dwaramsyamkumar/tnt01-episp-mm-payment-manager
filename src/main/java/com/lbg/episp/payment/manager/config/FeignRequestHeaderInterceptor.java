package com.lbg.episp.payment.manager.config;

import com.lbg.episp.payment.manager.constants.HeaderConstants;
import com.lbg.episp.payment.manager.model.RequestContext;
import com.lbg.episp.payment.manager.web.RequestContextHolder;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import static com.lbg.episp.payment.manager.enums.JourneyId.SW_RMI_AL16872;

public class FeignRequestHeaderInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate requestTemplate) {
        RequestContext requestContext = RequestContextHolder.get();
        requestTemplate.header(HeaderConstants.X_BRAND, requestContext.getBrand() != null ? requestContext.getBrand().name() : "");
        requestTemplate.header(HeaderConstants.X_JOURNEY_ID, requestContext.getJourneyId());
        requestTemplate.header(
                HeaderConstants.AUTHORIZATION, requestContext.getAuthorizationHeader());
        if (SW_RMI_AL16872.getJourneyId().equalsIgnoreCase(requestContext.getJourneyId())) {
            requestTemplate.header(HeaderConstants.X_LBG_PARTY_ID, requestContext.getPartyId());
        }
        requestTemplate.header(
                HeaderConstants.X_CLIENT_ID, requestContext.getClientId());
        requestTemplate.header(
                HeaderConstants.X_LBG_CORRELATION_ID, requestContext.getCorrelationId());
        requestTemplate.header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
    }
}