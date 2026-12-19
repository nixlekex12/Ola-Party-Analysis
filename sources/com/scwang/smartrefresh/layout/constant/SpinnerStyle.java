package com.scwang.smartrefresh.layout.constant;

/* JADX INFO: loaded from: classes4.dex */
public final enum SpinnerStyle extends Enum<SpinnerStyle> {
    private static final /* synthetic */ SpinnerStyle[] $VALUES = null;
    public static final SpinnerStyle FixedBehind = null;
    public static final SpinnerStyle FixedFront = null;
    public static final SpinnerStyle MatchLayout = null;
    public static final SpinnerStyle Scale = null;
    public static final SpinnerStyle Translate = null;

    static {
        SpinnerStyle r0 = new SpinnerStyle("Translate", 0);
        Translate = r0;
        SpinnerStyle r1 = new SpinnerStyle("Scale", 1);
        Scale = r1;
        SpinnerStyle r3 = new SpinnerStyle("FixedBehind", 2);
        FixedBehind = r3;
        SpinnerStyle r5 = new SpinnerStyle("FixedFront", 3);
        FixedFront = r5;
        SpinnerStyle r7 = new SpinnerStyle("MatchLayout", 4);
        MatchLayout = r7;
        $VALUES = new SpinnerStyle[]{r0, r1, r3, r5, r7};
    }

    private SpinnerStyle(String r1, int r2) {
        super(r1, r2);
    }

    public static SpinnerStyle valueOf(String r1) {
        return (SpinnerStyle) Enum.valueOf(SpinnerStyle.class, r1);
    }

    public static SpinnerStyle[] values() {
        return (SpinnerStyle[]) $VALUES.clone();
    }
}
