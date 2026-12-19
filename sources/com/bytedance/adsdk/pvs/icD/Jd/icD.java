package com.bytedance.adsdk.pvs.icD.Jd;

/* JADX INFO: loaded from: classes.dex */
public final enum icD extends Enum<icD> implements NB {
    private static final /* synthetic */ icD[] icD = null;
    public static final icD pvs = null;

    static {
        icD r0 = new icD("METHOD", 0);
        pvs = r0;
        icD = new icD[]{r0};
    }

    private icD(String r1, int r2) {
        super(r1, r2);
    }

    public static icD valueOf(String r1) {
        return (icD) Enum.valueOf(icD.class, r1);
    }

    public static icD[] values() {
        return (icD[]) icD.clone();
    }
}
