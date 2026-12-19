package com.google.android.play.core.splitcompat;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
final class zzq implements Runnable {
    final /* synthetic */ SplitCompat zza;

    zzq(SplitCompat r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplitCompat.zza(this.zza).zzk();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("SplitCompat", "Failed to cleanup splitcompat storage", e);
    }
}
