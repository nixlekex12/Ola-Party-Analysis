package com.yy.hiyo.wallet.ad.v3;

/* JADX INFO: loaded from: classes9.dex */
public final enum AdLimitStatus extends Enum<AdLimitStatus> {
    private static final /* synthetic */ AdLimitStatus[] $VALUES = null;
    public static final AdLimitStatus DAY_LIMIT = null;
    public static final AdLimitStatus NONE = null;
    public static final AdLimitStatus TIME_LIMIT = null;

    private static final /* synthetic */ AdLimitStatus[] $values() {
        return new AdLimitStatus[]{NONE, TIME_LIMIT, DAY_LIMIT};
    }

    static {
        NONE = new AdLimitStatus("NONE", 0);
        TIME_LIMIT = new AdLimitStatus("TIME_LIMIT", 1);
        DAY_LIMIT = new AdLimitStatus("DAY_LIMIT", 2);
        $VALUES = $values();
    }

    private AdLimitStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static AdLimitStatus valueOf(String r1) {
        return (AdLimitStatus) Enum.valueOf(AdLimitStatus.class, r1);
    }

    public static AdLimitStatus[] values() {
        return (AdLimitStatus[]) $VALUES.clone();
    }
}
