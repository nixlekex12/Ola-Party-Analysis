package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ju {
    private final int Jd;
    private final int icD;
    private final int pvs;
    private final int vG;

    public Ju(JSONObject r3) {
        this.pvs = r3.optInt("auto_click", 0);
        this.icD = r3.optInt("close_jump_probability", 0);
        this.vG = r3.optInt("skip_jump_probability", 0);
        this.Jd = r3.optInt("hidden_bar", 0);
    }

    public static boolean pvs(cR r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.SJ() == true) goto L6;
        return false;
    L6:
        if (r1.qVe() != null) goto L9;
        return false;
    L9:
        return r1.qVe().Jd();
    }

    public boolean Jd() {
        if (this.Jd != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public JSONObject NB() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L17
        int r1 = this.pvs;     // Catch: JSONException -> L17
        if (r1 != 1) goto L5;
        r0.put("auto_click", r1);     // Catch: JSONException -> L17
    L5:
        int r2 = this.icD;     // Catch: JSONException -> L17
        if (r2 <= 0) goto L9;
        if (r2 > 100) goto L9;
        r0.put("close_jump_probability", r2);     // Catch: JSONException -> L17
    L9:
        int r3 = this.vG;     // Catch: JSONException -> L17
        if (r3 <= 0) goto L14;
        if (r3 > 100) goto L14;
        r0.put("skip_jump_probability", r3);     // Catch: JSONException -> L17
    L14:
        if (this.Jd != 1) goto L16;
        r0.put("hidden_bar", 1);     // Catch: JSONException -> L17
    L16:
        return r0;
    L17:
        return null;
    }

    public int icD() {
        int r0 = this.icD;
        if (r0 >= 0) goto L5;
        return 0;
    L5:
        if (r0 > 100) goto L10;
        return r0;
    L10:
        return 0;
    }

    public int pvs() {
        return this.pvs;
    }

    public int vG() {
        int r0 = this.vG;
        if (r0 >= 0) goto L5;
        return 0;
    L5:
        if (r0 > 100) goto L10;
        return r0;
    L10:
        return 0;
    }
}
