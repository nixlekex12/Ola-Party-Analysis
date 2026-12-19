package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class rCZ implements com.bytedance.adsdk.pvs.icD.icD.pvs {
    private com.bytedance.adsdk.pvs.icD.Jd.Jd pvs;

    public rCZ(com.bytedance.adsdk.pvs.icD.Jd.Jd r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public String icD() {
        return this.pvs.pvs();
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public com.bytedance.adsdk.pvs.icD.Jd.NB pvs() {
        return this.pvs;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r1) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return icD();
    }
}
