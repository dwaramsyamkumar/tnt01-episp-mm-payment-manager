package com.lbg.episp.payment.manager.client;

import com.lbg.episp.payment.manager.model.OCISResponse;
import com.lbg.episp.payment.manager.model.Party;

import java.util.Arrays;
import java.util.Map;

public class OCISClientMock implements OCISClient {

    @Override
    public OCISResponse getOCISResponse(String partyId, Map<String, Object> headers) {

        OCISResponse ocisResponse = new OCISResponse();
        Party party = new Party();
        party.setInitials(Arrays.asList("D", "H", "B"));
        party.setLastName("Almaraz");
        ocisResponse.setParty(party);
        return ocisResponse;

    }

}