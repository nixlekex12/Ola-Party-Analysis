package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmu implements zzlp {
    private final zzer zza;
    private boolean zzb;
    private long zzc;
    private long zzd;
    private zzcl zze;

    public zzmu(zzer r1) {
        this.zza = r1;
        this.zze = zzcl.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final long zza() {
        long r0 = this.zzc;
        if (this.zzb == false) goto L10;
        long r2 = SystemClock.elapsedRealtime() - this.zzd;
        zzcl r4 = this.zze;
        if (r4.zzc != 1.0f) goto L7;
        long r3 = zzgd.zzr(r2);
    L9:
        return r0 + r3;
    L7:
        r3 = r4.zza(r2);
        goto L9
    L10:
        return r0;
    }

    public final void zzb(long r1) {
        this.zzc = r1;
        if (this.zzb == false) goto L6;
        this.zzd = SystemClock.elapsedRealtime();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final zzcl zzc() {
        return this.zze;
    }

    public final void zzd() {
        if (this.zzb == true) goto L6;
        this.zzd = SystemClock.elapsedRealtime();
        this.zzb = true;
        return;
    }

    public final void zze() {
        if (this.zzb == false) goto L6;
        zzb(zza());
        this.zzb = false;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final void zzg(zzcl r3) {
        if (this.zzb == false) goto L5;
        zzb(zza());
    L5:
        this.zze = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final /* synthetic */ boolean zzj() {
        throw null;
    }
}
