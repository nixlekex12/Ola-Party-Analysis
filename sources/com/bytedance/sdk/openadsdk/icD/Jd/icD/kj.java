package com.bytedance.sdk.openadsdk.icD.Jd.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class kj implements vG {
    private long Jd;
    private long icD;
    private String pvs;
    private long vG;

    public kj() {
    }

    public void icD(long r1) {
        this.vG = r1;
    }

    public void pvs(long r1) {
        this.icD = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.icD.Jd.icD.vG
    public void pvs(JSONObject r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        r4.put("preload_url", this.pvs);     // Catch: Throwable -> L6
        r4.put("preload_size", this.icD);     // Catch: Throwable -> L6
        r4.put("load_time", this.vG);     // Catch: Throwable -> L6
        r4.put("local_cache", this.Jd);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("LoadVideoSuccessModel", th.getMessage());
    }

    public void vG(long r1) {
        this.Jd = r1;
    }
}
