package com.bytedance.sdk.openadsdk.kj;

/* JADX INFO: loaded from: classes2.dex */
public final enum Jd extends Enum<Jd> {
    public static final Jd Jd = null;
    private static final /* synthetic */ Jd[] Mxy = null;
    public static final Jd NB = null;
    public static final Jd icD = null;
    public static final Jd pvs = null;
    public static final Jd sUS = null;
    public static final Jd vG = null;
    public static final Jd yiw = null;
    private String so;

    static {
        Jd r0 = new Jd("TYPE_2G", 0, "2g");
        pvs = r0;
        Jd r1 = new Jd("TYPE_3G", 1, "3g");
        icD = r1;
        Jd r3 = new Jd("TYPE_4G", 2, "4g");
        vG = r3;
        Jd r5 = new Jd("TYPE_5G", 3, "5g");
        Jd = r5;
        Jd r7 = new Jd("TYPE_WIFI", 4, "wifi");
        NB = r7;
        Jd r9 = new Jd("TYPE_MOBILE", 5, "mobile");
        sUS = r9;
        Jd r11 = new Jd("TYPE_UNKNOWN", 6, "unknown");
        yiw = r11;
        Mxy = new Jd[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private Jd(String r1, int r2, String r3) {
        super(r1, r2);
        this.so = r3;
    }

    public static Jd valueOf(String r1) {
        return (Jd) Enum.valueOf(Jd.class, r1);
    }

    public static Jd[] values() {
        return (Jd[]) Mxy.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.so;
    }
}
