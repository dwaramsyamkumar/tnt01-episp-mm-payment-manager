package com.lbg.episp.payment.manager.client;

import com.lbg.episp.payment.manager.model.EntitlementResponse;
import com.lbg.episp.payment.manager.model.Entitlements;
import com.lbg.episp.payment.manager.model.ProductHolding;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EntitlementClientMock implements EntitlementClient {

    @Override
    public EntitlementResponse getInternalAccounts(Map<String, Object> headers, Map<String, String> params) {
        return buildEntitlementResponse(params.containsKey("maskExternalId") && Boolean.TRUE.equals(params.get("maskExternalId")), params.get("deliveryChannelTypeCode"));
    }

    private EntitlementResponse buildEntitlementResponse(boolean mask, String deliveryChannelTypeCode) {

        EntitlementResponse entitlementResponse = new EntitlementResponse();

        Entitlements entitlement = new Entitlements();

        entitlement.setPartyId("+00158670150");

        entitlement.setMasterPartyId(2233);

        entitlement.setExternalSystemId(84);

        entitlement.setDeliveryChannelUserLoginId("CB129106");

        entitlement.setDeliveryChannelUserRoleCode("CUS");

        entitlement.setDeliveryChannelTypeCode(deliveryChannelTypeCode);

        entitlement.setDeliveryChannelUserTypeCode("C");

        entitlement.setAmendmentStatusCode("A");

        Entitlements entitlement1 = new Entitlements();

        entitlement1.setPartyId("+00158670150");

        entitlement1.setMasterPartyId(2233);

        entitlement1.setExternalSystemId(84);

        entitlement1.setDeliveryChannelUserLoginId("CB129106");

        entitlement1.setDeliveryChannelUserRoleCode("CUS");

        entitlement1.setDeliveryChannelTypeCode("IBM");

        entitlement1.setDeliveryChannelUserTypeCode("C");

        entitlement1.setAmendmentStatusCode("A");

        List<ProductHolding> productHoldings = List.of(
                createProductHolding(4, "0010306000", "12345612345678", "LTB"), //Valid Current Account
                createProductHolding(13, "120100377864", mask ? "************5678" : "1234567812345678", "LTB"),//valid Credit Card
                createProductHolding(13, "190550456072", mask ? "************3456" : "1234567890123456", "BOS"),//valid Credit Card
                createProductHolding(4, "3081116000", "12345678123456", "HAL"), //Valid Current Account
                createProductHolding(4, "4514886000", "12345678901234", "BOS"), //Valid Savings Account
                createProductHolding(4, "0021301000", "12345612345678", "LTB"),
                createProductHolding(13, "195304528683", mask ? "************4321" : "8765432187654321", "HAL") //valid Credit Card
        );

        List<ProductHolding> productHoldings1 = List.of(
                createProductHolding(13, "1803925230", mask ? "***************9876" : "0987654321098765", "MBN"), //valid Credit Card
                createProductHolding(4, "0001301000", "98765432101234", "MBN") //Valid Savings Account)
        );
        entitlement.setProductHoldings(productHoldings);
        entitlement1.setProductHoldings(productHoldings1);
        List<Entitlements> entitlements = new ArrayList<>();
        if (deliveryChannelTypeCode.equals("IBM"))
            entitlements.add(entitlement1);
        else
            entitlements.add(entitlement);
        entitlementResponse.setEntitlements(entitlements);
        return entitlementResponse;
    }

    private ProductHolding createProductHolding(int productHeldExternalSystemId, String accountType, String externalId, String entityCode) {
        ProductHolding product = new ProductHolding();
        product.setProductHeldExternalSystemId(String.valueOf(productHeldExternalSystemId));
        product.setAccountType(accountType);
        product.setProductHeldExternalId(externalId);
        product.setProductHeldStatusCode("001");
        product.setProductHeldRoleCode("010");
        product.setSellerLegalEntityCode(entityCode);
        return product;
    }

    /*

Test Data for various accounts and credit cards

For Lloyds Credit Card---

"creditor": {

"accountNumber": "1234567812345678",

"accountType": "Credit Card"

}

For BOS Credit Card-

I

"creditor": {

}

"accountNumber": "1234567890123456",

"accountType": "Credit Card"

For MBNA Credit Card---

"creditor": {

"accountNumber": "0987654321098765",

"accountType": "Credit Card"

}

For Halifax Credit Card----

"creditor": {

"accountNumber": "8765432187654321",

lessountType": "Credit Card"
}

---For Lloyds Account-

"creditor": {

"accountNumber": "12345678",

"sortCode": "123456",

"accountType": "Current Account"

}

For BOS Accounts--

"creditor": {

"accountNumber": "78901234",

"sortCode": "123456",

"accountType": "Savings Account"

}
For Halifax Accounts

"creditor": {

I

"accountNumber": "78123456",

"sortCode": "123456",

"accountType": "Current Account"

}

For MBNA Accounts-

"creditor": {

"accountNumber":

"32101234"

"sortCode": "987654",

"accountType": "Savings Account"

}

*/
}