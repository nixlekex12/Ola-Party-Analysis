package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private String Jd;
    private double NB;
    private String icD;
    private String pvs;
    private int sUS;
    private String vG;
    private int yiw;

    public vG() {
        this.pvs = "";
        this.icD = "";
        this.vG = "";
        this.Jd = "";
        this.NB = -1.0d;
        this.sUS = -1;
    }

    public double Jd() {
        return this.NB;
    }

    public void Jd(String r1) {
        this.Jd = r1;
    }

    public int NB() {
        return this.sUS;
    }

    public String icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.yiw = r1;
    }

    public void icD(String r1) {
        this.icD = r1;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(double r4) {
        if (r4 >= 1.0d) goto L5;
    L9:
        this.NB = -1.0d;
        return;
    L5:
        if (r4 > 5.0d) goto L9;
        this.NB = r4;
    }

    public void pvs(int r1) {
        if (r1 > 0) goto L5;
        this.sUS = -1;
        return;
    L5:
        this.sUS = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public int sUS() {
        return this.yiw;
    }

    public JSONObject so() {
        JSONObject r0 = new JSONObject();
        r0.put("app_name", icD());     // Catch: Exception -> L5
        r0.put("app_size", sUS());     // Catch: Exception -> L5
        r0.put("comment_num", NB());     // Catch: Exception -> L5
        r0.put("download_url", pvs());     // Catch: Exception -> L5
        r0.put("package_name", vG());     // Catch: Exception -> L5
        r0.put("score", Jd());     // Catch: Exception -> L5
        r0.put("app_category", yiw());     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(e.toString());
        goto L7
    }

    public String vG() {
        return this.vG;
    }

    public void vG(String r1) {
        this.vG = r1;
    }

    public String yiw() {
        return this.Jd;
    }
}
