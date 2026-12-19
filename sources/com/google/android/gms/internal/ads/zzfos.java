package com.google.android.gms.internal.ads;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
final class zzfos extends TimerTask {
    final /* synthetic */ Timer zza;
    final /* synthetic */ zzfou zzb;
    final /* synthetic */ zzchs zzc;

    zzfos(zzfou r1, zzchs r2, Timer r3) {
        this.zzc = r2;
        this.zza = r3;
        this.zzb = r1;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        zzfou.zzc(this.zzb);
        this.zzc.zza(true);
        this.zza.cancel();
    }
}
