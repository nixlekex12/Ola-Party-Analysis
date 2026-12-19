package com.bytedance.sdk.openadsdk.icD.Jd.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class IP implements vG {
    private final int Jd;
    private final String NB;
    private long icD;
    private long pvs;
    private final int vG;

    public IP(com.bykv.vk.openvk.component.video.api.vG.pvs r2) {
        this.vG = r2.pvs();
        this.Jd = r2.icD();
        this.NB = r2.vG();
    }

    public void icD(long r1) {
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
        r4.put("total_duration", this.icD);     // Catch: Throwable -> L6
        r4.put("error_code", this.vG);     // Catch: Throwable -> L6
        r4.put("extra_error_code", this.Jd);     // Catch: Throwable -> L6
        r4.put("error_message", this.NB);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("PlayErrorModel", th.getMessage());
    }
}
