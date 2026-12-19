package com.bytedance.sdk.component.embedapplog;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes.dex */
public class PangleEncryptConstant {

    public static final enum CryptDataScene extends Enum<CryptDataScene> {
        private static final /* synthetic */ CryptDataScene[] $VALUES = null;
        public static final CryptDataScene APP_LOG = null;
        public static final CryptDataScene BIDDING_TOKEN = null;
        public static final CryptDataScene DISLIKE = null;
        public static final CryptDataScene DUAL_EVENT = null;
        public static final CryptDataScene GET_ADS = null;
        public static final CryptDataScene REWARD_VERIFY = null;
        public static final CryptDataScene SETTINGS = null;
        public static final CryptDataScene STATS_LOG = null;
        public static final CryptDataScene UNKNOWN = null;
        private final int value;

        static {
            CryptDataScene r0 = new CryptDataScene(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
            UNKNOWN = r0;
            CryptDataScene r1 = new CryptDataScene("SETTINGS", 1, 1);
            SETTINGS = r1;
            CryptDataScene r3 = new CryptDataScene("GET_ADS", 2, 2);
            GET_ADS = r3;
            CryptDataScene r5 = new CryptDataScene("APP_LOG", 3, 3);
            APP_LOG = r5;
            CryptDataScene r7 = new CryptDataScene("STATS_LOG", 4, 4);
            STATS_LOG = r7;
            CryptDataScene r9 = new CryptDataScene("REWARD_VERIFY", 5, 5);
            REWARD_VERIFY = r9;
            CryptDataScene r11 = new CryptDataScene("DISLIKE", 6, 6);
            DISLIKE = r11;
            CryptDataScene r13 = new CryptDataScene("BIDDING_TOKEN", 7, 7);
            BIDDING_TOKEN = r13;
            CryptDataScene r15 = new CryptDataScene("DUAL_EVENT", 8, 8);
            DUAL_EVENT = r15;
            $VALUES = new CryptDataScene[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        }

        private CryptDataScene(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static CryptDataScene valueOf(String r1) {
            return (CryptDataScene) Enum.valueOf(CryptDataScene.class, r1);
        }

        public static CryptDataScene[] values() {
            return (CryptDataScene[]) $VALUES.clone();
        }

        public int value() {
            return this.value;
        }
    }

    public PangleEncryptConstant() {
    }
}
