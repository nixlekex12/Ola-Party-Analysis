package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class zM implements com.bytedance.adsdk.pvs.icD.icD.icD {
    private com.bytedance.adsdk.pvs.icD.icD.pvs icD;
    private com.bytedance.adsdk.pvs.icD.icD.pvs pvs;
    private com.bytedance.adsdk.pvs.icD.icD.pvs vG;

    public zM() {
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public String icD() {
        return this.pvs.icD() + "?" + this.icD.icD() + ":" + this.vG.icD();
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.icD
    public void icD(com.bytedance.adsdk.pvs.icD.icD.pvs r1) {
        this.icD = r1;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public com.bytedance.adsdk.pvs.icD.Jd.NB pvs() {
        return com.bytedance.adsdk.pvs.icD.Jd.sUS.pvs;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r2) {
        Object r0 = this.pvs.pvs(r2);
        if (r0 != null) goto L7;
        return null;
    L7:
        if (((Boolean) r0).booleanValue() == false) goto L11;
        com.bytedance.adsdk.pvs.icD.icD.pvs r1 = this.icD;
    L10:
        return r1.pvs(r2);
    L11:
        r1 = this.vG;
        goto L10
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.icD
    public void pvs(com.bytedance.adsdk.pvs.icD.icD.pvs r1) {
        this.pvs = r1;
    }

    public String toString() {
        return icD();
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.icD
    public void vG(com.bytedance.adsdk.pvs.icD.icD.pvs r1) {
        this.vG = r1;
    }
}
