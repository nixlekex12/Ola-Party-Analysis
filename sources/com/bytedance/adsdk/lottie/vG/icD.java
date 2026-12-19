package com.bytedance.adsdk.lottie.vG;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class icD {
    public pvs Jd;
    public PointF Ju;

    @ColorInt
    public int Mxy;
    public int NB;
    public float Wyp;
    public String icD;
    public PointF kj;
    public String pvs;
    public boolean qh;
    public float sUS;

    @ColorInt
    public int so;
    public float vG;
    public float yiw;

    public static final enum pvs extends Enum<pvs> {
        private static final /* synthetic */ pvs[] Jd = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        public static final pvs vG = null;

        static {
            pvs r0 = new pvs("LEFT_ALIGN", 0);
            pvs = r0;
            pvs r1 = new pvs("RIGHT_ALIGN", 1);
            icD = r1;
            pvs r3 = new pvs("CENTER", 2);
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
    }

    public icD() {
    }

    public icD(String r1, String r2, float r3, pvs r4, int r5, float r6, float r7, @ColorInt int r8, @ColorInt int r9, float r10, boolean r11, PointF r12, PointF r13) {
        pvs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public int hashCode() {
        int r0 = (((((int) ((((this.pvs.hashCode() * 31) + this.icD.hashCode()) * 31) + this.vG)) * 31) + this.Jd.ordinal()) * 31) + this.NB;
        long r1 = Float.floatToRawIntBits(this.sUS);
        return (((r0 * 31) + ((int) (r1 ^ (r1 >>> 32)))) * 31) + this.so;
    }

    public void pvs(String r1, String r2, float r3, pvs r4, int r5, float r6, float r7, @ColorInt int r8, @ColorInt int r9, float r10, boolean r11, PointF r12, PointF r13) {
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
        this.kj = r12;
        this.Ju = r13;
    }
}
