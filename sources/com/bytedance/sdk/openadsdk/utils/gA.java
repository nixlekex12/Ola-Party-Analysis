package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class gA {
    private long icD;
    public long pvs;

    private gA(boolean r1) {
        if (r1 == false) goto L6;
        Jd();
        return;
    }

    public static gA icD() {
        return new gA(false);
    }

    public static gA pvs() {
        return new gA(true);
    }

    public void Jd() {
        this.pvs = System.currentTimeMillis();
        this.icD = SystemClock.elapsedRealtime();
    }

    public boolean NB() {
        if (this.icD <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public long pvs(gA r5) {
        return Math.abs(r5.icD - this.icD);
    }

    public String toString() {
        return String.valueOf(this.pvs);
    }

    public long vG() {
        return SystemClock.elapsedRealtime() - this.icD;
    }
}
