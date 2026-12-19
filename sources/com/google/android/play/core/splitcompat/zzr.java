package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzr implements Runnable {
    final /* synthetic */ Set zza;
    final /* synthetic */ SplitCompat zzb;

    zzr(SplitCompat r1, Set r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplitCompat.zzc(this.zzb, this.zza);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e);
    }
}
