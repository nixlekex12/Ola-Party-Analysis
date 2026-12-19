package com.bytedance.adsdk.lottie.vG.icD;

import android.graphics.Paint;
import com.bytedance.adsdk.lottie.pvs.pvs.uc;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class cR implements vG {
    private final com.bytedance.adsdk.lottie.vG.pvs.pvs Jd;
    private final float Mxy;
    private final com.bytedance.adsdk.lottie.vG.pvs.Jd NB;
    private final boolean Wyp;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD icD;
    private final String pvs;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD sUS;
    private final icD so;
    private final List<com.bytedance.adsdk.lottie.vG.pvs.icD> vG;
    private final pvs yiw;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.vG.icD.cR$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] icD = null;
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[icD.values().length];
            icD = r0;
            r0[icD.vG.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L21:
            icD[icD.pvs.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L23:
            icD[icD.icD.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L8:
            int[] r3 = new int[pvs.values().length];
            pvs = r3;
            r3[pvs.pvs.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L29:
            pvs[pvs.icD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L19:
            pvs[pvs.vG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
            return;
        }
    }

    public static final enum icD extends Enum<icD> {
        private static final /* synthetic */ icD[] Jd = null;
        public static final icD icD = null;
        public static final icD pvs = null;
        public static final icD vG = null;

        static {
            icD r0 = new icD("MITER", 0);
            pvs = r0;
            icD r1 = new icD("ROUND", 1);
            icD = r1;
            icD r3 = new icD("BEVEL", 2);
            vG = r3;
            Jd = new icD[]{r0, r1, r3};
        }

        private icD(String r1, int r2) {
            super(r1, r2);
        }

        public static icD valueOf(String r1) {
            return (icD) Enum.valueOf(icD.class, r1);
        }

        public static icD[] values() {
            return (icD[]) Jd.clone();
        }

        public Paint.Join pvs() {
            int r0 = AnonymousClass1.icD[ordinal()];
            if (r0 == 1) goto L15;
            if (r0 == 2) goto L13;
            if (r0 == 3) goto L11;
            return null;
        L11:
            return Paint.Join.ROUND;
        L13:
            return Paint.Join.MITER;
        L15:
            return Paint.Join.BEVEL;
        }
    }

    public static final enum pvs extends Enum<pvs> {
        private static final /* synthetic */ pvs[] Jd = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        public static final pvs vG = null;

        static {
            pvs r0 = new pvs("BUTT", 0);
            pvs = r0;
            pvs r1 = new pvs("ROUND", 1);
            icD = r1;
            pvs r3 = new pvs(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
            vG = r3;
            Jd = new pvs[]{r0, r1, r3};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) Jd.clone();
        }

        public Paint.Cap pvs() {
            int r0 = AnonymousClass1.pvs[ordinal()];
            if (r0 == 1) goto L11;
            if (r0 == 2) goto L9;
            return Paint.Cap.SQUARE;
        L9:
            return Paint.Cap.ROUND;
        L11:
            return Paint.Cap.BUTT;
        }
    }

    public cR(String r1, com.bytedance.adsdk.lottie.vG.pvs.icD r2, List<com.bytedance.adsdk.lottie.vG.pvs.icD> r3, com.bytedance.adsdk.lottie.vG.pvs.pvs r4, com.bytedance.adsdk.lottie.vG.pvs.Jd r5, com.bytedance.adsdk.lottie.vG.pvs.icD r6, pvs r7, icD r8, float r9, boolean r10) {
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
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD Jd() {
        return this.sUS;
    }

    public float Mxy() {
        return this.Mxy;
    }

    public List<com.bytedance.adsdk.lottie.vG.pvs.icD> NB() {
        return this.vG;
    }

    public boolean Wyp() {
        return this.Wyp;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.pvs icD() {
        return this.Jd;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        return new uc(r1, r3, this);
    }

    public String pvs() {
        return this.pvs;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD sUS() {
        return this.icD;
    }

    public icD so() {
        return this.so;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.Jd vG() {
        return this.NB;
    }

    public pvs yiw() {
        return this.yiw;
    }
}
