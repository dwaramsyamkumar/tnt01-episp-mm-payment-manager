package com.lbg.episp.payment.manager.model;

import java.util.List;

public class EntitlementResponse {

    private List<Entitlements> entitlements;

    public List<Entitlements> getEntitlements() {
        return entitlements;
    }

    public void setEntitlements(List<Entitlements> entitlements) {
        this.entitlements = entitlements;
    }
}