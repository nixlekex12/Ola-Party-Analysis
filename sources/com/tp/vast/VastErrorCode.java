package com.tp.vast;

import com.tp.adx.sdk.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final enum VastErrorCode extends Enum<VastErrorCode> {
    public static final VastErrorCode GENERAL_COMPANION_AD_ERROR = null;
    public static final VastErrorCode GENERAL_LINEAR_AD_ERROR = null;
    public static final VastErrorCode NO_ADS_VAST_RESPONSE = null;
    public static final VastErrorCode UNDEFINED_ERROR = null;
    public static final VastErrorCode WRAPPER_TIMEOUT = null;
    public static final VastErrorCode XML_PARSING_ERROR = null;
    public static final /* synthetic */ VastErrorCode[] a = null;

    static {
        VastErrorCode r0 = new VastErrorCode("XML_PARSING_ERROR", 0, "100");
        XML_PARSING_ERROR = r0;
        VastErrorCode r1 = new VastErrorCode("WRAPPER_TIMEOUT", 1, "301");
        WRAPPER_TIMEOUT = r1;
        VastErrorCode r3 = new VastErrorCode("NO_ADS_VAST_RESPONSE", 2, "303");
        NO_ADS_VAST_RESPONSE = r3;
        VastErrorCode r5 = new VastErrorCode("GENERAL_LINEAR_AD_ERROR", 3, "400");
        GENERAL_LINEAR_AD_ERROR = r5;
        VastErrorCode r7 = new VastErrorCode("GENERAL_COMPANION_AD_ERROR", 4, "600");
        GENERAL_COMPANION_AD_ERROR = r7;
        VastErrorCode r9 = new VastErrorCode("UNDEFINED_ERROR", 5, "900");
        UNDEFINED_ERROR = r9;
        a = new VastErrorCode[]{r0, r1, r3, r5, r7, r9};
    }

    public VastErrorCode(String r1, int r2, String r3) {
        super(r1, r2);
        Preconditions.checkNotNull(r3, "errorCode cannot be null");
    }

    public static VastErrorCode valueOf(String r1) {
        return (VastErrorCode) Enum.valueOf(VastErrorCode.class, r1);
    }

    public static VastErrorCode[] values() {
        return (VastErrorCode[]) a.clone();
    }
}
