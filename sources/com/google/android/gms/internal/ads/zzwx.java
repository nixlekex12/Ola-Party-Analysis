package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzwx implements zzzp {
    public long zza;
    public long zzb;

    @Nullable
    public zzzo zzc;

    @Nullable
    public zzwx zzd;

    public zzwx(long r1, int r3) {
        zze(r1, 65536);
    }

    public final int zza(long r3) {
        long r4 = r3 - this.zza;
        int r0 = this.zzc.zzb;
        return (int) r4;
    }

    public final zzwx zzb() {
        this.zzc = null;
        zzwx r1 = this.zzd;
        this.zzd = null;
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzzp
    public final zzzo zzc() {
        zzzo r0 = this.zzc;
        r0.getClass();
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzzp
    @Nullable
    public final zzzp zzd() {
        zzwx r0 = this.zzd;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.zzc == null) goto L10;
        return r0;
    L10:
        return null;
    }

    public final void zze(long r3, int r5) {
        if (this.zzc != null) goto L5;
        boolean r6 = true;
    L6:
        zzeq.zzf(r6);
        this.zza = r3;
        this.zzb = r3 + 65536;
        return;
    L5:
        r6 = false;
        goto L6
    }
}
