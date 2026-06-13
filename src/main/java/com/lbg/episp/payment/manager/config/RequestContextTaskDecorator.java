package com.lbg.episp.payment.manager.config;

import com.lbg.episp.payment.manager.model.RequestContext;
import com.lbg.episp.payment.manager.web.RequestContextHolder;
import org.springframework.core.task.TaskDecorator;

public class RequestContextTaskDecorator implements TaskDecorator {

    @Override
    public Runnable decorate(Runnable runnable) {
        RequestContext context = RequestContextHolder.get();
        return () -> {
            try {
                RequestContextHolder.set(context);
                runnable.run();
            } finally {
                RequestContextHolder.clear();
            }
        };
    }
}