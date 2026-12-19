package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends vA {
    public sUS() {
        super(com.bytedance.adsdk.pvs.icD.Jd.vG.sUS);
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r4) {
        Object r0 = this.pvs.pvs(r4);
        if (r0 != null) goto L5;
        return null;
    L5:
        Object r5 = this.icD.pvs(r4);
        if (r5 != null) goto L9;
        return null;
    L9:
        return com.bytedance.adsdk.pvs.icD.NB.pvs.vG.pvs(r0, (Number) r5);
    }
}
