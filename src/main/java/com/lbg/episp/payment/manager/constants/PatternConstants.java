package com.lbg.episp.payment.manager.constants;

public class PatternConstants {

private PatternConstants() {}

public static final String DATE_FORMAT_UTC = "yyyy-MM-dd'T'HH:mm:ss'Z'";

public static final String DATE_FORMAT_AUDIT = "yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'";

public static final String UTC = "UTC";

public static final String PARTY_ID = "^[a-zA-Z0-9-]+$";

public static final String CLIENT_ID = "^[a-zA-Z0-9--]+$";

}