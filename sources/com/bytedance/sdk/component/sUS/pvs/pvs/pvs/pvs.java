package com.bytedance.sdk.component.sUS.pvs.pvs.pvs;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends icD {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile pvs pvs;

    private pvs(Context r1) {
        super(r1);
    }

    public static pvs pvs(Context r2) {
        if (pvs != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new pvs(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.icD
    public /* bridge */ /* synthetic */ icD.C0217icD pvs() {
        return super.pvs();
    }
}
