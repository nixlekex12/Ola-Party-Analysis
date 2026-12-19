package com.bytedance.sdk.component.so.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public int Jd;
    public int icD;
    public int pvs;
    public int vG;

    public pvs(int r1, int r2, int r3, int r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public JSONObject pvs() {
        JSONObject r0 = new JSONObject();
        r0.put("sdk_thread_num", this.pvs);     // Catch: Throwable -> L5
        r0.put("sdk_max_thread_num", this.icD);     // Catch: Throwable -> L5
        r0.put("app_thread_num", this.vG);     // Catch: Throwable -> L5
        r0.put("app_max_thread_num", this.Jd);     // Catch: Throwable -> L5
    L4:
        return r0;
    }
}
