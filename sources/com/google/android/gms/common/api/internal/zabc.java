package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class zabc extends com.google.android.gms.internal.base.zau {
    final /* synthetic */ zabe zaa;

    zabc(zabe r1, Looper r2) {
        this.zaa = r1;
        super(r2);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r3) {
        int r4 = r3.what;
        if (r4 != 1) goto L5;
        zabe.zaj(this.zaa);
        return;
    L5:
        if (r4 == 2) goto L8;
        Log.w("GoogleApiClientImpl", "Unknown message id: " + r4);
        return;
    L8:
        zabe.zai(this.zaa);
    }
}
