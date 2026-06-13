package com.lbg.episp.payment.manager.constants;

public class OpenApiConstants {
    private OpenApiConstants() {
    }

    public static final String API_DESCRIPTION =
            "Enterprise service enables payment request and status checks for transactions between accounts, facilitating money movement through Tink";
    public static final String API_TITLE = "Money Movement Payment Manager";
    public static final String API_VERSION = "1.0.0";
    public static final String PAYMENT_REQUEST_URL_DESC = "To generate payment request Url";
    public static final String PAYMENT_STATUS_DESC = "To Check payment request status";
    public static final String UPDATE_PAYMENT_DESC = "To update payment request status";
    public static final String SUCCESS_MSG = "Updated Successfully";
    public static final String BAD_REQUEST_EXAMPLE =
            """
                                        {
                                              "httpCode": 400,
                                              "httpMessage": "Bad Request",
                                              "errors": [
                                                {
                                                    "code": "EPISP_API_ERR_400_01",
                                                    "reasonCode": "Invalid Request",
                                                    "message": "Missing required header x-lbg-client-id"
                                            }
                    }
                    ]
                    """;
    public static final String UNAUTHORIZED =
            """
                        {
                            "httpCode": 401,
                                "httpMessage": "Unauthorized",
                                "errors": [
                            {
                                "code": "EPISP_API_ERR_401_01",
                                    "reasonCode": "Invalid access token",
                                    "message": "The provided access token is invalid"
                            }
                    ]
                        }
                    """;
    public static final String NOT_FOUND_EXAMPLE =
            """
                    {
                    "httpCode": 404,
                    "httpMessage": "Not Found",
                    "errors": [
                    {
                    "code": "EPISP_API_ERR_404_01",
                    "reasonCode": "Entity not found",
                    "message": "The requested entity was not found"
                    }
                    ]
                    }
                    """;
    public static final String METHOD_NOT_ALLOWED_EXAMPLE =
            """
                    {
                    
                    "httpCode": 405,
                    
                    "httpMessage": "Method Not Allowed",
                    
                    "errors": [
                    
                    {
                    
                    "code": "EPISP_API_ERR_405_01",
                    
                    "reasonCode": "Method not allowed",
                    
                    I
                    
                    "message": "The HTTP method used is not allowed for this endpoint"
                    
                    ]
                    
                    }
                    """;

    public static final String NOT_ACCEPTABLE_EXAMPLE =
            """
                    {
                    
                    "httpCode": 406,
                    
                    "httpMessage": "Not Acceptable",
                    
                    "errors": [
                    
                    {
                    
                    "code": "EPISP_API_ERR_406_01",
                    
                    }
                    
                    "reasonCode": "Not acceptable",
                    
                    "message": "The requested resource is not acceptable according to the Accept headers"
                    
                    }
                    ]
                    }
                    """;
    public static final String VALIDATION_ERROR_EXAMPLE =
            """
                    {
                    
                    "httpCode": 422,
                    
                    "httpMessage": "Validation Error",
                    
                    "errors": [
                    
                    {
                    
                    "code": "EPISP_API_ERR_422_01",
                    
                    "reasonCode": "Validation failed",
                    
                    I
                    
                    "message": "One or more fields failed validation"
                    
                    }
                    
                    ]
                    
                    }
                    """;

    public static final String ERROR_RESPONSE_EXAMPLE =
            """
                    {
                    
                    "httpCode": 429,
                    
                    "httpMessage": "Error response",
                    
                    "errors": [
                    
                    {
                    
                    "code": "EPISP_API_ERR_429_01",
                    
                    "reasonCode": "Too Many Requests",
                    
                    "message": "You have sent too many requests in a given amount of time"
                    
                    }
                    
                    ]
                    
                    }
                    """;

    public static final String SERVICE_UNAVAILABLE_EXAMPLE =
            """
                    {
                    
                        "httpCode": 503,
                    
                            "httpMessage": "Service Unavailable",
                    
                            "errors": [
                    
                        {
                    
                            "code": "EPISP_API_ERR_503_01",
                    
                                "reasonCode": "Service unavailable",
                    
                                "message": "The downstream service is currently unavailable"
                    
                        }
                        ]
                    }""";

    public static final String INTERNAL_SERVER_ERROR_EXAMPLE =
            """
                        {
                    
                            "httpCode": 500,
                    
                                "httpMessage": "Internal Server Error",
                    
                                "errors": [
                    
                            {
                    
                                "code": "EPISP_API_ERR_500_01",
                    
                                    "reasonCode": "Unexpected error",
                    
                                    "message": "An unexpected error occurred on the server"
                    
                            }
                    
                    ]
                    
                        }""";
    public static final String PAYMENT_RESPONSE_EXAMPLE =
            """
                    {
                    "redirectUrl": "https://link.tink.com/1.0/pay/direct/it-demobank-open-banking-embedded?client_id=41db4710286f44d1agygq689d7dy076Yg&redirect_uri=https://tink.console.com/callback&market=GB&locale=en_US&payment_request_id=65087f637c21495bae66702eca34f7881"
                    }
                    """;
    public static final String PAYMENT_STATUS_RESPONSE_EXAMPLE =
            """
                    [
                    {
                    
                    "paymentRequestId": "b78cf4d4f33e4c54bfdc772edbadb026",
                    
                    "status": "SENT",
                    
                    "statusMessage": "Payment completed successfully",
                    
                    "created": "2023-10-01T12:00:00Z",
                    
                    "updated": "2023-10-01T12:30:00Z",
                    
                    "error": {
                    
                    "errorDescription": "No error",
                    
                    "message": "Operation successful",
                    
                    "errorReason": "N/A",
                    
                    "trackingId": "04de7a0a-101d-4d87-9f72-857c15783f79"
                    
                    },
                    
                    "destination": {
                    
                    "accountNumber": "123456789",
                    
                    "type": "SAVINGS"
                    }
                    }
                    ]
                    """;

    public static final String ACCOUNTS_RESPONSE =
            """
                    "internalAccounts": [
                    
                    {
                    
                    {
                    
                    "accountNumber": "770401",
                    
                    "sortCode": "2618046000000",
                    
                    "accountType": "1001776000",
                    
                    "episp": {
                    
                    "epispId": "LYDS",
                    
                    "epispName": "Lloyds Bank",
                    
                    "providerName": "Lloyds Bank",
                    
                    "image": null
                    
                    }
                    
                    },
                    
                    {
                    "accountNumber": "770401",
                    
                    "sortCode": "2618046000000",
                    
                    "accountType": "1001776000",
                    
                    "episp": {
                    
                    "epispId": "LYDS",
                    
                    "epispName": "Lloyds Bank",
                    
                    "providerName": "Lloyds Bank",
                    
                    "image": null
                    }
                    },
                    
                    {
                    
                    "accountNumber":
                    
                    "770401",
                    
                    "sortCode": "2618046000001",
                    
                    "accountType": "1001776000",
                    
                    "episp": {
                    
                    "epispId": "LYDS",
                    
                    "epispName": "Lloyds Bank",
                    
                    "providerName": "Lloyds Bank",
                    
                    "image": null
                    
                    }
                    
                    }
                    ],
                    
                    "externalAccounts": [
                    
                    {
                    
                    "accountName": "Current Account1
                    
                    "accountNumber": "1306791",
                    
                    "id": "tr4te43576565ftfhe",
                    
                    "type": "EXTERNAL CURRENT ACCOUNT",
                    
                    "creditDebitIndicator": "Credit",
                    
                    "consentStatus": "Authorised",
                    
                    "consentTS": "2022-11-02 09:20:56.181",
                    
                    "overdraftLimit": {
                    
                    "amount":
                    
                    null,
                    
                    "currency": null
                    
                    },
                    
                    "balance": {
                    
                    "amount":
                    
                    1000,
                    
                    "currency": "GBP"
                    
                    },
                    
                    "balanceExcludingOverdraft": {
                    
                    "amount": 1000,
                    
                    "currency": "GBP"
                    
                    },
                    
                    "includedCreditLineDetails": [],
                    
                    "excludedCreditLineDetails": [],
                    
                    "consentExpiryDate": "2023-02-01T15:48:062",
                    "errorInfo": null,
                    
                    "consentId": "30386",
                    
                    "reconfirmationDate": "2023-02-01T15:48:062"
                    
                    "reconfirmationDays": 89,
                    
                    "reconfirmationStatus": "Active",
                    
                    "providerId":
                    
                    "HFX",
                    
                    "providerName": "Halifax",
                    
                    "sortCode": "110088",
                    
                    "capabilityFlag": true,
                    
                    "episp": {
                    
                    "epispId": "HFX",
                    
                    "epispName": "Halifax",
                    
                    "providerName": "Halifax",
                    
                    "image": null
                    
                    },
                    
                    "recent": false,
                    
                    "isAccountReconsented": false,
                    
                    "isSelected": true
                    },
                    {
                    
                    "accountName": "Current Account 2",
                    
                    "accountNumber": "1306791",
                    
                    "id": "tr4te43576565ftfh1",
                    
                    "type": "EXTERNAL CURRENT ACCOUNT",
                    
                    "creditDebitIndicator": "Credit",
                    
                    "consentStatus": "Authorised",
                    
                    "consentTS": "2022-11-02 09:20:56.181",
                    
                    "overdraftLimit": {
                    
                    "amount":
                    
                    null,
                    
                    "currency": null
                    
                    },
                    
                    "balance": {
                    
                    "amount":
                    
                    1000,
                    
                    "currency":
                    
                    "GBP"
                    
                    },
                    
                    "balanceExcludingoverdraft": {
                    
                    "amount": 1000,
                    
                    "currency": "GBP"
                    },
                    "includedCreditLineDetails": [],
                    
                    "excludedCreditLineDetails": [],
                    
                    T
                    
                    "consentExpiryDate": "2023-02-01T15:48:062",
                    
                    "errorInfo": null,
                    
                    "consentId": "30386",
                    
                    "reconfirmationDate": "2023-02-01T15:48:062",
                    
                    89, "reconfirmationDays":
                    
                    "reconfirmationStatus": "Active",
                    
                    "providerId": "HFX",
                    
                    "providerName": "Halifax",
                    
                    "sortCode": "110088",
                    
                    "capabilityFlag": true,
                    
                    "episp": {
                    
                    "epispId": "HFX",
                    
                    "epispName": "Halifax",
                    
                    "providerName": "Halifax",
                    
                    "image": null
                    
                    },
                    
                    "recent": false,
                    
                    "isAccountReconsented": false,
                    
                    "isSelected": true
                    
                    },
                    
                    "otherProviders": [
                    
                    I
                    
                    {
                    
                    "epispId": "AIB",
                    
                    "epispName": "Allied Irish Bank",
                    
                    "providerName": "Allied Irish Bank",
                    
                    "image": null
                    
                    },
                    
                    {
                    
                    "epispId": "AMX",
                    
                    "epispName": "American Express", "providerName": "American Express",
                    
                    "image": null
                    
                    },
                    
                    {
                    
                    "epispId": "BOS",
                    
                    "epispName": "Bank of Scotland",
                    
                    "providerName": "Bank of Scotland",
                    
                    "image": null
                    
                    },
                    
                    {
                    
                    "epispId": "BLYCARD",
                    
                    "epispName": "Barclaycard",
                    
                    "providerName": "Barclaycard",
                    
                    "image": null
                    
                    },
                    
                    {
                    "epispId": "BLY",
                    
                    "epispName": "Barclays",
                    
                    "providerName": "Barclays",
                    
                    "image": null
                    
                    },
                    
                    {
                    "epispId": "CAA",
                    
                    "epispName": "Carter Allen",
                    
                    "providerName": "Carter Allen",
                    
                    "image": null
                    
                    },
                    
                    {
                    "epispId": "COC",
                    
                    "epispName": "Coutts",
                    
                    "providerName": "Coutts",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "DAN",
                    
                    "epispName": "Danske bank",
                    
                    "providerName": "Danske bank",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "FD",
                    
                    "epispName": "First Direct",
                    
                    "providerName": "First Direct",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "HSBC",
                    
                    "epispName": "HSBC",
                    
                    "providerName": "HSBC",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "HFX",
                    
                    "epispName": "Halifax",
                    
                    "providerName": "Halifax",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "LYDS",
                    
                    "epispName": "Lloyds Bank",
                    
                    "providerName": "Lloyds Bank",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "MS",
                    
                    "epispName": "M&S Bank",
                    
                    "providerName": "M&S Bank",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "MBNA",
                    
                    "epispName": "MBNA Credit Card",
                    
                    "providerName": "MBNA Credit Card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "MNZ",
                    
                    "epispName": "Monzo",
                    
                    "providerName": "Monzo",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "NNW",
                    
                    "epispName": "Nationwide",
                    
                    "providerName": "Nationwide",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "NTW",
                    
                    "epispName": "Natwest",
                    
                    "providerName": "Natwest",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "RBS",
                    
                    "epispName": "RBS",
                    
                    "providerName": "RBS",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "RVT",
                    
                    "epispName": "Revolut",
                    
                    "providerName": "Revolut",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "SBR",
                    
                    "epispName": "Sainsbury's Bank",
                    
                    "providerName": "Sainsbury's Bank",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "STD",
                    
                    "epispName": "Santander",
                    
                    "providerName": "Santander",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "TSB",
                    
                    "epispName": "TSB",
                    
                    "providerName": "TSB",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "TES",
                    
                    "epispName": "Tesco Bank",
                    
                    "providerName": "Tesco Bank",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "VNM",
                    
                    "epispName": "Virgin Money",
                    
                    "providerName": "Virgin Money",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "ULB",
                    
                    "epispName": "Ulster Bank",
                    
                    "providerName": "Ulster Bank",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "COP",
                    
                    "epispName": "The Co-operative Bank",
                    
                    "providerName": "The Co-operative Bank",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "SMI",
                    
                    "epispName": "Smile",
                    
                    "providerName": "Smile",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "CAP",
                    
                    "epispName": "Capital One",
                    
                    "providerName": "Capital One",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "AQA",
                    
                    "epispName": "Aqua credit card",
                    
                    "providerName": "Aqua credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "ARG",
                    
                    "epispName": "Agros credit card",
                    
                    "providerName": "Agros credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "BIP",
                    
                    "epispName": "BIP credit card",
                    
                    "providerName": "BIP credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "BUR",
                    
                    "epispName": "Burton credit card",
                    
                    "providerName": "Burton credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "DEB",
                    
                    "epispName": "Debenhams credit card",
                    
                    "providerName": "Debenhams credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "DOR",
                    
                    "epispName": "Dorothy Perkins credit card",
                    
                    "providerName": "Dorothy Perkins credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "EVA",
                    
                    "epispName": "Evans credit card",
                    
                    "providerName": "Evans credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "FLU",
                    
                    "epispName": "Fluid credit card",
                    
                    "providerName": "Fluid credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "JOL",
                    
                    "epispName": "Johns Lewis credit card",
                    
                    "providerName": "Johns Lewis credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "MAR",
                    
                    "epispName": "Marbles credit card",
                    
                    "providerName": "Marbles credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "NEP",
                    
                    "epispName": "NewPay credit card",
                    
                    "providerName": "NewPay credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "OPU",
                    
                    "epispName": "Opus credit card",
                    
                    "providerName": "Opus credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "PUL",
                    
                    "epispName": "Pulse credit card",
                    
                    "providerName": "Pulse credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "TUI",
                    
                    "epispName": "Tui credit card",
                    
                    "providerName": "Tui credit card",
                    
                    "image": null
                    
                    },
                    {
                    "epispId": "WAL",
                    
                    "epispName": "Wallis credit card",
                    
                    "providerName": "Wallis credit card",
                    
                    "image": null
                    
                    }
                    ]
                    }
                    """;
}
