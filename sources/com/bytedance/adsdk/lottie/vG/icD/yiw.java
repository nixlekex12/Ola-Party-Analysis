package com.bytedance.adsdk.lottie.vG.icD;

/* JADX INFO: loaded from: classes.dex */
public final enum yiw extends Enum<yiw> {
    public static final yiw icD = null;
    public static final yiw pvs = null;
    private static final /* synthetic */ yiw[] vG = null;

    static {
        yiw r0 = new yiw("LINEAR", 0);
        pvs = r0;
        yiw r1 = new yiw("RADIAL", 1);
        icD = r1;
        vG = new yiw[]{r0, r1};
    }

    private yiw(String r1, int r2) {
        super(r1, r2);
    }

    public static yiw valueOf(String r1) {
        return (yiw) Enum.valueOf(yiw.class, r1);
    }

    public static yiw[] values() {
        return (yiw[]) vG.clone();
    }
}
