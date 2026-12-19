package com.bytedance.sdk.openadsdk.core.ugen.vG;

import com.bytedance.adsdk.ugeno.core.mnm;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends Ju {
    private float Jd;
    private mnm icD;
    private JSONObject pvs;
    private float vG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ugen.vG.pvs$pvs, reason: collision with other inner class name */
    public static class C0245pvs extends Ju.pvs {
        private float Jd;
        private mnm icD;
        private JSONObject pvs;
        private float vG;

        public C0245pvs() {
        }

        static /* synthetic */ float Jd(C0245pvs r0) {
            return r0.Jd;
        }

        static /* synthetic */ mnm icD(C0245pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ JSONObject pvs(C0245pvs r0) {
            return r0.pvs;
        }

        static /* synthetic */ float vG(C0245pvs r0) {
            return r0.vG;
        }

        public C0245pvs icD(float r1) {
            this.Jd = r1;
            return this;
        }

        public pvs icD() {
            return new pvs(this);
        }

        @Override // com.bytedance.sdk.component.adexpress.icD.Ju.pvs
        public /* synthetic */ Ju pvs() {
            return icD();
        }

        public C0245pvs pvs(float r1) {
            this.vG = r1;
            return this;
        }

        public C0245pvs pvs(mnm r1) {
            this.icD = r1;
            return this;
        }

        public C0245pvs pvs(JSONObject r1) {
            this.pvs = r1;
            return this;
        }
    }

    public pvs(C0245pvs r2) {
        super(r2);
        this.pvs = C0245pvs.pvs(r2);
        this.icD = C0245pvs.icD(r2);
        this.vG = C0245pvs.vG(r2);
        this.Jd = C0245pvs.Jd(r2);
    }

    public float CvL() {
        return this.Jd;
    }

    public JSONObject Gp() {
        return this.pvs;
    }

    public mnm ae() {
        return this.icD;
    }

    public float dX() {
        return this.vG;
    }
}
