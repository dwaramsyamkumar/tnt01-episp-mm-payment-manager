package com.lbg.episp.payment.manager.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Recipient {

    private String accountNumber;
    private String accountType;
    private String businessIdentifierCode;
    private Address address;

}
