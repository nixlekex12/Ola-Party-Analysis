package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class zabh extends com.google.android.gms.internal.base.zau {
    final /* synthetic */ zabi zaa;

    zabh(zabi r1, Looper r2) {
        this.zaa = r1;
        super(r2);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r3) {
        int r0 = r3.what;
        if (r0 != 1) goto L5;
        ((zabg) r3.obj).zab(this.zaa);
        return;
    L5:
        if (r0 == 2) goto L9;
        Log.w("GACStateManager", "Unknown message id: " + r0);
        return;
    L9:
        throw ((RuntimeException) r3.obj);
    }
}
