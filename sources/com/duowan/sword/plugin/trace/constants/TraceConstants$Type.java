package com.duowan.sword.plugin.trace.constants;

/* JADX INFO: loaded from: classes2.dex */
public final enum TraceConstants$Type extends Enum<TraceConstants$Type> {
    private static final /* synthetic */ TraceConstants$Type[] $VALUES = null;
    public static final TraceConstants$Type ANR = null;
    public static final TraceConstants$Type LAG = null;
    public static final TraceConstants$Type NORMAL = null;
    public static final TraceConstants$Type STARTUP = null;

    static {
        TraceConstants$Type r0 = new TraceConstants$Type("NORMAL", 0);
        NORMAL = r0;
        TraceConstants$Type r1 = new TraceConstants$Type("ANR", 1);
        ANR = r1;
        TraceConstants$Type r3 = new TraceConstants$Type("STARTUP", 2);
        STARTUP = r3;
        TraceConstants$Type r5 = new TraceConstants$Type("LAG", 3);
        LAG = r5;
        $VALUES = new TraceConstants$Type[]{r0, r1, r3, r5};
    }

    private TraceConstants$Type(String r1, int r2) {
        super(r1, r2);
    }

    public static TraceConstants$Type valueOf(String r1) {
        return (TraceConstants$Type) Enum.valueOf(TraceConstants$Type.class, r1);
    }

    public static TraceConstants$Type[] values() {
        return (TraceConstants$Type[]) $VALUES.clone();
    }
}
