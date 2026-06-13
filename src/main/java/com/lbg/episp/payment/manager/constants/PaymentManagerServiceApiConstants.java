package com.lbg.episp.payment.manager.constants;

import java.util.Arrays;

import java.util.List;


public class PaymentManagerServiceApiConstants {

    private PaymentManagerServiceApiConstants() {

    }
    public static final String STORED_PROCEDURE_NAME = "RETRIEVE_AGENT_DETAIL_PRC_3915";

    public static final String BASE_URL = "https://link.tink.com/1.0/pay/direct/";

    public static final String CLIENT_ID_TINK = "41db4710286f44d1a73f0e78558ec935";

    public static final String PENDING_STATUS = "Pending";

    public static final List<String> STATUSES = Arrays.asList("Pending", "AWAITING_CREDENTIALS", "CREATED");

    public static final String SENT_STATUS = "SENT";

    public static final String SETTLED_PAYEE_STATUS = "SETTLED_PAYEE";

    public static final String SETTLED_PAYER_STATUS = "SETTLED_PAYER";

    public static final String FAILED_STATUS = "FAILED";

    public static final String CANCELLED_STATUS = "CANCELLED";

    public static final String MARKET = "GB";

    public static final String FIRST_NAME = "ABC";

    public static final String LAST_NAME = "DEF";

    public static final String RECIPIENT_NAME = "ABC DEF";

    public static final String INITIALS = "AB";

    public static final String EPISP_API_ERR_400_01 = "EPISP_API_ERR_400_01";

    public static final String EPISP_API_ERR_401_01 = "EPISP_API_ERR_401_01";

    public static final String EPISP_API_ERR_404_01 = "EPISP_API_ERR_404_01";

    public static final String EPISP_API_ERR_405_01 = "EPISP_API_ERR_405_01";

    public static final String EPISP_API_ERR_406_01 = "EPISP_API_ERR_406_01";

    public static final String EPISP_API_ERR_422_01 = "EPISP_API_ERR_422_01";

    public static final String EPISP_API_ERR_429_01 = "EPISP_API_ERR_429_01";

    public static final String EPISP_API_ERR_500_01 = "EPISP_API_ERR_500_01";

    public static final String EPISP_API_ERR_503_01 = "EPISP_API_ERR_503_01";

    public static final String EPISP_API_ERR_403_01 = "EPISP_API_ERR_403_01";

    public static final String RETURN_CODE_200002 = "200002";

    public static final String RETURN_CODE_200004 = "200004";

    public static final String RETURN_CODE_200806 = "200006";

    public static final String RETURN_CODE_SUCCESS = "9";

    public static final String ERROR = "ERROR";

    public static final String CREDIT_CARD = "Credit Card";

    public static final String PRODUCT_TYPE_CBS = "4";

    public static final String PRODUCT_TYPE_CC = "13";

    public static final String BANK_CODE_OFFSHORE = "47";

    public static final String USER_TYPE_C = "C";

    public static final String AMENDMENT_STATUS_A = "A";

    public static final String ROLE_CODE_010 = "010";

    public static final String STATUS_CODE_001 = "001";

    public static final String JOB_MANAGER_JOURNEY_ID = "EPISP_MM_JOB_MANAGER_001";

    public static final String PAYCC_JOURNEY_ID = "EPISP_PAYCCPISP_AL12554";

    public static final String AGG_JOURNEY_ID = "EPISP_MM_A66_AL88439";

    public static final String SW_JOURNEY_ID = "SW_RMI_AL16872";

    public static final String NEW_SAVINGS_JOURNEY_ID = "EPISP_Savings_AL17887";

    public static final String DOT_MENU_SAVINGS = "EPISP_PSA_3DOTMENU";

    public static final String DOT_MENU_CURRENT = "EPISP_PCA_3DOTMENU";
}