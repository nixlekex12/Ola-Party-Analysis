package com.bytedance.sdk.component.vG.pvs;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    long Jd;
    long NB;
    long icD;
    long pvs;
    long sUS;
    long so;
    long vG;
    long yiw;

    public pvs() {
        this.pvs = SystemClock.elapsedRealtime();
    }

    public long IP() {
        return this.icD;
    }

    public long Jd() {
        return this.pvs;
    }

    public void Ju() {
        this.so = SystemClock.elapsedRealtime();
    }

    public long Mxy() {
        return this.NB;
    }

    public void NB() {
        this.sUS = SystemClock.elapsedRealtime();
    }

    public long Wyp() {
        return this.yiw;
    }

    public void bNS() {
        this.icD = SystemClock.elapsedRealtime();
    }

    public void icD() {
        this.Jd = SystemClock.elapsedRealtime();
    }

    public long kj() {
        return this.so;
    }

    public void pvs() {
        this.vG = SystemClock.elapsedRealtime();
    }

    public void qh() {
        this.yiw = SystemClock.elapsedRealtime();
    }

    public long sUS() {
        return this.sUS;
    }

    public long so() {
        return this.Jd;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.pvs + ", asyncCallExecTs=" + this.icD + ", requestStartExecTs=" + this.vG + ", requestConnectStartTs=" + this.Jd + ", requestConnectFinishTs=" + this.NB + ", reqCallServerStartTs=" + this.yiw + ", reqCallServerFinishTs=" + this.so + '}';
    }

    public void vG() {
        this.NB = SystemClock.elapsedRealtime();
    }

    public long yiw() {
        return this.vG;
    }
}
