package com.bytedance.sdk.component.icD.pvs;

/* JADX INFO: loaded from: classes.dex */
public final enum kj extends Enum<kj> {
    public static final kj Jd = null;
    public static final kj icD = null;
    public static final kj pvs = null;
    private static final /* synthetic */ kj[] sUS = null;
    public static final kj vG = null;
    private final String NB;

    static {
        kj r0 = new kj("HTTP_1_0", 0, "http/1.0");
        pvs = r0;
        kj r1 = new kj("HTTP_1_1", 1, "http/1.1");
        icD = r1;
        kj r3 = new kj("SPDY_3", 2, "spdy/3.1");
        vG = r3;
        kj r5 = new kj("HTTP_2", 3, "h2");
        Jd = r5;
        sUS = new kj[]{r0, r1, r3, r5};
    }

    private kj(String r1, int r2, String r3) {
        super(r1, r2);
        this.NB = r3;
    }

    public static kj valueOf(String r1) {
        return (kj) Enum.valueOf(kj.class, r1);
    }

    public static kj[] values() {
        return (kj[]) sUS.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.NB;
    }
}
