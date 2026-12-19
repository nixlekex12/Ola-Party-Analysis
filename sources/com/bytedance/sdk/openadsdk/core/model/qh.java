package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qh {
    private String icD;
    private String pvs;
    private int vG;

    public qh() {
    }

    @Nullable
    public JSONObject Jd() {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put("u", this.pvs);     // Catch: Exception -> L4
        r0.put("ft", this.vG);     // Catch: Exception -> L4
        r0.put("fu", this.icD);     // Catch: Exception -> L4
        return r0;
    L4:
        return null;
    }

    public String icD() {
        return this.icD;
    }

    public void icD(String r1) {
        this.icD = r1;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(int r1) {
        this.vG = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public int vG() {
        return this.vG;
    }
}
