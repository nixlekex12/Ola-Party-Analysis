package com.bytedance.sdk.component.so.vG;

/* JADX INFO: loaded from: classes.dex */
public abstract class icD implements Comparable<icD>, Runnable {
    private long Jd;
    private long NB;
    private String icD;
    private int pvs;
    private long sUS;
    private Runnable vG;

    public icD(int r1, String r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public icD(String r2) {
        this.pvs = 5;
        this.icD = r2;
    }

    public icD(String r2, Runnable r3) {
        this.pvs = 5;
        this.icD = r2;
        this.vG = r3;
    }

    public long Jd() {
        return this.NB;
    }

    public long NB() {
        return this.sUS;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(icD r1) {
        return pvs(r1);
    }

    public String icD() {
        return this.icD;
    }

    public void icD(long r1) {
        this.NB = r1;
    }

    public int pvs() {
        return this.pvs;
    }

    public int pvs(icD r3) {
        if (pvs() >= r3.pvs()) goto L7;
        return 1;
    L7:
        if (pvs() < r3.pvs()) goto L10;
        return -1;
    L10:
        return 0;
    }

    public void pvs(int r1) {
        this.pvs = r1;
    }

    public void pvs(long r1) {
        this.Jd = r1;
    }

    public long sUS() {
        return this.NB - this.Jd;
    }

    public Runnable so() {
        return this.vG;
    }

    public long vG() {
        return this.Jd;
    }

    public void vG(long r1) {
        this.sUS = r1;
    }

    public long yiw() {
        return this.sUS - this.NB;
    }
}
