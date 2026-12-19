package com.alibaba.sdk.android.oss.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum OSSRetryType extends Enum<OSSRetryType> {
    private static final /* synthetic */ OSSRetryType[] $VALUES = null;
    public static final OSSRetryType OSSRetryTypeShouldFixedTimeSkewedAndRetry = null;
    public static final OSSRetryType OSSRetryTypeShouldNotRetry = null;
    public static final OSSRetryType OSSRetryTypeShouldRetry = null;

    static {
        OSSRetryType r0 = new OSSRetryType("OSSRetryTypeShouldNotRetry", 0);
        OSSRetryTypeShouldNotRetry = r0;
        OSSRetryType r1 = new OSSRetryType("OSSRetryTypeShouldRetry", 1);
        OSSRetryTypeShouldRetry = r1;
        OSSRetryType r3 = new OSSRetryType("OSSRetryTypeShouldFixedTimeSkewedAndRetry", 2);
        OSSRetryTypeShouldFixedTimeSkewedAndRetry = r3;
        $VALUES = new OSSRetryType[]{r0, r1, r3};
    }

    private OSSRetryType(String r1, int r2) {
        super(r1, r2);
    }

    public static OSSRetryType valueOf(String r1) {
        return (OSSRetryType) Enum.valueOf(OSSRetryType.class, r1);
    }

    public static OSSRetryType[] values() {
        return (OSSRetryType[]) $VALUES.clone();
    }
}
