package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzaj implements Runnable {
    final /* synthetic */ List zza;
    final /* synthetic */ com.google.android.play.core.splitinstall.zzf zzb;
    final /* synthetic */ zzak zzc;

    zzaj(zzak r1, List r2, com.google.android.play.core.splitinstall.zzf r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzak.zza(this.zzc).zzb(this.zza) == false) goto L6;
        zzak.zzc(this.zzc, this.zzb);
        return;
    L6:
        zzak.zzb(this.zzc, this.zza, this.zzb);
        return;
    L8:
        e = move-exception;
        Log.e("SplitCompat", "Error checking verified files.", e);
        this.zzb.zzb(-11);
    }
}
