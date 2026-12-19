package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzjz implements Runnable {
    final /* synthetic */ zzka zza;

    zzjz(zzka r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb.zzl(this.zza.zza, null);
        zzkb.zzm(this.zza.zza);
    }
}
