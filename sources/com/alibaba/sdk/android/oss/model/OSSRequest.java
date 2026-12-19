package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class OSSRequest {
    private Enum CRC64;
    private boolean isAuthorizationRequired;

    public static final enum CRC64Config extends Enum<CRC64Config> {
        private static final /* synthetic */ CRC64Config[] $VALUES = null;
        public static final CRC64Config NO = null;
        public static final CRC64Config NULL = null;
        public static final CRC64Config YES = null;

        static {
            CRC64Config r0 = new CRC64Config("NULL", 0);
            NULL = r0;
            CRC64Config r1 = new CRC64Config("YES", 1);
            YES = r1;
            CRC64Config r3 = new CRC64Config("NO", 2);
            NO = r3;
            $VALUES = new CRC64Config[]{r0, r1, r3};
        }

        private CRC64Config(String r1, int r2) {
            super(r1, r2);
        }

        public static CRC64Config valueOf(String r1) {
            return (CRC64Config) Enum.valueOf(CRC64Config.class, r1);
        }

        public static CRC64Config[] values() {
            return (CRC64Config[]) $VALUES.clone();
        }
    }

    public OSSRequest() {
        this.isAuthorizationRequired = true;
        this.CRC64 = CRC64Config.NULL;
    }

    public Enum getCRC64() {
        return this.CRC64;
    }

    public boolean isAuthorizationRequired() {
        return this.isAuthorizationRequired;
    }

    public void setCRC64(Enum r1) {
        this.CRC64 = r1;
    }

    public void setIsAuthorizationRequired(boolean r1) {
        this.isAuthorizationRequired = r1;
    }
}
