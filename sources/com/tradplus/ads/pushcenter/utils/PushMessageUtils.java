package com.tradplus.ads.pushcenter.utils;

import com.tradplus.ads.base.util.TradPlusDataConstants;

/* JADX INFO: loaded from: classes4.dex */
public class PushMessageUtils {
    private static PushMessageUtils instance;

    public static final enum PushStatus extends Enum<PushStatus> {
        private static final /* synthetic */ PushStatus[] $VALUES = null;
        public static final PushStatus BIDDING_IMP_AD = null;
        public static final PushStatus BIDDING_LOAD_AD = null;
        public static final PushStatus BIDDING_LOAD_START_AD = null;
        public static final PushStatus BIDDING_LOAD_TPSERVICE_AD = null;
        public static final PushStatus BIDDING_LOSS_AD = null;
        public static final PushStatus BIDDING_WIN_AD = null;
        public static final PushStatus EV_ADVIDEO_REWARD = null;
        public static final PushStatus EV_AD_IMP_ECPM = null;
        public static final PushStatus EV_AD_VIDEO_CLOSE = null;
        public static final PushStatus EV_AD_VIDEO_SHOW_ERROR = null;
        public static final PushStatus EV_AD_VIDEO_START = null;
        public static final PushStatus EV_ALLLOAD_NETWORK_AD_END = null;
        public static final PushStatus EV_CLICK_AD = null;
        public static final PushStatus EV_CONFIRM_USER_IS_VIEW_AD = null;
        public static final PushStatus EV_IS_READY = null;
        public static final PushStatus EV_LOAD_AD = null;
        public static final PushStatus EV_LOAD_AD_START = null;
        public static final PushStatus EV_LOAD_FIRST_NETWORK_AD = null;
        public static final PushStatus EV_LOAD_NETWORK_AD = null;
        public static final PushStatus EV_LOAD_NETWORK_AD_START = null;
        public static final PushStatus EV_LOAD_NETWORK_AD_TIMEOUT_SUCCESS = null;
        public static final PushStatus EV_ONCE_LOAD_NETWORK_AD = null;
        public static final PushStatus EV_PRE_LOAD_ADCONF = null;
        public static final PushStatus EV_PRE_LOAD_ADCONF_START = null;
        public static final PushStatus EV_RELOAD = null;
        public static final PushStatus EV_REQ_APP_DATA_ZERO = null;
        public static final PushStatus EV_REQ_APP_USED_TIME = null;
        public static final PushStatus EV_REQ_CRASH_MESSAGE = null;
        public static final PushStatus EV_REQ_INIT_RESULT = null;
        public static final PushStatus EV_REQ_OPEN_API = null;
        public static final PushStatus EV_REQ_OPEN_API_START = null;
        public static final PushStatus EV_REQ_PRIVACY_RESULT = null;
        public static final PushStatus EV_SHOW_AD = null;
        public static final PushStatus EV_SHOW_AD_START = null;
        private final String value;

        private static /* synthetic */ PushStatus[] $values() {
            return new PushStatus[]{EV_REQ_APP_USED_TIME, EV_REQ_CRASH_MESSAGE, EV_REQ_APP_DATA_ZERO, EV_REQ_OPEN_API_START, EV_REQ_OPEN_API, EV_REQ_PRIVACY_RESULT, EV_REQ_INIT_RESULT, EV_PRE_LOAD_ADCONF_START, EV_PRE_LOAD_ADCONF, EV_RELOAD, EV_LOAD_AD_START, EV_LOAD_AD, BIDDING_LOAD_START_AD, BIDDING_LOAD_AD, BIDDING_LOAD_TPSERVICE_AD, BIDDING_WIN_AD, BIDDING_LOSS_AD, EV_LOAD_NETWORK_AD_START, EV_LOAD_NETWORK_AD, EV_LOAD_NETWORK_AD_TIMEOUT_SUCCESS, EV_LOAD_FIRST_NETWORK_AD, EV_ONCE_LOAD_NETWORK_AD, EV_ALLLOAD_NETWORK_AD_END, EV_CONFIRM_USER_IS_VIEW_AD, EV_IS_READY, EV_SHOW_AD_START, EV_SHOW_AD, EV_CLICK_AD, EV_AD_VIDEO_START, EV_AD_IMP_ECPM, BIDDING_IMP_AD, EV_AD_VIDEO_SHOW_ERROR, EV_AD_VIDEO_CLOSE, EV_ADVIDEO_REWARD};
        }

        static {
            EV_REQ_APP_USED_TIME = new PushStatus("EV_REQ_APP_USED_TIME", 0, "20");
            EV_REQ_CRASH_MESSAGE = new PushStatus("EV_REQ_CRASH_MESSAGE", 1, "21");
            EV_REQ_APP_DATA_ZERO = new PushStatus("EV_REQ_APP_DATA_ZERO", 2, "50");
            EV_REQ_OPEN_API_START = new PushStatus("EV_REQ_OPEN_API_START", 3, "100");
            EV_REQ_OPEN_API = new PushStatus("EV_REQ_OPEN_API", 4, "200");
            EV_REQ_PRIVACY_RESULT = new PushStatus("EV_REQ_PRIVACY_RESULT", 5, "210");
            EV_REQ_INIT_RESULT = new PushStatus("EV_REQ_INIT_RESULT", 6, "250");
            EV_PRE_LOAD_ADCONF_START = new PushStatus("EV_PRE_LOAD_ADCONF_START", 7, "300");
            EV_PRE_LOAD_ADCONF = new PushStatus("EV_PRE_LOAD_ADCONF", 8, "400");
            EV_RELOAD = new PushStatus("EV_RELOAD", 9, "405");
            EV_LOAD_AD_START = new PushStatus("EV_LOAD_AD_START", 10, "500");
            EV_LOAD_AD = new PushStatus("EV_LOAD_AD", 11, "600");
            BIDDING_LOAD_START_AD = new PushStatus("BIDDING_LOAD_START_AD", 12, "610");
            BIDDING_LOAD_AD = new PushStatus("BIDDING_LOAD_AD", 13, "611");
            BIDDING_LOAD_TPSERVICE_AD = new PushStatus("BIDDING_LOAD_TPSERVICE_AD", 14, "615");
            BIDDING_WIN_AD = new PushStatus("BIDDING_WIN_AD", 15, "620");
            BIDDING_LOSS_AD = new PushStatus("BIDDING_LOSS_AD", 16, "621");
            EV_LOAD_NETWORK_AD_START = new PushStatus("EV_LOAD_NETWORK_AD_START", 17, "700");
            EV_LOAD_NETWORK_AD = new PushStatus("EV_LOAD_NETWORK_AD", 18, "800");
            EV_LOAD_NETWORK_AD_TIMEOUT_SUCCESS = new PushStatus("EV_LOAD_NETWORK_AD_TIMEOUT_SUCCESS", 19, "801");
            EV_LOAD_FIRST_NETWORK_AD = new PushStatus("EV_LOAD_FIRST_NETWORK_AD", 20, "805");
            EV_ONCE_LOAD_NETWORK_AD = new PushStatus("EV_ONCE_LOAD_NETWORK_AD", 21, "808");
            EV_ALLLOAD_NETWORK_AD_END = new PushStatus("EV_ALLLOAD_NETWORK_AD_END", 22, "810");
            EV_CONFIRM_USER_IS_VIEW_AD = new PushStatus("EV_CONFIRM_USER_IS_VIEW_AD", 23, "850");
            EV_IS_READY = new PushStatus("EV_IS_READY", 24, "900");
            EV_SHOW_AD_START = new PushStatus("EV_SHOW_AD_START", 25, "1000");
            EV_SHOW_AD = new PushStatus("EV_SHOW_AD", 26, "1100");
            EV_CLICK_AD = new PushStatus("EV_CLICK_AD", 27, "1200");
            EV_AD_VIDEO_START = new PushStatus("EV_AD_VIDEO_START", 28, "1300");
            EV_AD_IMP_ECPM = new PushStatus("EV_AD_IMP_ECPM", 29, "1310");
            BIDDING_IMP_AD = new PushStatus("BIDDING_IMP_AD", 30, "1320");
            EV_AD_VIDEO_SHOW_ERROR = new PushStatus("EV_AD_VIDEO_SHOW_ERROR", 31, "1350");
            EV_AD_VIDEO_CLOSE = new PushStatus("EV_AD_VIDEO_CLOSE", 32, "1400");
            EV_ADVIDEO_REWARD = new PushStatus("EV_ADVIDEO_REWARD", 33, "1500");
            $VALUES = $values();
        }

        private PushStatus(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static PushStatus valueOf(String r1) {
            return (PushStatus) Enum.valueOf(PushStatus.class, r1);
        }

        public static PushStatus[] values() {
            return (PushStatus[]) $VALUES.clone();
        }

        public String getValue() {
            return this.value;
        }
    }

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type EV_ADX = null;
        public static final Type EV_CROSSPRO = null;
        public static final Type EV_TRACK = null;
        public static final Type EV_TRADPLUS = null;
        public static final Type EV_TRADPLUS_CONFIG = null;
        private final int value;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{EV_TRADPLUS, EV_CROSSPRO, EV_TRACK, EV_TRADPLUS_CONFIG, EV_ADX};
        }

        static {
            EV_TRADPLUS = new Type("EV_TRADPLUS", 0, 1);
            EV_CROSSPRO = new Type("EV_CROSSPRO", 1, 2);
            EV_TRACK = new Type("EV_TRACK", 2, 3);
            EV_TRADPLUS_CONFIG = new Type("EV_TRADPLUS_CONFIG", 3, 4);
            EV_ADX = new Type("EV_ADX", 4, 5);
            $VALUES = $values();
        }

        private Type(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public PushMessageUtils() {
    }

    public static String getCacheType(int r1) {
        if (r1 != TradPlusDataConstants.CACHETRADPLUSTYPE) goto L7;
        return "TradPlus";
    L7:
        if (r1 != TradPlusDataConstants.CACHETYPE) goto L11;
        return "CrossPro";
    L11:
        if (r1 != TradPlusDataConstants.TRACKTYPE) goto L14;
        return "Track";
    L14:
        return "";
    }

    public static PushMessageUtils getInstance() {
        if (instance != null) goto L6;
        instance = new PushMessageUtils();
    L6:
        return instance;
    }
}
