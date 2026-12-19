package com.bytedance.sdk.openadsdk.core.ugen.NB;

import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private String Jd;
    private String NB;
    private String icD;
    private String pvs;
    private String vG;

    public pvs() {
    }

    public pvs Jd(String r1) {
        this.Jd = r1;
        return this;
    }

    public String Jd() {
        return this.Jd;
    }

    public pvs NB(String r1) {
        this.NB = r1;
        return this;
    }

    public String NB() {
        return this.NB;
    }

    public pvs icD(String r1) {
        this.icD = r1;
        return this;
    }

    public String icD() {
        return this.icD;
    }

    public pvs pvs(String r1) {
        this.pvs = r1;
        return this;
    }

    public String pvs() {
        return this.pvs;
    }

    public JSONObject pvs(pvs r7) {
        JSONObject r3 = new JSONObject();
        r3.put("id", this.pvs);     // Catch: JSONException -> L7
        r3.put("md5", this.icD);     // Catch: JSONException -> L7
        r3.put(RemoteMessageConst.Notification.URL, this.vG);     // Catch: JSONException -> L7
        if (r7 == null) goto L6;
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L7
        r4.put("id", r7.pvs());     // Catch: JSONException -> L7
        r4.put("md5", r7.icD());     // Catch: JSONException -> L7
        r4.put(RemoteMessageConst.Notification.URL, r7.vG());     // Catch: JSONException -> L7
        r3.put("overlay", r4);     // Catch: JSONException -> L7
    L6:
        return r3;
    L7:
        return null;
    }

    public pvs vG(String r1) {
        this.vG = r1;
        return this;
    }

    public String vG() {
        return this.vG;
    }
}
