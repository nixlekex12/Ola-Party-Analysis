package com.yy.base.imageloader.strategy;

/* JADX INFO: loaded from: classes5.dex */
public final enum StrategyStatus extends Enum<StrategyStatus> {
    private static final /* synthetic */ StrategyStatus[] $VALUES = null;
    public static final StrategyStatus FAIL = null;
    public static final StrategyStatus FINAL = null;
    public static final StrategyStatus START = null;
    public static final StrategyStatus SUCESS = null;

    static {
        StrategyStatus r0 = new StrategyStatus("FINAL", 0);
        FINAL = r0;
        StrategyStatus r1 = new StrategyStatus("START", 1);
        START = r1;
        StrategyStatus r3 = new StrategyStatus("SUCESS", 2);
        SUCESS = r3;
        StrategyStatus r5 = new StrategyStatus("FAIL", 3);
        FAIL = r5;
        $VALUES = new StrategyStatus[]{r0, r1, r3, r5};
    }

    private StrategyStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static StrategyStatus valueOf(String r1) {
        return (StrategyStatus) Enum.valueOf(StrategyStatus.class, r1);
    }

    public static StrategyStatus[] values() {
        return (StrategyStatus[]) $VALUES.clone();
    }
}
