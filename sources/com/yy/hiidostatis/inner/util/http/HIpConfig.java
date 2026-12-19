package com.yy.hiidostatis.inner.util.http;

import com.yy.hiidostatis.api.HiidoSDK;

/* JADX INFO: loaded from: classes5.dex */
public final enum HIpConfig extends Enum<HIpConfig> {
    private static final /* synthetic */ HIpConfig[] $VALUES = null;
    public static final HIpConfig instance = null;

    static {
        HIpConfig r0 = new HIpConfig("instance", 0);
        instance = r0;
        $VALUES = new HIpConfig[]{r0};
    }

    private HIpConfig(String r1, int r2) {
        super(r1, r2);
    }

    public static HIpConfig valueOf(String r1) {
        return (HIpConfig) Enum.valueOf(HIpConfig.class, r1);
    }

    public static HIpConfig[] values() {
        return (HIpConfig[]) $VALUES.clone();
    }

    public String getHost(int r2) {
        if (r2 == 1) goto L9;
        if (r2 == 110) goto L9;
        return null;
    L9:
        return HiidoSDK.l();
    }
}
