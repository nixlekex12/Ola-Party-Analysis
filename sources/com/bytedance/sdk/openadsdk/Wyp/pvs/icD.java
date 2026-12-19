package com.bytedance.sdk.openadsdk.Wyp.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.jlb;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private int Jd;
    private int Mxy;
    private boolean NB;
    private cR icD;
    private String pvs;
    private String sUS;
    private int so;
    private String vG;
    private int yiw;

    public icD() {
    }

    public int Jd() {
        return this.Jd;
    }

    public void Jd(int r1) {
        this.Mxy = r1;
    }

    public int Mxy() {
        return this.Mxy;
    }

    public boolean NB() {
        return this.NB;
    }

    public cR icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.yiw = r1;
    }

    public void icD(String r1) {
        this.vG = r1;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(int r1) {
        this.Jd = r1;
    }

    public void pvs(cR r1) {
        this.icD = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(boolean r1) {
        this.NB = r1;
    }

    public String sUS() {
        return this.sUS;
    }

    public int so() {
        return this.so;
    }

    public String vG() {
        if (TextUtils.isEmpty(this.vG) == false) goto L8;
        cR r0 = this.icD;
        if (r0 == null) goto L8;
        this.vG = jlb.pvs(r0);
    L8:
        return this.vG;
    }

    public void vG(int r1) {
        this.so = r1;
    }

    public void vG(String r1) {
        this.sUS = r1;
    }

    public int yiw() {
        return this.yiw;
    }
}
