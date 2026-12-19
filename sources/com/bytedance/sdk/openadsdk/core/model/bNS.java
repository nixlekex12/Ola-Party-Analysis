package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class bNS {
    private double Jd;
    private boolean NB;
    private int icD;
    private String pvs;
    private String sUS;
    private int vG;

    public bNS() {
    }

    public double Jd() {
        return this.Jd;
    }

    public boolean NB() {
        if (TextUtils.isEmpty(this.pvs) == false) goto L5;
        return false;
    L5:
        if (this.icD > 0) goto L7;
        return false;
    L7:
        if (this.vG <= 0) goto L13;
        return true;
    L13:
        return false;
    }

    public int icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.vG = r1;
    }

    public void icD(String r1) {
        this.sUS = r1;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(int r1) {
        this.icD = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(boolean r1) {
        this.NB = r1;
    }

    public boolean sUS() {
        return this.NB;
    }

    public int vG() {
        return this.vG;
    }

    public String yiw() {
        return this.sUS;
    }
}
