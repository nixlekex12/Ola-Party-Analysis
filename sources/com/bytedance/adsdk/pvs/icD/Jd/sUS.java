package com.bytedance.adsdk.pvs.icD.Jd;

/* JADX INFO: loaded from: classes.dex */
public final enum sUS extends Enum<sUS> implements NB {
    public static final sUS Jd = null;
    public static final sUS Mxy = null;
    public static final sUS NB = null;
    public static final sUS Wyp = null;
    public static final sUS icD = null;
    private static final /* synthetic */ sUS[] kj = null;
    public static final sUS pvs = null;
    public static final sUS qh = null;
    public static final sUS sUS = null;
    public static final sUS so = null;
    public static final sUS vG = null;
    public static final sUS yiw = null;

    static {
        sUS r0 = new sUS("OPERATOR_RESULT", 0);
        pvs = r0;
        sUS r1 = new sUS("BRACKET", 1);
        icD = r1;
        sUS r3 = new sUS("VARIABLE", 2);
        vG = r3;
        sUS r5 = new sUS("PROPERTY", 3);
        Jd = r5;
        sUS r7 = new sUS("METHOD", 4);
        NB = r7;
        sUS r9 = new sUS("STRING", 5);
        sUS = r9;
        sUS r11 = new sUS("NUMBER", 6);
        yiw = r11;
        sUS r13 = new sUS("TYPE", 7);
        so = r13;
        sUS r15 = new sUS("TYPE_ENUM", 8);
        Mxy = r15;
        sUS r14 = new sUS("ENUM", 9);
        Wyp = r14;
        sUS r12 = new sUS("CONSTANT", 10);
        qh = r12;
        kj = new sUS[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
    }

    private sUS(String r1, int r2) {
        super(r1, r2);
    }

    public static sUS valueOf(String r1) {
        return (sUS) Enum.valueOf(sUS.class, r1);
    }

    public static sUS[] values() {
        return (sUS[]) kj.clone();
    }
}
