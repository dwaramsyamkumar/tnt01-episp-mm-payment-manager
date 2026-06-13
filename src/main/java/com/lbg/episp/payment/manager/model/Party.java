package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;

import lombok.Data;

import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Party {
    private int partyId;
    private String partyResourceType;
    private List<String> foreNames;
    private String lastName;
    private List<String> initials;
    private String title;
    private String birthDate;
    private String gender;
    private String salutation;
    private String maritalStatus;
    private String partyType;

}