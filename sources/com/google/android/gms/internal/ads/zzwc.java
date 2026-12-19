package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzwc implements zzzg {
    private final zzzg zza;
    private final zzde zzb;

    public zzwc(zzzg r1, zzde r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzwc) == true) goto L8;
        return false;
    L8:
        zzwc r6 = (zzwc) r5;
        if (this.zza.equals(r6.zza) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.zzb.equals(r6.zzb) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzb.hashCode() + 527;
        return (r0 * 31) + this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final int zza(int r2) {
        return this.zza.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final int zzb(int r2) {
        return this.zza.zzb(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final int zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final zzan zzd(int r3) {
        zzzg r0 = this.zza;
        return this.zzb.zzb(r0.zza(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final zzde zze() {
        return this.zzb;
    }
}
