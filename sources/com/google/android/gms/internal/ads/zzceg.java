package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzceg implements Runnable {
    private final zzcds zza;
    private boolean zzb;

    zzceg(zzcds r1) {
        this.zza = r1;
    }

    private final void zzc() {
        zzfuv r0 = com.google.android.gms.ads.internal.util.zzt.zza;
        r0.removeCallbacks(this);
        r0.postDelayed(this, 250);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb == true) goto L6;
        this.zza.zzt();
        zzc();
        return;
    }

    public final void zza() {
        this.zzb = true;
        this.zza.zzt();
    }

    public final void zzb() {
        this.zzb = false;
        zzc();
    }
}
