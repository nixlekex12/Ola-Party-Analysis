package com.bytedance.sdk.openadsdk.icD.icD;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements icD {
    icD pvs;

    public vG() {
    }

    @Override // com.bytedance.sdk.openadsdk.icD.icD.icD
    public void pvs(JSONObject r4, long r5) throws JSONException {
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(r4, r5);
    L6:
        if (r5 > 0) goto L8;
        r5 = System.currentTimeMillis();
    L8:
        r4.put("event_ts", r5);
    }
}
