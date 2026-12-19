package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class icD extends vA {
    public icD() {
        super(com.bytedance.adsdk.pvs.icD.Jd.vG.vG);
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r2) {
        if (com.bytedance.adsdk.pvs.icD.NB.icD.pvs(this.pvs.pvs(r2)) == true) goto L5;
    L7:
        boolean r3 = false;
    L9:
        return Boolean.valueOf(r3);
    L5:
        if (com.bytedance.adsdk.pvs.icD.NB.icD.pvs(this.icD.pvs(r2)) == false) goto L7;
        r3 = true;
        goto L9
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs.vA
    public String toString() {
        return icD();
    }
}
