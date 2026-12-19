package com.duowan.sword.downgrade;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum PerfType extends Enum<PerfType> {
    private static final /* synthetic */ PerfType[] $VALUES = null;
    public static final PerfType BATTERY = null;
    public static final PerfType CPU = null;
    public static final PerfType MEMORY = null;

    private static final /* synthetic */ PerfType[] $values() {
        return new PerfType[]{CPU, MEMORY, BATTERY};
    }

    static {
        CPU = new PerfType("CPU", 0);
        MEMORY = new PerfType("MEMORY", 1);
        BATTERY = new PerfType("BATTERY", 2);
        $VALUES = $values();
    }

    private PerfType(String r1, int r2) {
        super(r1, r2);
    }

    public static PerfType valueOf(String r1) {
        return (PerfType) Enum.valueOf(PerfType.class, r1);
    }

    public static PerfType[] values() {
        return (PerfType[]) $VALUES.clone();
    }
}
