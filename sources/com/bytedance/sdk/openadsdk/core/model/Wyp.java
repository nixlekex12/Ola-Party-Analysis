package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp {
    private final int IP;
    private final int[] Jd;
    private final int Ju;
    private final long Mxy;
    private final float NB;
    private final long Wyp;
    private final SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> bNS;
    private final String cR;
    private final int[] icD;
    private final int kj;
    private final int mnm;
    private final int[] pvs;
    private final int qh;
    private final float sUS;
    private final float so;
    private final JSONObject vA;
    private final int[] vG;
    private final float yiw;
    private final JSONObject zM;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.Wyp$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class pvs {
        private int IP;
        private long Jd;
        private int[] Ju;
        private float Mxy;
        private long NB;
        private JSONObject OT;
        private int[] Wyp;
        private int bNS;
        private int cR;
        int icD;
        private int[] kj;
        private int mnm;
        float pvs;
        private int[] qh;
        private JSONObject rCZ;
        private float sUS;
        private float so;
        private int uc;
        private SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> vA;
        float vG;
        private float yiw;
        private String zM;

        public pvs() {
        }

        static /* synthetic */ int IP(pvs r0) {
            return r0.cR;
        }

        static /* synthetic */ int[] Jd(pvs r0) {
            return r0.Wyp;
        }

        static /* synthetic */ int Ju(pvs r0) {
            return r0.mnm;
        }

        static /* synthetic */ long Mxy(pvs r2) {
            return r2.NB;
        }

        static /* synthetic */ float NB(pvs r0) {
            return r0.Mxy;
        }

        static /* synthetic */ long Wyp(pvs r2) {
            return r2.Jd;
        }

        static /* synthetic */ SparseArray bNS(pvs r0) {
            return r0.vA;
        }

        static /* synthetic */ JSONObject cR(pvs r0) {
            return r0.rCZ;
        }

        static /* synthetic */ int[] icD(pvs r0) {
            return r0.kj;
        }

        static /* synthetic */ int kj(pvs r0) {
            return r0.bNS;
        }

        static /* synthetic */ String mnm(pvs r0) {
            return r0.zM;
        }

        static /* synthetic */ int[] pvs(pvs r0) {
            return r0.qh;
        }

        static /* synthetic */ int qh(pvs r0) {
            return r0.IP;
        }

        static /* synthetic */ float sUS(pvs r0) {
            return r0.so;
        }

        static /* synthetic */ float so(pvs r0) {
            return r0.sUS;
        }

        static /* synthetic */ int vA(pvs r0) {
            return r0.uc;
        }

        static /* synthetic */ int[] vG(pvs r0) {
            return r0.Ju;
        }

        static /* synthetic */ float yiw(pvs r0) {
            return r0.yiw;
        }

        static /* synthetic */ JSONObject zM(pvs r0) {
            return r0.OT;
        }

        public pvs Jd(float r1) {
            this.yiw = r1;
            return this;
        }

        public pvs Jd(int r1) {
            this.IP = r1;
            return this;
        }

        public pvs Jd(int[] r1) {
            this.Ju = r1;
            return this;
        }

        public pvs NB(float r1) {
            this.so = r1;
            return this;
        }

        public pvs NB(int r1) {
            this.bNS = r1;
            return this;
        }

        public pvs icD(float r1) {
            this.vG = r1;
            return this;
        }

        public pvs icD(int r1) {
            this.cR = r1;
            return this;
        }

        public pvs icD(long r1) {
            this.NB = r1;
            return this;
        }

        public pvs icD(JSONObject r1) {
            this.OT = r1;
            return this;
        }

        public pvs icD(int[] r1) {
            this.qh = r1;
            return this;
        }

        public pvs pvs(float r1) {
            this.pvs = r1;
            return this;
        }

        public pvs pvs(int r1) {
            this.uc = r1;
            return this;
        }

        public pvs pvs(long r1) {
            this.Jd = r1;
            return this;
        }

        public pvs pvs(SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r1) {
            this.vA = r1;
            return this;
        }

        public pvs pvs(String r1) {
            this.zM = r1;
            return this;
        }

        public pvs pvs(JSONObject r1) {
            this.rCZ = r1;
            return this;
        }

        public pvs pvs(int[] r1) {
            this.Wyp = r1;
            return this;
        }

        public Wyp pvs() {
            return new Wyp(this, null);
        }

        public pvs sUS(float r1) {
            this.Mxy = r1;
            return this;
        }

        public pvs sUS(int r1) {
            this.mnm = r1;
            return this;
        }

        public pvs vG(float r1) {
            this.sUS = r1;
            return this;
        }

        public pvs vG(int r1) {
            this.icD = r1;
            return this;
        }

        public pvs vG(int[] r1) {
            this.kj = r1;
            return this;
        }
    }

    private Wyp(@NonNull pvs r3) {
        this.pvs = pvs.pvs(r3);
        this.icD = pvs.icD(r3);
        this.Jd = pvs.vG(r3);
        this.vG = pvs.Jd(r3);
        this.NB = pvs.NB(r3);
        this.sUS = pvs.sUS(r3);
        this.yiw = pvs.yiw(r3);
        this.so = pvs.so(r3);
        this.Mxy = pvs.Mxy(r3);
        this.Wyp = pvs.Wyp(r3);
        this.qh = pvs.qh(r3);
        this.kj = pvs.kj(r3);
        this.Ju = pvs.Ju(r3);
        this.IP = pvs.IP(r3);
        this.bNS = pvs.bNS(r3);
        this.cR = pvs.mnm(r3);
        this.mnm = pvs.vA(r3);
        this.vA = pvs.cR(r3);
        this.zM = pvs.zM(r3);
    }

    /* synthetic */ Wyp(pvs r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static JSONObject pvs(SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r9, int r10) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L12
        JSONArray r1 = new JSONArray();     // Catch: JSONException -> L12
        if (r9 == null) goto L11;
        int r2 = 0;
    L6:
        if (r2 >= r9.size()) goto L11;
        com.bytedance.sdk.openadsdk.core.icD.vG.pvs r3 = r9.valueAt(r2);     // Catch: JSONException -> L12
        if (r3 == null) goto L10;
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L12
        r4.putOpt("force", Double.valueOf(r3.vG)).putOpt("mr", Double.valueOf(r3.icD)).putOpt("phase", Integer.valueOf(r3.pvs)).putOpt("ts", Long.valueOf(r3.Jd));     // Catch: JSONException -> L12
        r1.put(r4);     // Catch: JSONException -> L12
        r0.putOpt("ftc", Integer.valueOf(r10)).putOpt("info", r1);     // Catch: JSONException -> L12
    L10:
        r2 = r2 + 1;
    L11:
        return r0;
    L12:
        return null;
    }

    public JSONObject pvs() {
        JSONObject r0 = new JSONObject();
        JSONObject r1 = this.zM;     // Catch: Exception -> L38
        if (r1 != null) goto L41;
    L10:
        int[] r2 = this.pvs;     // Catch: Exception -> L38
        if (r2 != null) goto L13;
    L15:
        int[] r3 = this.icD;     // Catch: Exception -> L38
        if (r3 != null) goto L18;
    L20:
        int[] r4 = this.vG;     // Catch: Exception -> L38
        if (r4 != null) goto L23;
    L25:
        int[] r5 = this.Jd;     // Catch: Exception -> L38
        if (r5 != null) goto L28;
    L30:
        r0.putOpt("down_x", Float.toString(this.NB)).putOpt("down_y", Float.toString(this.sUS)).putOpt("up_x", Float.toString(this.yiw)).putOpt("up_y", Float.toString(this.so)).putOpt("down_time", Long.valueOf(this.Mxy)).putOpt("up_time", Long.valueOf(this.Wyp)).putOpt("toolType", Integer.valueOf(this.qh)).putOpt("deviceId", Integer.valueOf(this.kj)).putOpt("source", Integer.valueOf(this.Ju)).putOpt("ft", pvs(this.bNS, this.IP)).putOpt("click_area_type", this.cR);     // Catch: Exception -> L38
        int r6 = this.mnm;     // Catch: Exception -> L38
        if (r6 <= 0) goto L33;
        r0.putOpt("areaType", Integer.valueOf(r6));     // Catch: Exception -> L38
    L33:
        JSONObject r7 = this.vA;     // Catch: Exception -> L38
        if (r7 == null) goto L36;
        r0.putOpt("rectInfo", r7);     // Catch: Exception -> L38
        goto L36
    L28:
        if (r5.length != 2) goto L30;
        r0.putOpt("button_width", Integer.valueOf(r5[0])).putOpt("button_height", Integer.valueOf(this.Jd[1]));     // Catch: Exception -> L38
        goto L30
    L23:
        if (r4.length != 2) goto L25;
        r0.putOpt("button_x", Integer.valueOf(r4[0])).putOpt("button_y", Integer.valueOf(this.vG[1]));     // Catch: Exception -> L38
        goto L25
    L18:
        if (r3.length != 2) goto L20;
        r0.putOpt("width", Integer.valueOf(r3[0])).putOpt("height", Integer.valueOf(this.icD[1]));     // Catch: Exception -> L38
        goto L20
    L13:
        if (r2.length != 2) goto L15;
        r0.putOpt("ad_x", Integer.valueOf(r2[0])).putOpt("ad_y", Integer.valueOf(this.pvs[1]));     // Catch: Exception -> L38
        goto L15
    L41:
        Iterator<String> r8 = r1.keys();     // Catch: Exception -> L37
    L7:
        if (r8.hasNext() == false) goto L10;
        String r9 = r8.next();     // Catch: Exception -> L37
        r0.putOpt(r9, this.zM.opt(r9));     // Catch: Exception -> L37
    L36:
        return r0;
    }
}
