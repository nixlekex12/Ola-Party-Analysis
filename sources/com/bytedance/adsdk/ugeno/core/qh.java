package com.bytedance.adsdk.ugeno.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qh {
    private qh Jd;
    private qh NB;
    private int icD;
    private com.bytedance.adsdk.ugeno.component.icD pvs;
    private JSONObject vG;

    public qh() {
    }

    public qh Jd() {
        return this.Jd;
    }

    public int icD() {
        return this.icD;
    }

    public void icD(qh r1) {
        this.NB = r1;
    }

    public com.bytedance.adsdk.ugeno.component.icD pvs() {
        return this.pvs;
    }

    public void pvs(int r1) {
        this.icD = r1;
    }

    public void pvs(com.bytedance.adsdk.ugeno.component.icD r1) {
        this.pvs = r1;
    }

    public void pvs(qh r1) {
        this.Jd = r1;
    }

    public void pvs(JSONObject r1) {
        this.vG = r1;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.pvs + ", mEventType=" + this.icD + ", mEvent=" + this.vG + '}';
    }

    public JSONObject vG() {
        return this.vG;
    }
}
