package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzjd implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzll zzc;
    final /* synthetic */ zzkb zzd;

    zzjd(zzkb r1, zzp r2, boolean r3, zzll r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zzd;
        zzeo r1 = zzkb.zzh(r0);
        if (r1 != null) goto L6;
        r0.zzs.zzaz().zzd().zza("Discarding data. Failed to set user property");
        return;
    L6:
        Preconditions.checkNotNull(this.zza);
        zzkb r2 = this.zzd;
        if (this.zzb == false) goto L9;
        zzll r3 = null;
    L10:
        r2.zzD(r1, r3, this.zza);
        zzkb.zzp(this.zzd);
        return;
    L9:
        r3 = this.zzc;
        goto L10
    }
}
