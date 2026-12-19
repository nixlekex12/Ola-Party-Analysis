package com.bytedance.sdk.component.sUS.pvs.sUS;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private int Jd;
    private int Mxy;
    private final int NB;
    private String Wyp;
    private final String icD;
    private final String pvs;
    private boolean qh;
    private final String sUS;
    private String so;
    private final boolean vG;
    private String yiw;

    Jd(String r2, String r3, boolean r4, int r5, String r6) {
        this.Jd = -1;
        this.pvs = r2;
        this.icD = r3;
        this.vG = r4;
        this.NB = r5;
        this.sUS = r6;
    }

    public int Jd() {
        return this.Jd;
    }

    public String Mxy() {
        return this.so;
    }

    public int NB() {
        return this.NB;
    }

    public boolean Wyp() {
        return this.qh;
    }

    public String icD() {
        return this.icD;
    }

    public void icD(int r2) {
        this.Mxy = r2;
        if (r2 != 0) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.yiw) == false) goto L10;
        String r3 = String.valueOf(this.Mxy);
    L8:
        this.yiw = r3;
        return;
    L10:
        r3 = this.yiw + "," + this.Mxy;
        goto L8
    }

    public void icD(String r1) {
        this.so = r1;
    }

    public Runnable pvs(String r2, Map<String, String> r3) {
        return pvs.pvs().pvs(this, r2, r3);
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(int r1) {
        this.Jd = r1;
    }

    public void pvs(String r1) {
        this.yiw = r1;
    }

    public void pvs(boolean r1) {
        this.qh = r1;
    }

    public boolean qh() {
        if (this.Jd != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public String sUS() {
        return this.sUS;
    }

    public int so() {
        return this.Mxy;
    }

    public void vG(String r2) {
        this.Wyp = r2;
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.so) == false) goto L10;
        String r3 = String.valueOf(this.Wyp);
    L8:
        this.so = r3;
        return;
    L10:
        r3 = this.so + "," + this.Wyp;
        goto L8
    }

    public boolean vG() {
        return this.vG;
    }

    public String yiw() {
        return this.yiw;
    }
}
