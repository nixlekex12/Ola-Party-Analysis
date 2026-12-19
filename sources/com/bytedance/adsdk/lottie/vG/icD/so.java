package com.bytedance.adsdk.lottie.vG.icD;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private final boolean Jd;
    private final com.bytedance.adsdk.lottie.vG.pvs.so icD;
    private final pvs pvs;
    private final com.bytedance.adsdk.lottie.vG.pvs.Jd vG;

    public static final enum pvs extends Enum<pvs> {
        public static final pvs Jd = null;
        private static final /* synthetic */ pvs[] NB = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        public static final pvs vG = null;

        static {
            pvs r0 = new pvs("MASK_MODE_ADD", 0);
            pvs = r0;
            pvs r1 = new pvs("MASK_MODE_SUBTRACT", 1);
            icD = r1;
            pvs r3 = new pvs("MASK_MODE_INTERSECT", 2);
            vG = r3;
            pvs r5 = new pvs("MASK_MODE_NONE", 3);
            Jd = r5;
            NB = new pvs[]{r0, r1, r3, r5};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) NB.clone();
        }
    }

    public so(pvs r1, com.bytedance.adsdk.lottie.vG.pvs.so r2, com.bytedance.adsdk.lottie.vG.pvs.Jd r3, boolean r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public boolean Jd() {
        return this.Jd;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.so icD() {
        return this.icD;
    }

    public pvs pvs() {
        return this.pvs;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.Jd vG() {
        return this.vG;
    }
}
