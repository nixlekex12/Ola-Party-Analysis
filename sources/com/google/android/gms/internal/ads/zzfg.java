package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzfg {
    public final Object zza;
    private zzaf zzb;
    private boolean zzc;
    private boolean zzd;

    public zzfg(Object r1) {
        this.zza = r1;
        this.zzb = new zzaf();
    }

    public final boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (zzfg.class == r3.getClass()) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzfg) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(int r2, zzfe r3) {
        if (this.zzd == false) goto L5;
        return;
    L5:
        if (r2 == (-1)) goto L7;
        this.zzb.zza(r2);
    L7:
        this.zzc = true;
        r3.zza(this.zza);
    }

    public final void zzb(zzff r3) {
        if (this.zzd == false) goto L5;
        return;
    L5:
        if (this.zzc == false) goto L9;
        zzah r0 = this.zzb.zzb();
        this.zzb = new zzaf();
        this.zzc = false;
        r3.zza(this.zza, r0);
        return;
    }

    public final void zzc(zzff r3) {
        this.zzd = true;
        if (this.zzc == false) goto L6;
        this.zzc = false;
        r3.zza(this.zza, this.zzb.zzb());
        return;
    }
}
