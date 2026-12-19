package com.bytedance.sdk.openadsdk.core.yiw.vG;

/* JADX INFO: loaded from: classes2.dex */
public final enum icD extends Enum<icD> {
    public static final icD Jd = null;
    private static final /* synthetic */ icD[] NB = null;
    public static final icD icD = null;
    public static final icD pvs = null;
    public static final icD vG = null;

    static {
        icD r0 = new icD("ERRORCODE", 0);
        pvs = r0;
        icD r1 = new icD("CONTENTPLAYHEAD", 1);
        icD = r1;
        icD r3 = new icD("CACHEBUSTING", 2);
        vG = r3;
        icD r5 = new icD("ASSETURI", 3);
        Jd = r5;
        NB = new icD[]{r0, r1, r3, r5};
    }

    private icD(String r1, int r2) {
        super(r1, r2);
    }

    public static icD valueOf(String r1) {
        return (icD) Enum.valueOf(icD.class, r1);
    }

    public static icD[] values() {
        return (icD[]) NB.clone();
    }
}
