package com.lbg.episp.payment.manager.utils;

import com.lbg.episp.payment.manager.exception.UnauthorizedException;

import java.util.Map;

public class TokenUtil {
    private TokenUtil () {
     // Private constructor to prevent instantiation
    }
    public static String getPartyId(String token) throws UnauthorizedException {
        if (token == null || token.isEmpty()) {
            throw new UnauthorizedException("Auth Token cannot be null or empty");
        }
    Map<String, String> accessTokenClaims = new AccessTokenDecoder().getClaims(token.replace("Bearer ", ""));
            return accessTokenClaims.get(AccessTokenDecoder.JWTAttributes.INTERNAL_PARTY_ID.name());
    }
    public static String getOcisPartyId(String authorization) throws UnauthorizedException {
        if (authorization == null || authorization.isEmpty()) {
            throw new UnauthorizedException("Auth Token cannot be null or empty");
        }
        Map<String, String> accessTokenClaims = new AccessTokenDecoder().getClaims (authorization.replace("Bearer ", ""));
        return accessTokenClaims.get(AccessTokenDecoder.JWTAttributes.OCIS_PARTY_ID.name());
    }
}