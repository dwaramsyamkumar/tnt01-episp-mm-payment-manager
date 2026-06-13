package com.lbg.episp.payment.manager.validator;

import com.lbg.episp.payment.manager.enums.AccountType;

import com.lbg.episp.payment.manager.model.Creditor;

import jakarta.validation.ConstraintValidator;

import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

public class CreditorValidator implements ConstraintValidator<ValidCreditor, Creditor> {

@Override
public boolean isValid (Creditor creditor, ConstraintValidatorContext context) {
if (creditor == null) {
context.disableDefaultConstraintViolation();
context.buildConstraintViolationWithTemplate("Creditor object cannot be null")
.addConstraintViolation();
return false;
}

if (creditor.getAccountType() == null) {
    context.disableDefaultConstraintViolation();
    context.buildConstraintViolationWithTemplate("Account type cannot be null. Account type is mandatory")
            .addConstraintViolation();
    return false;
}
switch (creditor.getAccountType()) {
case CREDIT_CARD:
return validateCreditCardFlow(creditor, context);
case SAVINGS_ACCOUNT:
case CURRENT_ACCOUNT:
case MONTHLY_SAVINGS_ACCOUNT:
case VIRTUAL_CLIENT_MONEY:
return validateNonCreditCardFlow(creditor, context);
default:
context.disableDefaultConstraintViolation();
context.buildConstraintViolationWithTemplate("Invalid account type")
.addConstraintViolation();
return false;
}
}
private boolean validateCreditCardFlow(Creditor creditor, ConstraintValidatorContext context) {

if (creditor.getAccountNumber() == null || !creditor.getAccountNumber().matches( "\\d{16}")) {

context.disableDefaultConstraintViolation();
context.buildConstraintViolationWithTemplate("Credit Card account number must be a 16-digit number")
.addPropertyNode("accountNumber")
.addConstraintViolation();
return false;
}
if (creditor.getSortCode() != null) {
context.disableDefaultConstraintViolation();
context.buildConstraintViolationWithTemplate("Sort code must be null for Credit Card accounts")
.addPropertyNode("sortCode")
.addConstraintViolation();
return false;
}
return true;
}
private boolean validateNonCreditCardFlow(Creditor creditor, ConstraintValidatorContext context) {

if (creditor.getAccountNumber() == null || !creditor.getAccountNumber().matches("\\d{8}")) {
context.disableDefaultConstraintViolation();
context.buildConstraintViolationWithTemplate("Account number must be an 8-digit number for " + creditor.getAccountType().getDescription())
.addPropertyNode("accountNumber")
.addConstraintViolation();
return false;
}

if (creditor.getSortCode() == null) {
context.disableDefaultConstraintViolation();
context.buildConstraintViolationWithTemplate("Sort code is mandatory for " + creditor.getAccountType().getDescription())
.addPropertyNode("sortCode")
.addConstraintViolation();
return false;
}

if (!creditor.getSortCode().matches("\\d{2}-\\d{2}-\\d{2}")) {

context.disableDefaultConstraintViolation();

context.buildConstraintViolationWithTemplate("Sort code must be in the format XX-XX-XX for "+ creditor.getAccountType().getDescription())
.addPropertyNode("sortCode")
.addConstraintViolation();
return false;
}
return true;
}
}