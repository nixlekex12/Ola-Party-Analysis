package com.bytedance.adsdk.lottie.vG.icD;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class Wyp implements vG {
    private final com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> Jd;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD Mxy;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD NB;
    private final boolean Wyp;
    private final pvs icD;
    private final String pvs;
    private final boolean qh;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD sUS;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD so;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD vG;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD yiw;

    public static final enum pvs extends Enum<pvs> {
        private static final /* synthetic */ pvs[] Jd = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        private final int vG;

        static {
            pvs r0 = new pvs("STAR", 0, 1);
            pvs = r0;
            pvs r1 = new pvs("POLYGON", 1, 2);
            icD = r1;
            Jd = new pvs[]{r0, r1};
        }

        private pvs(String r1, int r2, int r3) {
            super(r1, r2);
            this.vG = r3;
        }

        public static pvs pvs(int r5) {
            pvs[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            pvs r3 = r0[r2];
            if (r3.vG == r5) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L8:
            return null;
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) Jd.clone();
        }
    }

    public Wyp(String r1, pvs r2, com.bytedance.adsdk.lottie.vG.pvs.icD r3, com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r4, com.bytedance.adsdk.lottie.vG.pvs.icD r5, com.bytedance.adsdk.lottie.vG.pvs.icD r6, com.bytedance.adsdk.lottie.vG.pvs.icD r7, com.bytedance.adsdk.lottie.vG.pvs.icD r8, com.bytedance.adsdk.lottie.vG.pvs.icD r9, boolean r10, boolean r11) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
        this.sUS = r6;
        this.yiw = r7;
        this.so = r8;
        this.Mxy = r9;
        this.Wyp = r10;
        this.qh = r11;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> Jd() {
        return this.Jd;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD Mxy() {
        return this.Mxy;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD NB() {
        return this.NB;
    }

    public boolean Wyp() {
        return this.Wyp;
    }

    public pvs icD() {
        return this.icD;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        return new com.bytedance.adsdk.lottie.pvs.pvs.IP(r1, r3, this);
    }

    public String pvs() {
        return this.pvs;
    }

    public boolean qh() {
        return this.qh;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD sUS() {
        return this.sUS;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD so() {
        return this.so;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD vG() {
        return this.vG;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD yiw() {
        return this.yiw;
    }
}
