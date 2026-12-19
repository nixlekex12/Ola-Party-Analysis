package com.ycloud.api.common;

/* JADX INFO: loaded from: classes4.dex */
public final enum TransitionType extends Enum<TransitionType> {
    private static final /* synthetic */ TransitionType[] $VALUES = null;
    public static final TransitionType Crosswarp = null;
    public static final TransitionType Fade = null;
    public static final TransitionType Fold = null;
    public static final TransitionType NULLFILTER = null;
    public static final TransitionType PinWheel = null;
    public static final TransitionType Radial = null;
    public static final TransitionType WaveGraffiti = null;

    static {
        TransitionType r0 = new TransitionType("NULLFILTER", 0);
        NULLFILTER = r0;
        TransitionType r1 = new TransitionType("Fade", 1);
        Fade = r1;
        TransitionType r3 = new TransitionType("Fold", 2);
        Fold = r3;
        TransitionType r5 = new TransitionType("WaveGraffiti", 3);
        WaveGraffiti = r5;
        TransitionType r7 = new TransitionType("Crosswarp", 4);
        Crosswarp = r7;
        TransitionType r9 = new TransitionType("Radial", 5);
        Radial = r9;
        TransitionType r11 = new TransitionType("PinWheel", 6);
        PinWheel = r11;
        $VALUES = new TransitionType[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private TransitionType(String r1, int r2) {
        super(r1, r2);
    }

    public static TransitionType valueOf(String r1) {
        return (TransitionType) Enum.valueOf(TransitionType.class, r1);
    }

    public static TransitionType[] values() {
        return (TransitionType[]) $VALUES.clone();
    }
}
