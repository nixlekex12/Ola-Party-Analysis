package com.bytedance.sdk.component.adexpress.dynamic.vG;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Wyp {
    private int Jd;
    private int NB;
    private int icD;
    private int pvs;
    private JSONObject sUS;
    private JSONObject so;
    private int vG;
    private JSONObject yiw;

    public Wyp() {
    }

    public int Jd() {
        return this.Jd;
    }

    public void Jd(int r1) {
        this.Jd = r1;
    }

    public int NB() {
        return this.NB;
    }

    public void NB(int r1) {
        this.NB = r1;
    }

    public int icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.icD = r1;
    }

    public void icD(JSONObject r1) {
        this.yiw = r1;
    }

    public int pvs() {
        return this.pvs;
    }

    public void pvs(int r1) {
        this.pvs = r1;
    }

    public void pvs(JSONObject r1) {
        this.sUS = r1;
    }

    public JSONObject sUS() {
        return this.sUS;
    }

    public JSONObject so() {
        return this.so;
    }

    public int vG() {
        return this.vG;
    }

    public void vG(int r1) {
        this.vG = r1;
    }

    public void vG(JSONObject r1) {
        this.so = r1;
    }

    public JSONObject yiw() {
        return this.yiw;
    }
}
