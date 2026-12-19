package com.yy.base.imageloader.strategy;

/* JADX INFO: loaded from: classes5.dex */
public final enum StrategyType extends Enum<StrategyType> {
    private static final /* synthetic */ StrategyType[] $VALUES = null;
    public static final StrategyType HTTP = null;
    public static final StrategyType HTTPS = null;
    String mType;

    static {
        StrategyType r0 = new StrategyType("HTTP", 0, "http");
        HTTP = r0;
        StrategyType r1 = new StrategyType("HTTPS", 1, "https");
        HTTPS = r1;
        $VALUES = new StrategyType[]{r0, r1};
    }

    private StrategyType(String r1, int r2, String r3) {
        super(r1, r2);
        this.mType = r3;
    }

    public static StrategyType valueOf(String r1) {
        return (StrategyType) Enum.valueOf(StrategyType.class, r1);
    }

    public static StrategyType[] values() {
        return (StrategyType[]) $VALUES.clone();
    }
}
