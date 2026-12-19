package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class zzpv extends BroadcastReceiver {
    final /* synthetic */ zzpw zza;

    /* synthetic */ zzpv(zzpw r1, zzpu r2) {
        this.zza = r1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r4, Intent r5) {
        if (isInitialStickyBroadcast() == true) goto L6;
        zzpw r0 = this.zza;
        zzpw.zzf(r0, zzpp.zzd(r4, r5, zzpw.zzb(r0), zzpw.zzd(r0)));
        return;
    }
}
