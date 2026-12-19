package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vG extends vA {
    public vG() {
        super(com.bytedance.adsdk.pvs.icD.Jd.vG.Jd);
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r2) {
        if (com.bytedance.adsdk.pvs.icD.NB.icD.pvs(this.pvs.pvs(r2)) == false) goto L5;
    L8:
        boolean r3 = true;
    L10:
        return Boolean.valueOf(r3);
    L5:
        if (com.bytedance.adsdk.pvs.icD.NB.icD.pvs(this.icD.pvs(r2)) == true) goto L8;
        r3 = false;
        goto L10
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs.vA
    public String toString() {
        return icD();
    }
}
