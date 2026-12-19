package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IP extends vA {
    public IP() {
        super(com.bytedance.adsdk.pvs.icD.Jd.vG.Wyp);
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r3) {
        Object r0 = this.pvs.pvs(r3);
        Object r4 = this.icD.pvs(r3);
        if (r0 != null) goto L7;
        if (r4 != null) goto L7;
        return Boolean.FALSE;
    L7:
        if (r0 != null) goto L11;
        if (r4 == null) goto L11;
        return Boolean.TRUE;
    L11:
        if (r0 == null) goto L16;
        if (r4 != null) goto L16;
        return Boolean.TRUE;
    L16:
        if ((r0 instanceof Number) == true) goto L18;
    L22:
        boolean r5 = r0.equals(r4);
    L21:
        return Boolean.valueOf(!r5);
    L18:
        if ((r4 instanceof Number) == false) goto L22;
        r5 = com.bytedance.adsdk.pvs.icD.NB.pvs.icD.pvs((Number) r0, (Number) r4);
        goto L21
    }
}
