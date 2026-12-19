package com.yy.mediaservice;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum PlayerErrorReason extends Enum<PlayerErrorReason> {
    private static final /* synthetic */ PlayerErrorReason[] $VALUES = null;
    public static final PlayerErrorReason TIMEOUT = null;
    public static final PlayerErrorReason UNKNOWN = null;

    private static final /* synthetic */ PlayerErrorReason[] $values() {
        return new PlayerErrorReason[]{UNKNOWN, TIMEOUT};
    }

    static {
        UNKNOWN = new PlayerErrorReason(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        TIMEOUT = new PlayerErrorReason("TIMEOUT", 1);
        $VALUES = $values();
    }

    private PlayerErrorReason(String r1, int r2) {
        super(r1, r2);
    }

    public static PlayerErrorReason valueOf(String r1) {
        return (PlayerErrorReason) Enum.valueOf(PlayerErrorReason.class, r1);
    }

    public static PlayerErrorReason[] values() {
        return (PlayerErrorReason[]) $VALUES.clone();
    }
}
