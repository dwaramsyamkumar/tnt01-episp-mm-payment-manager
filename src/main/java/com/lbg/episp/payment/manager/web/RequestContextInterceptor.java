package com.lbg.episp.payment.manager.web;

import com.lbg.episp.payment.manager.enums.Brand;
import com.lbg.episp.payment.manager.model.RequestContext;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;

import org.jetbrains.annotations.NotNull;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import static com.lbg.episp.payment.manager.constants.HeaderConstants.*;

@Slf4j
@Component
public class RequestContextInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler) {

        String brandHeader = request.getHeader(X_BRAND);
        Brand brand = null;

        if (brandHeader != null && !brandHeader.isEmpty()) {
            try {
                brand = Brand.valueOf(brandHeader);
            } catch (IllegalArgumentException e) {
                log.warn("Invalid brand header value: {}", brandHeader);
            }
        }
        RequestContext context = new RequestContext(
                brand,
                request.getHeader(X_JOURNEY_ID), request.getHeader(AUTHORIZATION), request.getHeader(X_CLIENT_ID), request.getHeader(X_LBG_CORRELATION_ID), request.getHeader(X_LBG_PARTY_ID));

        RequestContextHolder.set(context);
        return true; // Continue the request
    }

    @Override
    public void afterCompletion(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler, Exception ex) {
        // Clear the RequestContext after the request is completed
        RequestContextHolder.clear();

    }

}