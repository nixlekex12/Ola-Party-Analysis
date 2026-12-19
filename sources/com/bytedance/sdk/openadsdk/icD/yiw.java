package com.bytedance.sdk.openadsdk.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {
    private long Jd;
    private long NB;
    private long icD;
    private long pvs;
    private long vG;

    public yiw() {
    }

    public void Jd(long r6) {
        if (this.Jd > 0) goto L6;
        this.Jd = r6;
        return;
    }

    public void NB(long r6) {
        if (this.NB > 0) goto L6;
        this.NB = r6;
        return;
    }

    public JSONObject icD() {
        return pvs(null);
    }

    public void icD(long r6) {
        if (this.icD > 0) goto L6;
        this.icD = r6;
        return;
    }

    public JSONObject pvs(JSONObject r6) {
        if (r6 == null) goto L17;
    L4:
        long r0 = this.pvs;     // Catch: Exception -> L16
        if (r0 <= 0) goto L15;
        r6.put("show_start", r0);     // Catch: Exception -> L16
        long r1 = this.icD;     // Catch: Exception -> L16
        if (r1 <= 0) goto L15;
        r6.put("show_firstQuartile", r1);     // Catch: Exception -> L16
        long r2 = this.vG;     // Catch: Exception -> L16
        if (r2 <= 0) goto L15;
        r6.put("show_mid", r2);     // Catch: Exception -> L16
        long r3 = this.Jd;     // Catch: Exception -> L16
        if (r3 <= 0) goto L15;
        r6.put("show_thirdQuartile", r3);     // Catch: Exception -> L16
        long r4 = this.NB;     // Catch: Exception -> L16
        if (r4 <= 0) goto L15;
        r6.put("show_full", r4);     // Catch: Exception -> L16
    L15:
        return r6;
    L17:
        r6 = new JSONObject();     // Catch: Exception -> L16
        goto L4
    }

    public void pvs(long r6) {
        if (this.pvs > 0) goto L6;
        this.pvs = r6;
        return;
    }

    public void pvs(long r6, float r8) {
        if (r8 <= 0.0f) goto L5;
        pvs(r6);
    L5:
        double r0 = r8;
        if (r0 < 0.25d) goto L9;
        pvs(r6);
        icD(r6);
    L9:
        if (r0 < 0.5d) goto L12;
        pvs(r6);
        icD(r6);
        vG(r6);
    L12:
        if (r0 < 0.75d) goto L15;
        pvs(r6);
        icD(r6);
        vG(r6);
        Jd(r6);
    L15:
        if (r8 < 1.0f) goto L18;
        pvs(r6);
        icD(r6);
        vG(r6);
        Jd(r6);
        NB(r6);
        return;
    }

    public boolean pvs() {
        if (this.pvs <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void vG(long r6) {
        if (this.vG > 0) goto L6;
        this.vG = r6;
        return;
    }
}
