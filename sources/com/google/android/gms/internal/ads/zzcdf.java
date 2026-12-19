package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcdf implements Runnable {
    final /* synthetic */ zzcdi zza;

    zzcdf(zzcdi r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdi r0 = this.zza;
        if (zzcdi.zzi(r0) == null) goto L6;
        zzcdi.zzi(r0).zzd();
        zzcdi.zzi(this.zza).zzi();
        return;
    }
}
