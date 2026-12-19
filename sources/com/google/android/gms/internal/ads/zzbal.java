package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class zzbal extends BroadcastReceiver {
    final /* synthetic */ zzbao zza;

    zzbal(zzbao r1) {
        this.zza = r1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r1, Intent r2) {
        zzbao.zzb(this.zza, 3);
    }
}
