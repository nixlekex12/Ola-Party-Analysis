package com.google.android.gms.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
final class zzcl extends BroadcastReceiver {
    final /* synthetic */ zzcm zza;

    zzcl(zzcm r1) {
        this.zza = r1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r2, Intent r3) {
        zzcm.zza(this.zza, r2, r3);
    }
}
