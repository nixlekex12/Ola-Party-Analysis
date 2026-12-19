package com.bytedance.sdk.openadsdk.icD.Jd.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jd implements vG {
    public int Jd;
    public long icD;
    public long pvs;
    public int vG;

    public Jd() {
    }

    public void icD(int r1) {
        this.Jd = r1;
    }

    public void icD(long r1) {
        this.icD = r1;
    }

    public void pvs(int r1) {
        this.vG = r1;
    }

    public void pvs(long r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.icD.Jd.icD.vG
    public void pvs(JSONObject r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        r4.put("total_duration", this.pvs);     // Catch: Throwable -> L6
        r4.put("buffers_time", this.icD);     // Catch: Throwable -> L6
        r4.put("break_reason", this.vG);     // Catch: Throwable -> L6
        r4.put("video_backup", this.Jd);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("FeedBreakModel", th.getMessage());
    }
}
