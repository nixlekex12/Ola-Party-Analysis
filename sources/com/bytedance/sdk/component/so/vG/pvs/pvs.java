package com.bytedance.sdk.component.so.vG.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.component.so.vG.icD;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private long Jd;
    private long NB;
    private int icD;
    private String pvs;
    private long sUS;
    private long vG;

    public pvs() {
    }

    public long Jd() {
        return this.Jd;
    }

    public long NB() {
        return this.NB;
    }

    public int icD() {
        return this.icD;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(icD r5) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(this.pvs) == false) goto L6;
        this.pvs = r5.icD();     // Catch: Throwable -> L10
    L6:
        this.vG += r5.sUS();     // Catch: Throwable -> L10
        this.Jd += r5.yiw();     // Catch: Throwable -> L10
        this.NB = Math.max(this.NB, r5.sUS());     // Catch: Throwable -> L10
        this.sUS = Math.max(this.sUS, r5.yiw());     // Catch: Throwable -> L10
        this.icD++;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        r5.sUS();
        r5.yiw();
        toString();
    }

    public long sUS() {
        return this.sUS;
    }

    public String toString() {
        return this.pvs + " times=" + this.icD + ",waitMaxTime=" + this.NB + ",runMaxTime=" + this.sUS + ",runTotalTime=" + this.Jd + ",waitTotalTime=" + this.vG;
    }

    public long vG() {
        return this.vG;
    }
}
