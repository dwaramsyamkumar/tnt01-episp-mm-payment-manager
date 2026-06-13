package com.lbg.episp.payment.manager.service.impl;

import com.lbg.episp.payment.manager.client.OCISClient;
import com.lbg.episp.payment.manager.config.OcisKeyConfiguration;
import com.lbg.episp.payment.manager.model.OCISResponse;
import com.lbg.episp.payment.manager.service.OCISService;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.lbg.episp.payment.manager.constants.HeaderConstants.*;

@Service
public class OCISServiceImpl implements OCISService {

private final OCISClient ocisClient;
private final OcisKeyConfiguration ocisKeyConfiguration;

public OCISServiceImpl(OCISClient ocisClient, OcisKeyConfiguration ocisKeyConfiguration) {

this.ocisClient = ocisClient;

this.ocisKeyConfiguration = ocisKeyConfiguration;

}

@Override
public OCISResponse fetchOCISResponse(String partyId, String userId, String outletId) {

Map<String, Object> headers = new HashMap<>();

headers.put(ACCEPT, ACCEPT_JSON);
headers.put(CONTENT_TYPE, CONTENT_TYPE_APPLICATION_JSON);
headers.put(X_IBM_CLIENT_ID, ocisKeyConfiguration.getClientId());
headers.put(X_IBM_CLIENT_SECRET, ocisKeyConfiguration.getClientSecret());
headers.put(X_LBG_APPLICATION_ID, "518");
headers.put(X_LBG_CONSENT_LEVEL, "1");
headers.put(X_LBG_OUTLET_ID, outletId);
headers.put(X_LBG_OUTLET_ID_TYPE, "OU_ID");
headers.put(X_LBG_USER_ID, userId);
headers.put(X_LBG_USER_ID_TYPE, "13");

return ocisClient.getOCISResponse(partyId, headers);
}
}