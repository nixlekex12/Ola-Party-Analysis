package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes2.dex */
public class vA {
    private long Jd;
    private String NB;
    private long icD;
    private long pvs;
    private long vG;

    public vA() {
        this.pvs = 10000;
        this.icD = 10000;
        this.vG = 10;
        this.Jd = 20;
        this.NB = "";
    }

    public long Jd() {
        return this.Jd;
    }

    public void Jd(long r4) {
        if (r4 >= 0) goto L6;
        this.Jd = 20;
        return;
    L6:
        this.Jd = r4;
    }

    public String NB() {
        return this.NB;
    }

    public long icD() {
        return this.icD;
    }

    public void icD(long r4) {
        if (r4 >= 0) goto L6;
        this.icD = 20;
        return;
    L6:
        this.icD = r4;
    }

    public long pvs() {
        return this.pvs;
    }

    public void pvs(long r4) {
        if (r4 > 0) goto L6;
        this.pvs = 10;
        return;
    L6:
        this.pvs = r4;
    }

    public void pvs(String r1) {
        this.NB = r1;
    }

    public long vG() {
        return this.vG;
    }

    public void vG(long r4) {
        if (r4 > 0) goto L6;
        this.vG = 10;
        return;
    L6:
        this.vG = r4;
    }
}
