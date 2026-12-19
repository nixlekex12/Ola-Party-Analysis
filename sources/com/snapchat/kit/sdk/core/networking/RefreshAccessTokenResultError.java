package com.snapchat.kit.sdk.core.networking;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final enum RefreshAccessTokenResultError extends Enum<RefreshAccessTokenResultError> {
    private static final /* synthetic */ RefreshAccessTokenResultError[] $VALUES = null;
    public static final RefreshAccessTokenResultError BUSY = null;
    public static final RefreshAccessTokenResultError NETWORK_ERROR = null;
    public static final RefreshAccessTokenResultError NO_REFRESH_TOKEN = null;
    public static final RefreshAccessTokenResultError REVOKED_SESSION = null;
    public static final RefreshAccessTokenResultError UNKNOWN = null;

    static {
        RefreshAccessTokenResultError r0 = new RefreshAccessTokenResultError("NETWORK_ERROR", 0);
        NETWORK_ERROR = r0;
        RefreshAccessTokenResultError r1 = new RefreshAccessTokenResultError("REVOKED_SESSION", 1);
        REVOKED_SESSION = r1;
        RefreshAccessTokenResultError r3 = new RefreshAccessTokenResultError("NO_REFRESH_TOKEN", 2);
        NO_REFRESH_TOKEN = r3;
        RefreshAccessTokenResultError r5 = new RefreshAccessTokenResultError("BUSY", 3);
        BUSY = r5;
        RefreshAccessTokenResultError r7 = new RefreshAccessTokenResultError(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4);
        UNKNOWN = r7;
        $VALUES = new RefreshAccessTokenResultError[]{r0, r1, r3, r5, r7};
    }

    private RefreshAccessTokenResultError(String r1, int r2) {
        super(r1, r2);
    }

    public static RefreshAccessTokenResultError valueOf(String r1) {
        return (RefreshAccessTokenResultError) Enum.valueOf(RefreshAccessTokenResultError.class, r1);
    }

    public static RefreshAccessTokenResultError[] values() {
        return (RefreshAccessTokenResultError[]) $VALUES.clone();
    }
}
