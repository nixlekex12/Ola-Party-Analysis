package com.bytedance.sdk.openadsdk.core.model;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    private int Jd;
    private List<String> NB;
    private int icD;
    private int pvs;
    private List<Integer> vG;

    public NB() {
    }

    public List<Integer> Jd() {
        return this.vG;
    }

    public int NB() {
        return this.Jd;
    }

    public int icD() {
        return this.pvs;
    }

    public void icD(int r1) {
        this.icD = r1;
    }

    public void icD(List<Integer> r1) {
        this.vG = r1;
    }

    public List<String> pvs() {
        return this.NB;
    }

    public void pvs(int r1) {
        this.pvs = r1;
    }

    public void pvs(List<String> r1) {
        this.NB = r1;
    }

    public JSONObject sUS() {
        JSONObject r0 = new JSONObject();
        r0.put("interceptor_x", this.pvs);     // Catch: Throwable -> L18
        r0.put("interceptor_y", this.icD);     // Catch: Throwable -> L18
        if (this.vG == null) goto L10;
        JSONArray r1 = new JSONArray();     // Catch: Throwable -> L18
        Iterator<Integer> r2 = this.vG.iterator();     // Catch: Throwable -> L18
    L7:
        if (r2.hasNext() == false) goto L9;
        r1.put(r2.next().intValue());     // Catch: Throwable -> L18
        goto L7
    L9:
        r0.put("interceptor_page", r1);     // Catch: Throwable -> L18
    L10:
        r0.put("interceptor_interval_time", this.Jd);     // Catch: Throwable -> L18
        if (this.NB == null) goto L20;
        JSONArray r3 = new JSONArray();     // Catch: Throwable -> L18
        Iterator<String> r4 = this.NB.iterator();     // Catch: Throwable -> L18
    L14:
        if (r4.hasNext() == false) goto L16;
        r3.put(r4.next());     // Catch: Throwable -> L18
        goto L14
    L16:
        r0.put("url_regular", r3);     // Catch: Throwable -> L18
    L20:
        return r0;
    L18:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
        goto L20
    }

    public int vG() {
        return this.icD;
    }

    public void vG(int r1) {
        this.Jd = r1;
    }
}
