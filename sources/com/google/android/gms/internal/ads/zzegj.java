package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
final class zzegj extends TimerTask {
    final /* synthetic */ AlertDialog zza;
    final /* synthetic */ Timer zzb;
    final /* synthetic */ com.google.android.gms.ads.internal.overlay.zzm zzc;

    zzegj(zzegk r1, AlertDialog r2, Timer r3, com.google.android.gms.ads.internal.overlay.zzm r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.zza.dismiss();
        this.zzb.cancel();
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzc;
        if (r0 == null) goto L6;
        r0.zzb();
        return;
    }
}
