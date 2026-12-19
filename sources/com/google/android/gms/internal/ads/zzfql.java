package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfql implements Runnable {
    zzfql() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzfqo.zzb() == null) goto L6;
        zzfqo.zzb().post(zzfqo.zzf());
        zzfqo.zzb().postDelayed(zzfqo.zze(), 200);
        return;
    }
}
