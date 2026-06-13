package com.lbg.episp.payment.manager.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Source {

private String accountNumber;
private String type;
private String uri;
private String payerName;

}