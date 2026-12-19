package com.bytedance.sdk.component.pvs;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class mnm {
    public final String Jd;
    public final String NB;
    public final String icD;
    public final int pvs;
    public final String sUS;
    public final String so;
    public final String vG;
    public final String yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.pvs.mnm$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class pvs {
        private String Jd;
        private String NB;
        private String icD;
        private String pvs;
        private String sUS;
        private String vG;
        private String yiw;

        private pvs() {
        }

        /* synthetic */ pvs(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ String Jd(pvs r0) {
            return r0.Jd;
        }

        static /* synthetic */ String NB(pvs r0) {
            return r0.NB;
        }

        static /* synthetic */ String icD(pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ String pvs(pvs r0) {
            return r0.pvs;
        }

        static /* synthetic */ String sUS(pvs r0) {
            return r0.sUS;
        }

        static /* synthetic */ String vG(pvs r0) {
            return r0.vG;
        }

        static /* synthetic */ String yiw(pvs r0) {
            return r0.yiw;
        }

        public pvs Jd(String r1) {
            this.Jd = r1;
            return this;
        }

        public pvs NB(String r1) {
            this.NB = r1;
            return this;
        }

        public pvs icD(String r1) {
            this.icD = r1;
            return this;
        }

        public pvs pvs(String r1) {
            this.pvs = r1;
            return this;
        }

        public mnm pvs() {
            return new mnm(this, null);
        }

        public pvs sUS(String r1) {
            this.sUS = r1;
            return this;
        }

        public pvs vG(String r1) {
            this.vG = r1;
            return this;
        }

        public pvs yiw(String r1) {
            this.yiw = r1;
            return this;
        }
    }

    private mnm(pvs r2) {
        this.icD = pvs.pvs(r2);
        this.vG = pvs.icD(r2);
        this.Jd = pvs.vG(r2);
        this.NB = pvs.Jd(r2);
        this.sUS = pvs.NB(r2);
        this.yiw = pvs.sUS(r2);
        this.pvs = 1;
        this.so = pvs.yiw(r2);
    }

    /* synthetic */ mnm(pvs r1, AnonymousClass1 r2) {
        this(r1);
    }

    private mnm(String r1, int r2) {
        this.sUS = r1;
        this.pvs = r2;
    }

    public static pvs pvs() {
        return new pvs(null);
    }

    public static mnm pvs(String r1, int r2) {
        return new mnm(r1, r2);
    }

    public static boolean pvs(mnm r2) {
        if (r2 != null) goto L5;
    L13:
        return true;
    L5:
        if (r2.pvs != 1) goto L13;
        if (TextUtils.isEmpty(r2.Jd) == true) goto L13;
        if (TextUtils.isEmpty(r2.NB) == true) goto L13;
        return false;
    }

    public String toString() {
        return "methodName: " + this.Jd + ", params: " + this.NB + ", callbackId: " + this.sUS + ", type: " + this.vG + ", version: " + this.icD + ", ";
    }
}
