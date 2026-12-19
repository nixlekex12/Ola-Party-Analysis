package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public final enum y0 extends Enum<y0> {
    public static final y0 a = null;
    public static final y0 b = null;
    public static final y0 c = null;
    public static final y0 d = null;
    public static final /* synthetic */ y0[] e = null;

    static {
        y0 r0 = new y0("IMEI", 0);
        a = r0;
        y0 r1 = new y0("UDID", 1);
        b = r1;
        y0 r3 = new y0("SN", 2);
        c = r3;
        y0 r5 = new y0("EMPTY", 3);
        d = r5;
        e = new y0[]{r0, r1, r3, r5};
    }

    public y0(String r1, int r2) {
        super(r1, r2);
    }

    public static y0 valueOf(String r1) {
        return (y0) Enum.valueOf(y0.class, r1);
    }

    public static y0[] values() {
        return (y0[]) e.clone();
    }
}
