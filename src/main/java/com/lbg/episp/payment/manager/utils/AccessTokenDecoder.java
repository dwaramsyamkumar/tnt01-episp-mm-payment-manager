package com.lbg.episp.payment.manager.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;

import lombok.Getter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class AccessTokenDecoder {

    public Map<String, String> getClaims(String jwtToken) {
        Map<String, String> jwtAttributesVal = new HashMap<>();
        DecodedJWT jwt = JWT.decode(jwtToken);
        Claim payload = jwt.getClaim(JWTClaims.ADDITIONAL_CLAIMS.getValue());
        if (payload == null || payload.isNull()) {
            throw new IllegalArgumentException("Missing or invalid 'additionalClaims' in JWT");
        }
        Map<String, Object> map = payload.asMap();
        if (map == null || !map.containsKey(JWTClaims.CUSTOMER_CLAIMS.getValue())) {
            throw new IllegalArgumentException("Missing 'customerClaim' in JWT payload");
        }
        var customerClaims = (LinkedHashMap<?, ?>) map.get(JWTClaims.CUSTOMER_CLAIMS.getValue());
        if (customerClaims == null) {
            throw new IllegalArgumentException("Missing 'customerClaim' details in JWT payload");
        }
        String internalPartyId = (String) customerClaims.get(JWTClaims.PARTY_ID.getValue());
        if (internalPartyId != null) {
            jwtAttributesVal.put(JWTAttributes.INTERNAL_PARTY_ID.name(), internalPartyId);
        } else {
            throw new IllegalArgumentException("Missing 'partyId' in customer claims");
        }
        String ocisPartyId = (String) customerClaims.get(JWTClaims.CIDPERS_ID.getValue());
        if (ocisPartyId != null) {
            jwtAttributesVal.put(JWTAttributes.OCIS_PARTY_ID.name(), ocisPartyId);
        } else {
            throw new IllegalArgumentException("Missing 'cidpersId' in customer claims");
        }
        return jwtAttributesVal;
    }

    public enum JWTAttributes {
        INTERNAL_PARTY_ID,
        OCIS_PARTY_ID
    }

    @Getter
    enum JWTClaims {
        ADDITIONAL_CLAIMS("additionalClaims"),
        CUSTOMER_CLAIMS("customerClaim"),
        PARTY_ID("partyId"),
        CIDPERS_ID("cidpersId");

        private final String value;
        JWTClaims(String value) {
            this.value = value;
        }
    }
}