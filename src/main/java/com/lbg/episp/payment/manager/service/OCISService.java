package com.lbg.episp.payment.manager.service;

import com.lbg.episp.payment.manager.model.OCISResponse;

public interface OCISService {

    OCISResponse fetchOCISResponse(String partId, String userId, String orderId);
}
