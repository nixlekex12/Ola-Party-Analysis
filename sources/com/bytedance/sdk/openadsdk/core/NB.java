package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends sUS {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile NB pvs;

    private NB(Context r1) {
        super(r1);
    }

    public static NB pvs(Context r2) {
        if (pvs != null) goto L15;
        monitor-enter(NB.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new NB(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(NB.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.core.sUS
    public /* bridge */ /* synthetic */ sUS.vG pvs() {
        return super.pvs();
    }
}
