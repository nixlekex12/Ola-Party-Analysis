package com.bytedance.adsdk.lottie.vG.icD;

/* JADX INFO: loaded from: classes.dex */
public class Mxy implements vG {
    private final pvs icD;
    private final String pvs;
    private final boolean vG;

    public static final enum pvs extends Enum<pvs> {
        public static final pvs Jd = null;
        public static final pvs NB = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        private static final /* synthetic */ pvs[] sUS = null;
        public static final pvs vG = null;

        static {
            pvs r0 = new pvs("MERGE", 0);
            pvs = r0;
            pvs r1 = new pvs("ADD", 1);
            icD = r1;
            pvs r3 = new pvs("SUBTRACT", 2);
            vG = r3;
            pvs r5 = new pvs("INTERSECT", 3);
            Jd = r5;
            pvs r7 = new pvs("EXCLUDE_INTERSECTIONS", 4);
            NB = r7;
            sUS = new pvs[]{r0, r1, r3, r5, r7};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs pvs(int r1) {
            if (r1 == 1) goto L23;
            if (r1 == 2) goto L21;
            if (r1 == 3) goto L19;
            if (r1 == 4) goto L17;
            if (r1 == 5) goto L15;
            return pvs;
        L15:
            return NB;
        L17:
            return Jd;
        L19:
            return vG;
        L21:
            return icD;
        L23:
            return pvs;
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) sUS.clone();
        }
    }

    public Mxy(String r1, pvs r2, boolean r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    public pvs icD() {
        return this.icD;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        if (r1.pvs() == true) goto L7;
        return null;
    L7:
        return new com.bytedance.adsdk.lottie.pvs.pvs.kj(this);
    }

    public String pvs() {
        return this.pvs;
    }

    public String toString() {
        return "MergePaths{mode=" + this.icD + '}';
    }

    public boolean vG() {
        return this.vG;
    }
}
