package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class zzc implements Runnable {
    final /* synthetic */ LifecycleCallback zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzd zzc;

    zzc(zzd r1, LifecycleCallback r2, String r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzd r0 = this.zzc;
        if (zzd.zza(r0) <= 0) goto L10;
        LifecycleCallback r1 = this.zza;
        if (zzd.zzb(r0) == null) goto L7;
        String r2 = this.zzb;
        Bundle r3 = zzd.zzb(r0).getBundle(r2);
    L8:
        r1.onCreate(r3);
        goto L10
    L7:
        r3 = null;
    L10:
        if (zzd.zza(this.zzc) < 2) goto L13;
        this.zza.onStart();
    L13:
        if (zzd.zza(this.zzc) < 3) goto L16;
        this.zza.onResume();
    L16:
        if (zzd.zza(this.zzc) < 4) goto L19;
        this.zza.onStop();
    L19:
        if (zzd.zza(this.zzc) < 5) goto L22;
        this.zza.onDestroy();
        return;
    }
}
