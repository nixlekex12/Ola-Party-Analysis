package com.ycloud.api.config;

/* JADX INFO: loaded from: classes4.dex */
public final enum ResolutionType extends Enum<ResolutionType> {
    private static final /* synthetic */ ResolutionType[] $VALUES = null;
    public static final ResolutionType R1080P = null;
    public static final ResolutionType R384X640 = null;
    public static final ResolutionType R540P = null;
    public static final ResolutionType R540X720 = null;
    public static final ResolutionType R576X1024 = null;
    public static final ResolutionType R720P = null;
    public static final ResolutionType R720X960 = null;

    static {
        ResolutionType r0 = new ResolutionType("R384X640", 0);
        R384X640 = r0;
        ResolutionType r1 = new ResolutionType("R540P", 1);
        R540P = r1;
        ResolutionType r3 = new ResolutionType("R540X720", 2);
        R540X720 = r3;
        ResolutionType r5 = new ResolutionType("R576X1024", 3);
        R576X1024 = r5;
        ResolutionType r7 = new ResolutionType("R720P", 4);
        R720P = r7;
        ResolutionType r9 = new ResolutionType("R720X960", 5);
        R720X960 = r9;
        ResolutionType r11 = new ResolutionType("R1080P", 6);
        R1080P = r11;
        $VALUES = new ResolutionType[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private ResolutionType(String r1, int r2) {
        super(r1, r2);
    }

    public static ResolutionType valueOf(String r1) {
        return (ResolutionType) Enum.valueOf(ResolutionType.class, r1);
    }

    public static ResolutionType[] values() {
        return (ResolutionType[]) $VALUES.clone();
    }
}
