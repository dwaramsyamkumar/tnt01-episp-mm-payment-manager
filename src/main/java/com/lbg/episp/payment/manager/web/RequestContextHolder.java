package com.lbg.episp.payment.manager.web;

import com.lbg.episp.payment.manager.model.RequestContext;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RequestContextHolder{

    private static final ThreadLocal<RequestContext> contextHolder = new ThreadLocal<>();

    public static void set(RequestContext context) { contextHolder.set(context); }

    public static RequestContext get() { return contextHolder.get(); }

    public static void clear() { contextHolder.remove(); }

}