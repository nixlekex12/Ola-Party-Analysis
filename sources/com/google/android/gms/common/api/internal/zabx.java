package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zabx extends BroadcastReceiver {

    @Nullable
    Context zaa;
    private final zabw zab;

    public zabx(zabw r1) {
        this.zab = r1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r1, Intent r2) {
        Uri r3 = r2.getData();
        if (r3 == null) goto L5;
        String r4 = r3.getSchemeSpecificPart();
    L7:
        if ("com.google.android.gms".equals(r4) == false) goto L10;
        this.zab.zaa();
        zab();
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L7
    }

    public final void zaa(Context r1) {
        this.zaa = r1;
    }

    public final synchronized void zab() {
        monitor-enter(this);
        Context r0 = this.zaa;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.unregisterReceiver(this);     // Catch: Throwable -> L9
    L6:
        this.zaa = null;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
