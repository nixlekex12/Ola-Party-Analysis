package com.bytedance.adsdk.lottie;

/* JADX INFO: loaded from: classes.dex */
public final enum cR extends Enum<cR> {
    private static final /* synthetic */ cR[] Jd = null;
    public static final cR icD = null;
    public static final cR pvs = null;
    public static final cR vG = null;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.cR$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[cR.values().length];
            pvs = r0;
            r0[cR.icD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            pvs[cR.vG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            pvs[cR.pvs.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        cR r0 = new cR("AUTOMATIC", 0);
        pvs = r0;
        cR r1 = new cR("HARDWARE", 1);
        icD = r1;
        cR r3 = new cR("SOFTWARE", 2);
        vG = r3;
        Jd = new cR[]{r0, r1, r3};
    }

    private cR(String r1, int r2) {
        super(r1, r2);
    }

    public static cR valueOf(String r1) {
        return (cR) Enum.valueOf(cR.class, r1);
    }

    public static cR[] values() {
        return (cR[]) Jd.clone();
    }

    public boolean pvs(int r5, boolean r6, int r7) {
        int r0 = AnonymousClass1.pvs[ordinal()];
        if (r0 != 1) goto L5;
        return false;
    L5:
        if (r0 == 2) goto L17;
        if (r6 == false) goto L11;
        if (r5 >= 28) goto L11;
        return true;
    L11:
        if (r7 <= 4) goto L14;
        return true;
    L14:
        if (r5 > 25) goto L16;
        return true;
    L16:
        return false;
    L17:
        return true;
    }
}
