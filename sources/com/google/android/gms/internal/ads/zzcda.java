package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
final class zzcda implements Runnable {
    final /* synthetic */ MediaPlayer zza;
    final /* synthetic */ zzcdi zzb;

    zzcda(zzcdi r1, MediaPlayer r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdi.zzl(this.zzb, this.zza);
        zzcdi r0 = this.zzb;
        if (zzcdi.zzi(r0) == null) goto L6;
        zzcdi.zzi(r0).zzf();
        return;
    }
}
