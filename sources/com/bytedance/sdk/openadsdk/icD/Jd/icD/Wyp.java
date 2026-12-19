package com.bytedance.sdk.openadsdk.icD.Jd.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp implements vG {
    private int Jd;
    private String NB;
    private long icD;
    private String pvs;
    private String sUS;
    private long vG;

    public Wyp() {
    }

    public void icD(long r1) {
        this.vG = r1;
    }

    public void icD(String r1) {
        this.NB = r1;
    }

    public void pvs(int r1) {
        this.Jd = r1;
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
        r4.put("error_code", this.Jd);     // Catch: Throwable -> L6
        r4.put("error_message", this.NB);     // Catch: Throwable -> L6
        r4.put("error_message_server", this.sUS);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("LoadVideoErrorModel", th.getMessage());
    }

    public void vG(String r1) {
        this.sUS = r1;
    }
}
