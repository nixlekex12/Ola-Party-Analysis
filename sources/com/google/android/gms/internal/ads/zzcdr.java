package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcdr implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcds zzb;

    zzcdr(zzcds r1, boolean r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcds.zzm(this.zzb, "windowVisibilityChanged", new String[]{"isVisible", String.valueOf(this.zza)});
    }
}
