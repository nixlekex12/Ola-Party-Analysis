package com.bytedance.sdk.openadsdk.icD.Jd.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ju implements vG {
    public int icD;
    public long pvs;
    public long vG;

    public Ju() {
    }

    public void icD(long r1) {
        this.vG = r1;
    }

    public void pvs(int r1) {
        this.icD = r1;
    }

    public void pvs(long r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.icD.Jd.icD.vG
    public void pvs(JSONObject r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        r4.put("buffers_time", this.pvs);     // Catch: Throwable -> L6
        r4.put("buffers_count", this.icD);     // Catch: Throwable -> L6
        r4.put("total_duration", this.vG);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("PlayBufferModel", th.getMessage());
    }
}
