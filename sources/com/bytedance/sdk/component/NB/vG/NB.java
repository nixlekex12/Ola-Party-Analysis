package com.bytedance.sdk.component.NB.vG;

import android.content.Context;
import com.bytedance.sdk.component.NB.Ju;
import com.bytedance.sdk.component.NB.cR;
import com.bytedance.sdk.component.NB.kj;
import com.bytedance.sdk.component.NB.rCZ;
import com.bytedance.sdk.component.NB.vA;
import com.bytedance.sdk.component.NB.zM;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class NB implements Ju {
    private cR Jd;
    private rCZ Mxy;
    private zM NB;
    private ExecutorService icD;
    private kj pvs;
    private com.bytedance.sdk.component.NB.vG sUS;
    private com.bytedance.sdk.component.NB.icD so;
    private com.bytedance.sdk.component.NB.Jd vG;
    private vA yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.NB.vG.NB$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class pvs {
        private cR Jd;
        private rCZ Mxy;
        private zM NB;
        private ExecutorService icD;
        private kj pvs;
        private com.bytedance.sdk.component.NB.vG sUS;
        private com.bytedance.sdk.component.NB.icD so;
        private com.bytedance.sdk.component.NB.Jd vG;
        private vA yiw;

        public pvs() {
        }

        static /* synthetic */ cR Jd(pvs r0) {
            return r0.Jd;
        }

        static /* synthetic */ rCZ Mxy(pvs r0) {
            return r0.Mxy;
        }

        static /* synthetic */ zM NB(pvs r0) {
            return r0.NB;
        }

        static /* synthetic */ ExecutorService icD(pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ kj pvs(pvs r0) {
            return r0.pvs;
        }

        static /* synthetic */ com.bytedance.sdk.component.NB.vG sUS(pvs r0) {
            return r0.sUS;
        }

        static /* synthetic */ vA so(pvs r0) {
            return r0.yiw;
        }

        static /* synthetic */ com.bytedance.sdk.component.NB.Jd vG(pvs r0) {
            return r0.vG;
        }

        static /* synthetic */ com.bytedance.sdk.component.NB.icD yiw(pvs r0) {
            return r0.so;
        }

        public pvs pvs(com.bytedance.sdk.component.NB.Jd r1) {
            this.vG = r1;
            return this;
        }

        public pvs pvs(com.bytedance.sdk.component.NB.icD r1) {
            this.so = r1;
            return this;
        }

        public pvs pvs(rCZ r1) {
            this.Mxy = r1;
            return this;
        }

        public NB pvs() {
            return new NB(this, null);
        }
    }

    private NB(pvs r2) {
        this.pvs = pvs.pvs(r2);
        this.icD = pvs.icD(r2);
        this.vG = pvs.vG(r2);
        this.Jd = pvs.Jd(r2);
        this.NB = pvs.NB(r2);
        this.sUS = pvs.sUS(r2);
        this.so = pvs.yiw(r2);
        this.yiw = pvs.so(r2);
        this.Mxy = pvs.Mxy(r2);
    }

    /* synthetic */ NB(pvs r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static NB pvs(Context r0) {
        return new pvs().pvs();
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public com.bytedance.sdk.component.NB.Jd Jd() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public com.bytedance.sdk.component.NB.icD Mxy() {
        return this.so;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public cR NB() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public ExecutorService icD() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public kj pvs() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public zM sUS() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public vA so() {
        return this.yiw;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public rCZ vG() {
        return this.Mxy;
    }

    @Override // com.bytedance.sdk.component.NB.Ju
    public com.bytedance.sdk.component.NB.vG yiw() {
        return this.sUS;
    }
}
