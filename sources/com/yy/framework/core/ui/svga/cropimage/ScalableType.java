package com.yy.framework.core.ui.svga.cropimage;

/* JADX INFO: loaded from: classes5.dex */
public final enum ScalableType extends Enum<ScalableType> {
    private static final /* synthetic */ ScalableType[] $VALUES = null;
    public static final ScalableType CENTER = null;
    public static final ScalableType CENTER_BOTTOM = null;
    public static final ScalableType CENTER_BOTTOM_CROP = null;
    public static final ScalableType CENTER_CROP = null;
    public static final ScalableType CENTER_INSIDE = null;
    public static final ScalableType CENTER_TOP = null;
    public static final ScalableType CENTER_TOP_CROP = null;
    public static final ScalableType END_INSIDE = null;
    public static final ScalableType FIT_CENTER = null;
    public static final ScalableType FIT_END = null;
    public static final ScalableType FIT_START = null;
    public static final ScalableType FIT_XY = null;
    public static final ScalableType LEFT_BOTTOM = null;
    public static final ScalableType LEFT_BOTTOM_CROP = null;
    public static final ScalableType LEFT_CENTER = null;
    public static final ScalableType LEFT_CENTER_CROP = null;
    public static final ScalableType LEFT_TOP = null;
    public static final ScalableType LEFT_TOP_CROP = null;
    public static final ScalableType NONE = null;
    public static final ScalableType RIGHT_BOTTOM = null;
    public static final ScalableType RIGHT_BOTTOM_CROP = null;
    public static final ScalableType RIGHT_CENTER = null;
    public static final ScalableType RIGHT_CENTER_CROP = null;
    public static final ScalableType RIGHT_TOP = null;
    public static final ScalableType RIGHT_TOP_CROP = null;
    public static final ScalableType START_INSIDE = null;

    static {
        ScalableType r0 = new ScalableType("NONE", 0);
        NONE = r0;
        ScalableType r1 = new ScalableType("FIT_XY", 1);
        FIT_XY = r1;
        ScalableType r3 = new ScalableType("FIT_START", 2);
        FIT_START = r3;
        ScalableType r5 = new ScalableType("FIT_CENTER", 3);
        FIT_CENTER = r5;
        ScalableType r7 = new ScalableType("FIT_END", 4);
        FIT_END = r7;
        ScalableType r9 = new ScalableType("LEFT_TOP", 5);
        LEFT_TOP = r9;
        ScalableType r11 = new ScalableType("LEFT_CENTER", 6);
        LEFT_CENTER = r11;
        ScalableType r13 = new ScalableType("LEFT_BOTTOM", 7);
        LEFT_BOTTOM = r13;
        ScalableType r15 = new ScalableType("CENTER_TOP", 8);
        CENTER_TOP = r15;
        ScalableType r14 = new ScalableType("CENTER", 9);
        CENTER = r14;
        ScalableType r12 = new ScalableType("CENTER_BOTTOM", 10);
        CENTER_BOTTOM = r12;
        ScalableType r10 = new ScalableType("RIGHT_TOP", 11);
        RIGHT_TOP = r10;
        ScalableType r8 = new ScalableType("RIGHT_CENTER", 12);
        RIGHT_CENTER = r8;
        ScalableType r6 = new ScalableType("RIGHT_BOTTOM", 13);
        RIGHT_BOTTOM = r6;
        ScalableType r4 = new ScalableType("LEFT_TOP_CROP", 14);
        LEFT_TOP_CROP = r4;
        ScalableType r2 = new ScalableType("LEFT_CENTER_CROP", 15);
        LEFT_CENTER_CROP = r2;
        ScalableType r16 = new ScalableType("LEFT_BOTTOM_CROP", 16);
        LEFT_BOTTOM_CROP = r16;
        ScalableType r17 = new ScalableType("CENTER_TOP_CROP", 17);
        CENTER_TOP_CROP = r17;
        ScalableType r18 = new ScalableType("CENTER_CROP", 18);
        CENTER_CROP = r18;
        ScalableType r19 = new ScalableType("CENTER_BOTTOM_CROP", 19);
        CENTER_BOTTOM_CROP = r19;
        ScalableType r20 = new ScalableType("RIGHT_TOP_CROP", 20);
        RIGHT_TOP_CROP = r20;
        ScalableType r21 = new ScalableType("RIGHT_CENTER_CROP", 21);
        RIGHT_CENTER_CROP = r21;
        ScalableType r22 = new ScalableType("RIGHT_BOTTOM_CROP", 22);
        RIGHT_BOTTOM_CROP = r22;
        ScalableType r23 = new ScalableType("START_INSIDE", 23);
        START_INSIDE = r23;
        ScalableType r24 = new ScalableType("CENTER_INSIDE", 24);
        CENTER_INSIDE = r24;
        ScalableType r25 = new ScalableType("END_INSIDE", 25);
        END_INSIDE = r25;
        $VALUES = new ScalableType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25};
    }

    private ScalableType(String r1, int r2) {
        super(r1, r2);
    }

    public static ScalableType valueOf(String r1) {
        return (ScalableType) Enum.valueOf(ScalableType.class, r1);
    }

    public static ScalableType[] values() {
        return (ScalableType[]) $VALUES.clone();
    }
}
