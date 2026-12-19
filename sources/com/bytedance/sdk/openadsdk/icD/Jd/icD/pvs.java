package com.bytedance.sdk.openadsdk.icD.Jd.icD;

import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.vG;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs<T extends vG> {
    private T Jd;
    private boolean NB;
    private String icD;
    private cR pvs;
    private JSONObject vG;

    public pvs(cR r1, String r2, JSONObject r3, T r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public T Jd() {
        return this.Jd;
    }

    public boolean NB() {
        return this.NB;
    }

    public String icD() {
        return this.icD;
    }

    public cR pvs() {
        return this.pvs;
    }

    public void pvs(boolean r1) {
        this.NB = r1;
    }

    public JSONObject vG() {
        if (this.vG != null) goto L6;
        this.vG = new JSONObject();
    L6:
        return this.vG;
    }
}
