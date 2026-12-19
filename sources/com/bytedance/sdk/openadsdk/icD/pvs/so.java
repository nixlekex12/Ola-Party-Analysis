package com.bytedance.sdk.openadsdk.icD.pvs;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public class so implements com.bytedance.sdk.component.sUS.pvs.pvs.NB {
    public static final so pvs = null;
    private volatile SQLiteDatabase icD;

    static {
        pvs = new so();
    }

    public so() {
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.NB
    public String Jd() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.NB
    public String NB() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.NB
    public String icD() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.NB
    public SQLiteDatabase pvs(Context r2) {
        if (this.icD != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.icD != null) goto L8;
        this.icD = com.bytedance.sdk.openadsdk.core.NB.pvs(r2).pvs().pvs();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.NB
    public String pvs() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.NB
    public String sUS() {
        return null;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.NB
    public String vG() {
        return null;
    }
}
