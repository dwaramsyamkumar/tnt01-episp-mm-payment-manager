package com.lbg.episp.payment.manager.validator;

import com.lbg.episp.payment.manager.model.Debtor;

import jakarta.validation.ConstraintValidator;

import jakarta.validation.ConstraintValidatorContext;

import java.util.ArrayList;

import java.util.List;

public class DebtorValidator implements ConstraintValidator<ValidDebtor, Debtor> {

    @Override
    public boolean isValid(Debtor debtor, ConstraintValidatorContext context) {

        String accNum = debtor.getAccountNumber();
        String sortCode = debtor.getSortCode();
        String accType = debtor.getAccountType();

        int provided = 0;
        if (accNum != null) provided++;
        if (sortCode != null) provided++;
        if (accType != null) provided++;
        if (provided == 0 || provided == 3) return true;

        List<String> missing = new ArrayList<>();

        if (accNum == null) missing.add("accountNumber");
        if (sortCode == null) missing.add("sortCode");
        if (accType == null) missing.add("accountType");

        context.disableDefaultConstraintViolation();

        List<String> present = new ArrayList<>();

        if (accNum != null) present.add("accountNumber");
        if (sortCode != null) present.add("sortCode");
        if (accType != null) present.add("accountType");

        String errorMessage = String.format(
                "%s cannot be null, when %s is/are provided.",
                String.join(", ", missing),
                String.join(", ", present)
        );
        context.buildConstraintViolationWithTemplate(errorMessage).addConstraintViolation();
/*context.buildConstraintViolationWithTemplate(String.join(", ", missing) + " cannot be null, when " + String.join(", present) + is/are provided."
).addConstraintViolation();*/
        return false;
    }
}