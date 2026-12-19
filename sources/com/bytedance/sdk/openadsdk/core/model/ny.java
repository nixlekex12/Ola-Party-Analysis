package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.gA;

/* JADX INFO: loaded from: classes2.dex */
public class ny {
    private gA Jd;
    private long Mxy;
    private long NB;
    private long Wyp;
    public long icD;
    public boolean pvs;
    private int qh;
    private long sUS;
    private long so;
    private gA vG;
    private long yiw;

    public ny() {
        this.vG = gA.icD();
        this.Jd = gA.icD();
    }

    public long Jd() {
        return this.yiw;
    }

    public long NB() {
        return this.so;
    }

    public long icD() {
        return this.NB;
    }

    public void icD(gA r3) {
        this.Jd = r3;
        this.Mxy = r3.pvs(this.vG);
    }

    public gA pvs() {
        return this.vG;
    }

    public void pvs(int r1) {
        this.qh = r1;
    }

    public void pvs(long r1) {
        this.Wyp = r1;
    }

    public void pvs(gA r1) {
        this.vG = r1;
    }

    public void pvs(gA r3, gA r4, int r5, gA r6) {
        this.NB = r3.pvs(this.vG);
        this.sUS = r4.pvs(r3);
        this.yiw = r5;
        this.so = r6.pvs(r4);
    }

    public long sUS() {
        return this.Mxy;
    }

    public int so() {
        return this.qh;
    }

    public long vG() {
        return this.sUS;
    }

    public long yiw() {
        return this.Wyp;
    }
}
