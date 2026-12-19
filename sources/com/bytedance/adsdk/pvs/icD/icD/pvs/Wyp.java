package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Wyp implements com.bytedance.adsdk.pvs.icD.icD.pvs {
    private String icD;
    private com.bytedance.adsdk.pvs.icD.icD.pvs[] pvs;
    private com.bytedance.adsdk.pvs.icD.pvs.pvs vG;

    public Wyp(String r1) {
        this.icD = r1;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public String icD() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.icD);
        r0.append("(");
        com.bytedance.adsdk.pvs.icD.icD.pvs[] r1 = this.pvs;
        if (r1 != null) goto L5;
    L10:
        r0.append(")");
        return r0.toString();
    L5:
        if (r1.length <= 0) goto L10;
        int r2 = 0;
    L7:
        com.bytedance.adsdk.pvs.icD.icD.pvs[] r3 = this.pvs;
        if (r2 >= r3.length) goto L10;
        r0.append(r3[r2].icD());
        r0.append(",");
        r2 = r2 + 1;
        goto L7
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public com.bytedance.adsdk.pvs.icD.Jd.NB pvs() {
        return com.bytedance.adsdk.pvs.icD.Jd.icD.pvs;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r5) {
        com.bytedance.adsdk.pvs.icD.pvs.pvs r0 = new com.bytedance.adsdk.pvs.icD.pvs.pvs();
        this.vG = r0;
        r0.pvs(this.icD);
        Object[] r1 = new Object[this.pvs.length];
        int r2 = 0;
    L3:
        com.bytedance.adsdk.pvs.icD.icD.pvs[] r3 = this.pvs;
        if (r2 >= r3.length) goto L9;
        com.bytedance.adsdk.pvs.icD.icD.pvs r4 = r3[r2];
        if (r4 == null) goto L8;
        r1[r2] = r4.pvs(r5);
    L8:
        r2 = r2 + 1;
        goto L3
    L9:
        this.vG.pvs(r1);
        return this.vG;
    }

    public void pvs(com.bytedance.adsdk.pvs.icD.icD.pvs[] r1) {
        this.pvs = r1;
    }
}
