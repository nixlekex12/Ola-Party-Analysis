package com.bytedance.adsdk.lottie.vG.icD;

import com.bytedance.adsdk.lottie.pvs.pvs.rCZ;

/* JADX INFO: loaded from: classes.dex */
public class zM implements vG {
    private final com.bytedance.adsdk.lottie.vG.pvs.icD Jd;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD NB;
    private final pvs icD;
    private final String pvs;
    private final boolean sUS;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD vG;

    public static final enum pvs extends Enum<pvs> {
        public static final pvs icD = null;
        public static final pvs pvs = null;
        private static final /* synthetic */ pvs[] vG = null;

        static {
            pvs r0 = new pvs("SIMULTANEOUSLY", 0);
            pvs = r0;
            pvs r1 = new pvs("INDIVIDUALLY", 1);
            icD = r1;
            vG = new pvs[]{r0, r1};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs pvs(int r2) {
            if (r2 == 1) goto L11;
            if (r2 != 2) goto L9;
            return icD;
        L9:
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(r2)));
        L11:
            return pvs;
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) vG.clone();
        }
    }

    public zM(String r1, pvs r2, com.bytedance.adsdk.lottie.vG.pvs.icD r3, com.bytedance.adsdk.lottie.vG.pvs.icD r4, com.bytedance.adsdk.lottie.vG.pvs.icD r5, boolean r6) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
        this.sUS = r6;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD Jd() {
        return this.vG;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD NB() {
        return this.NB;
    }

    public pvs icD() {
        return this.icD;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        return new rCZ(r3, this);
    }

    public String pvs() {
        return this.pvs;
    }

    public boolean sUS() {
        return this.sUS;
    }

    public String toString() {
        return "Trim Path: {start: " + this.vG + ", end: " + this.Jd + ", offset: " + this.NB + "}";
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD vG() {
        return this.Jd;
    }
}
