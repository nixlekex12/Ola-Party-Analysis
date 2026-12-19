package com.bytedance.sdk.component.sUS.pvs;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Jd;
    private long Ju;
    private NB Mxy;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs NB;
    private boolean Wyp;
    private com.bytedance.sdk.component.sUS.pvs.icD.vG icD;
    private int kj;
    private com.bytedance.sdk.component.sUS.pvs.pvs.NB pvs;
    private int qh;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs sUS;
    private boolean so;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs vG;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.sUS.pvs.pvs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.sUS.pvs.pvs$pvs, reason: collision with other inner class name */
    public static class C0216pvs {
        private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Jd;
        private boolean Mxy;
        private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs NB;
        private int Wyp;
        private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs icD;
        private long kj;
        private com.bytedance.sdk.component.sUS.pvs.icD.vG pvs;
        private int qh;
        private boolean sUS;
        private com.bytedance.sdk.component.sUS.pvs.pvs.NB so;
        private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs vG;
        private NB yiw;

        public C0216pvs() {
            this.Wyp = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
            this.qh = 10;
        }

        public C0216pvs icD(int r1) {
            this.qh = r1;
            return this;
        }

        public C0216pvs icD(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
            this.vG = r1;
            return this;
        }

        public C0216pvs pvs(int r1) {
            this.Wyp = r1;
            return this;
        }

        public C0216pvs pvs(long r1) {
            this.kj = r1;
            return this;
        }

        public C0216pvs pvs(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
            this.icD = r1;
            return this;
        }

        public C0216pvs pvs(NB r1) {
            this.yiw = r1;
            return this;
        }

        public C0216pvs pvs(com.bytedance.sdk.component.sUS.pvs.icD.vG r1) {
            this.pvs = r1;
            return this;
        }

        public C0216pvs pvs(com.bytedance.sdk.component.sUS.pvs.pvs.NB r1) {
            this.so = r1;
            return this;
        }

        public C0216pvs pvs(boolean r1) {
            this.sUS = r1;
            return this;
        }

        public pvs pvs() {
            pvs r0 = new pvs(null);
            pvs.pvs(r0, this.pvs);
            pvs.pvs(r0, this.icD);
            pvs.icD(r0, this.vG);
            pvs.vG(r0, this.Jd);
            pvs.Jd(r0, this.NB);
            pvs.pvs(r0, this.sUS);
            pvs.pvs(r0, this.yiw);
            pvs.pvs(r0, this.so);
            pvs.icD(r0, this.Mxy);
            pvs.pvs(r0, this.qh);
            pvs.icD(r0, this.Wyp);
            pvs.pvs(r0, this.kj);
            return r0;
        }

        public C0216pvs vG(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
            this.Jd = r1;
            return this;
        }
    }

    private pvs() {
        this.qh = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.kj = 10;
    }

    /* synthetic */ pvs(AnonymousClass1 r1) {
        this();
    }

    static /* synthetic */ com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Jd(pvs r0, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        r0.sUS = r1;
        return r1;
    }

    static /* synthetic */ int icD(pvs r0, int r1) {
        r0.qh = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs icD(pvs r0, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        r0.Jd = r1;
        return r1;
    }

    static /* synthetic */ boolean icD(pvs r0, boolean r1) {
        r0.Wyp = r1;
        return r1;
    }

    static /* synthetic */ int pvs(pvs r0, int r1) {
        r0.kj = r1;
        return r1;
    }

    static /* synthetic */ long pvs(pvs r0, long r1) {
        r0.Ju = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs pvs(pvs r0, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        r0.vG = r1;
        return r1;
    }

    static /* synthetic */ NB pvs(pvs r0, NB r1) {
        r0.Mxy = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.sdk.component.sUS.pvs.icD.vG pvs(pvs r0, com.bytedance.sdk.component.sUS.pvs.icD.vG r1) {
        r0.icD = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.sdk.component.sUS.pvs.pvs.NB pvs(pvs r0, com.bytedance.sdk.component.sUS.pvs.pvs.NB r1) {
        r0.pvs = r1;
        return r1;
    }

    static /* synthetic */ boolean pvs(pvs r0, boolean r1) {
        r0.so = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs vG(pvs r0, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        r0.NB = r1;
        return r1;
    }

    public NB Jd() {
        return this.Mxy;
    }

    public int Ju() {
        return this.kj;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Mxy() {
        return this.NB;
    }

    public long NB() {
        return this.Ju;
    }

    public com.bytedance.sdk.component.sUS.pvs.icD.vG Wyp() {
        return this.icD;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs icD() {
        return this.sUS;
    }

    public int kj() {
        return this.qh;
    }

    public com.bytedance.sdk.component.sUS.pvs.pvs.NB pvs() {
        return this.pvs;
    }

    public boolean qh() {
        return this.so;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs sUS() {
        return this.yiw;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs so() {
        return this.Jd;
    }

    public boolean vG() {
        return this.Wyp;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs yiw() {
        return this.vG;
    }
}
