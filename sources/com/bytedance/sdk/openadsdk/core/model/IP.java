package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class IP implements com.bytedance.sdk.component.adexpress.vG {
    public SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> IP;
    public final float Jd;
    public JSONObject Ju;
    public final int Mxy;
    public final long NB;
    public final int Wyp;
    public final boolean bNS;
    public final float icD;
    public int kj;
    public int mnm;
    public final float pvs;
    public final String qh;
    public final long sUS;
    public final int so;
    public JSONObject vA;
    public final float vG;
    public final int yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.IP$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class pvs {
        private JSONObject IP;
        private float Jd;
        private int Ju;
        private int Mxy;
        private float NB;
        private int Wyp;
        private int bNS;
        private long icD;
        private String kj;
        private JSONObject mnm;
        protected SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> pvs;
        private int qh;
        private float sUS;
        private int so;
        private boolean vA;
        private long vG;
        private float yiw;

        public pvs() {
            this.pvs = new SparseArray();
        }

        static /* synthetic */ JSONObject IP(pvs r0) {
            return r0.IP;
        }

        static /* synthetic */ float Jd(pvs r0) {
            return r0.Jd;
        }

        static /* synthetic */ int Ju(pvs r0) {
            return r0.Ju;
        }

        static /* synthetic */ int Mxy(pvs r0) {
            return r0.Wyp;
        }

        static /* synthetic */ long NB(pvs r2) {
            return r2.vG;
        }

        static /* synthetic */ int Wyp(pvs r0) {
            return r0.qh;
        }

        static /* synthetic */ int bNS(pvs r0) {
            return r0.bNS;
        }

        static /* synthetic */ float icD(pvs r0) {
            return r0.sUS;
        }

        static /* synthetic */ boolean kj(pvs r0) {
            return r0.vA;
        }

        static /* synthetic */ JSONObject mnm(pvs r0) {
            return r0.mnm;
        }

        static /* synthetic */ float pvs(pvs r0) {
            return r0.yiw;
        }

        static /* synthetic */ String qh(pvs r0) {
            return r0.kj;
        }

        static /* synthetic */ long sUS(pvs r2) {
            return r2.icD;
        }

        static /* synthetic */ int so(pvs r0) {
            return r0.Mxy;
        }

        static /* synthetic */ float vG(pvs r0) {
            return r0.NB;
        }

        static /* synthetic */ int yiw(pvs r0) {
            return r0.so;
        }

        public pvs Jd(float r1) {
            this.yiw = r1;
            return this;
        }

        public pvs Jd(int r1) {
            this.Mxy = r1;
            return this;
        }

        public pvs NB(int r1) {
            this.Wyp = r1;
            return this;
        }

        public pvs icD(float r1) {
            this.NB = r1;
            return this;
        }

        public pvs icD(int r1) {
            this.Ju = r1;
            return this;
        }

        public pvs icD(long r1) {
            this.vG = r1;
            return this;
        }

        public pvs icD(JSONObject r1) {
            this.mnm = r1;
            return this;
        }

        public pvs pvs(float r1) {
            this.Jd = r1;
            return this;
        }

        public pvs pvs(int r1) {
            this.bNS = r1;
            return this;
        }

        public pvs pvs(long r1) {
            this.icD = r1;
            return this;
        }

        public pvs pvs(SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r1) {
            this.pvs = r1;
            return this;
        }

        public pvs pvs(String r1) {
            this.kj = r1;
            return this;
        }

        public pvs pvs(JSONObject r1) {
            this.IP = r1;
            return this;
        }

        public pvs pvs(boolean r1) {
            this.vA = r1;
            return this;
        }

        public IP pvs() {
            return new IP(this, null);
        }

        public pvs sUS(int r1) {
            this.qh = r1;
            return this;
        }

        public pvs vG(float r1) {
            this.sUS = r1;
            return this;
        }

        public pvs vG(int r1) {
            this.so = r1;
            return this;
        }
    }

    private IP(@NonNull pvs r3) {
        this.pvs = pvs.pvs(r3);
        this.icD = pvs.icD(r3);
        this.vG = pvs.vG(r3);
        this.Jd = pvs.Jd(r3);
        this.NB = pvs.NB(r3);
        this.sUS = pvs.sUS(r3);
        this.yiw = pvs.yiw(r3);
        this.so = pvs.so(r3);
        this.Mxy = pvs.Mxy(r3);
        this.Wyp = pvs.Wyp(r3);
        this.qh = pvs.qh(r3);
        this.IP = r3.pvs;
        this.bNS = pvs.kj(r3);
        this.kj = pvs.Ju(r3);
        this.Ju = pvs.IP(r3);
        this.mnm = pvs.bNS(r3);
        this.vA = pvs.mnm(r3);
    }

    /* synthetic */ IP(pvs r1, AnonymousClass1 r2) {
        this(r1);
    }
}
