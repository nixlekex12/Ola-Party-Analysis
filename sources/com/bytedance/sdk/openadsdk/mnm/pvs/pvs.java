package com.bytedance.sdk.openadsdk.mnm.pvs;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private final int icD;
    private final int pvs;
    private final float vG;

    public pvs(int r1, int r2, float r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    public static JSONObject pvs(pvs r3) throws Throwable {
        JSONObject r0 = new JSONObject();
        r0.put("width", r3.pvs);
        r0.put("height", r3.icD);
        r0.put("alpha", r3.vG);
        return r0;
    }
}
