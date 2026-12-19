package com.yy.mediaframework.gpuimage.custom;

/* JADX INFO: loaded from: classes8.dex */
public final enum PhonePerformanceLevel extends Enum<PhonePerformanceLevel> {
    private static final /* synthetic */ PhonePerformanceLevel[] $VALUES = null;
    public static final PhonePerformanceLevel Level_0 = null;
    public static final PhonePerformanceLevel Level_1 = null;
    public static final PhonePerformanceLevel Level_2 = null;

    static {
        PhonePerformanceLevel r0 = new PhonePerformanceLevel("Level_0", 0);
        Level_0 = r0;
        PhonePerformanceLevel r1 = new PhonePerformanceLevel("Level_1", 1);
        Level_1 = r1;
        PhonePerformanceLevel r3 = new PhonePerformanceLevel("Level_2", 2);
        Level_2 = r3;
        $VALUES = new PhonePerformanceLevel[]{r0, r1, r3};
    }

    private PhonePerformanceLevel(String r1, int r2) {
        super(r1, r2);
    }

    public static PhonePerformanceLevel valueOf(String r1) {
        return (PhonePerformanceLevel) Enum.valueOf(PhonePerformanceLevel.class, r1);
    }

    public static PhonePerformanceLevel[] values() {
        return (PhonePerformanceLevel[]) $VALUES.clone();
    }
}
