package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzip extends BroadcastReceiver implements Runnable {
    final /* synthetic */ zzir zza;
    private final zziq zzb;
    private final Handler zzc;

    public zzip(zzir r1, Handler r2, zziq r3) {
        this.zza = r1;
        this.zzc = r2;
        this.zzb = r3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r1, Intent r2) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(r2.getAction()) == false) goto L6;
        this.zzc.post(this);
        return;
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
