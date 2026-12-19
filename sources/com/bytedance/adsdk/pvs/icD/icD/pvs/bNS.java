package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class bNS implements com.bytedance.adsdk.pvs.icD.icD.pvs {
    private Number pvs;

    public bNS(String r2) {
        if (r2.indexOf(46) < 0) goto L12;
        Float r0 = Float.valueOf(r2);
        this.pvs = r0;
        if (Float.isInfinite(r0.floatValue()) == false) goto L14;
        this.pvs = Double.valueOf(r2);
        return;
    L14:
        return;
    L12:
        this.pvs = Integer.valueOf(r2);     // Catch: NumberFormatException -> L10
        return;
    L10:
        this.pvs = Long.valueOf(r2);
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public String icD() {
        return this.pvs.toString();
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public com.bytedance.adsdk.pvs.icD.Jd.NB pvs() {
        return com.bytedance.adsdk.pvs.icD.Jd.sUS.yiw;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r1) {
        return this.pvs;
    }

    public String toString() {
        return icD();
    }
}
