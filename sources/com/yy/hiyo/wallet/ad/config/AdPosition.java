package com.yy.hiyo.wallet.ad.config;

/* JADX INFO: loaded from: classes9.dex */
public final enum AdPosition extends Enum<AdPosition> {
    private static final /* synthetic */ AdPosition[] $VALUES = null;
    public static final AdPosition bottom = null;
    public static final AdPosition center = null;
    public static final AdPosition lef = null;
    public static final AdPosition line = null;
    public static final AdPosition none = null;
    public static final AdPosition right = null;
    public static final AdPosition top = null;
    private int value;

    static {
        AdPosition r0 = new AdPosition("none", 0, 0);
        none = r0;
        AdPosition r1 = new AdPosition("bottom", 1, 1);
        bottom = r1;
        AdPosition r3 = new AdPosition("center", 2, 2);
        center = r3;
        AdPosition r5 = new AdPosition("top", 3, 3);
        top = r5;
        AdPosition r7 = new AdPosition("lef", 4, 4);
        lef = r7;
        AdPosition r9 = new AdPosition("right", 5, 5);
        right = r9;
        AdPosition r11 = new AdPosition("line", 6, 6);
        line = r11;
        $VALUES = new AdPosition[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private AdPosition(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdPosition position(int r0) {
        switch(r0) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return none;
    L6:
        return line;
    L8:
        return right;
    L10:
        return lef;
    L12:
        return top;
    L14:
        return center;
    L16:
        return bottom;
    }

    public static AdPosition valueOf(String r1) {
        return (AdPosition) Enum.valueOf(AdPosition.class, r1);
    }

    public static AdPosition[] values() {
        return (AdPosition[]) $VALUES.clone();
    }

    public int value() {
        return this.value;
    }
}
