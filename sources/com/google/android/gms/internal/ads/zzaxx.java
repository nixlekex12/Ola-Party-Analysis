package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxx extends BroadcastReceiver {
    private boolean zza;

    zzaxx(@NonNull Context r3) {
        this.zza = true;
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.USER_PRESENT");
        r0.addAction("android.intent.action.SCREEN_OFF");
        r3.registerReceiver(this, r0);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r2, Intent r3) {
        if ("android.intent.action.USER_PRESENT".equals(r3.getAction()) == false) goto L8;
        boolean r4 = true;
    L5:
        this.zza = r4;
        return;
    L8:
        if ("android.intent.action.SCREEN_OFF".equals(r3.getAction()) == false) goto L10;
        r4 = false;
        goto L5
    }

    final boolean zza() {
        return this.zza;
    }
}
