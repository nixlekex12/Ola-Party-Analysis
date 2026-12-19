package com.yy.framework.core.ui.svga.cropimage;

/* JADX INFO: loaded from: classes5.dex */
final enum PivotPoint extends Enum<PivotPoint> {
    private static final /* synthetic */ PivotPoint[] $VALUES = null;
    public static final PivotPoint CENTER = null;
    public static final PivotPoint CENTER_BOTTOM = null;
    public static final PivotPoint CENTER_TOP = null;
    public static final PivotPoint LEFT_BOTTOM = null;
    public static final PivotPoint LEFT_CENTER = null;
    public static final PivotPoint LEFT_TOP = null;
    public static final PivotPoint RIGHT_BOTTOM = null;
    public static final PivotPoint RIGHT_CENTER = null;
    public static final PivotPoint RIGHT_TOP = null;

    static {
        PivotPoint r0 = new PivotPoint("LEFT_TOP", 0);
        LEFT_TOP = r0;
        PivotPoint r1 = new PivotPoint("LEFT_CENTER", 1);
        LEFT_CENTER = r1;
        PivotPoint r3 = new PivotPoint("LEFT_BOTTOM", 2);
        LEFT_BOTTOM = r3;
        PivotPoint r5 = new PivotPoint("CENTER_TOP", 3);
        CENTER_TOP = r5;
        PivotPoint r7 = new PivotPoint("CENTER", 4);
        CENTER = r7;
        PivotPoint r9 = new PivotPoint("CENTER_BOTTOM", 5);
        CENTER_BOTTOM = r9;
        PivotPoint r11 = new PivotPoint("RIGHT_TOP", 6);
        RIGHT_TOP = r11;
        PivotPoint r13 = new PivotPoint("RIGHT_CENTER", 7);
        RIGHT_CENTER = r13;
        PivotPoint r15 = new PivotPoint("RIGHT_BOTTOM", 8);
        RIGHT_BOTTOM = r15;
        $VALUES = new PivotPoint[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    private PivotPoint(String r1, int r2) {
        super(r1, r2);
    }

    public static PivotPoint valueOf(String r1) {
        return (PivotPoint) Enum.valueOf(PivotPoint.class, r1);
    }

    public static PivotPoint[] values() {
        return (PivotPoint[]) $VALUES.clone();
    }
}
