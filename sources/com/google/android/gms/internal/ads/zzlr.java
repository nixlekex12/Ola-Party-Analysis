package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzlr {
    public final zzvo zza;
    public final long zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;

    zzlr(zzvo r3, long r4, long r6, long r8, long r10, boolean r12, boolean r13, boolean r14, boolean r15) {
        boolean r0 = true;
        if (r15 == false) goto L7;
        if (r13 == true) goto L7;
        boolean r1 = false;
    L8:
        zzeq.zzd(r1);
        if (r14 == false) goto L13;
        if (r13 == true) goto L13;
        r0 = false;
    L13:
        zzeq.zzd(r0);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r6;
        this.zzd = r8;
        this.zze = r10;
        this.zzf = false;
        this.zzg = r13;
        this.zzh = r14;
        this.zzi = r15;
        return;
    L7:
        r1 = true;
        goto L8
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L27:
        return false;
    L8:
        if (zzlr.class != r8.getClass()) goto L27;
        zzlr r9 = (zzlr) r8;
        if (this.zzb != r9.zzb) goto L27;
        if (this.zzc != r9.zzc) goto L27;
        if (this.zzd != r9.zzd) goto L27;
        if (this.zze != r9.zze) goto L27;
        if (this.zzg != r9.zzg) goto L27;
        if (this.zzh != r9.zzh) goto L27;
        if (this.zzi != r9.zzi) goto L27;
        if (zzgd.zzG(this.zza, r9.zza) == false) goto L27;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() + 527;
        long r1 = this.zze;
        long r3 = this.zzd;
        long r5 = this.zzc;
        return (((((((((((((r0 * 31) + ((int) this.zzb)) * 31) + ((int) r5)) * 31) + ((int) r3)) * 31) + ((int) r1)) * 961) + (this.zzg ? 1 : 0)) * 31) + (this.zzh ? 1 : 0)) * 31) + (this.zzi ? 1 : 0);
    }

    public final zzlr zza(long r18) {
        if (r18 != this.zzc) goto L6;
        return this;
    L6:
        return new zzlr(this.zza, this.zzb, r18, this.zzd, this.zze, false, this.zzg, this.zzh, this.zzi);
    }

    public final zzlr zzb(long r18) {
        if (r18 != this.zzb) goto L6;
        return this;
    L6:
        return new zzlr(this.zza, r18, this.zzc, this.zzd, this.zze, false, this.zzg, this.zzh, this.zzi);
    }
}
