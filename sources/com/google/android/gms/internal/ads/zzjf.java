package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzjf implements zzlp {
    private final zzmu zza;
    private final zzje zzb;

    @Nullable
    private zzmn zzc;

    @Nullable
    private zzlp zzd;
    private boolean zze;
    private boolean zzf;

    public zzjf(zzje r1, zzer r2) {
        this.zzb = r1;
        this.zza = new zzmu(r2);
        this.zze = true;
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final long zza() {
        throw null;
    }

    public final long zzb(boolean r6) {
        zzmn r0 = this.zzc;
        if (r0 != null) goto L5;
    L26:
        this.zze = true;
        if (this.zzf == false) goto L30;
        this.zza.zzd();
    L30:
        if (this.zze == true) goto L34;
        zzlp r7 = this.zzd;
        r7.getClass();
        return r7.zza();
    L34:
        return this.zza.zza();
    L5:
        if (r0.zzW() == true) goto L26;
        if (r6 == false) goto L10;
        if (this.zzc.zzcU() != 2) goto L26;
    L10:
        if (this.zzc.zzX() == true) goto L15;
        if (r6 == true) goto L26;
        if (this.zzc.zzQ() == true) goto L26;
    L15:
        zzlp r8 = this.zzd;
        r8.getClass();
        long r1 = r8.zza();
        if (this.zze == true) goto L18;
    L23:
        this.zza.zzb(r1);
        zzcl r9 = r8.zzc();
        if (r9.equals(this.zza.zzc()) == true) goto L30;
        this.zza.zzg(r9);
        this.zzb.zza(r9);
        goto L30
    L18:
        if (r1 >= this.zza.zza()) goto L20;
        this.zza.zze();
        goto L30
    L20:
        this.zze = false;
        if (this.zzf == false) goto L23;
        this.zza.zzd();
        goto L23
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final zzcl zzc() {
        zzlp r0 = this.zzd;
        if (r0 == null) goto L6;
        return r0.zzc();
    L6:
        return this.zza.zzc();
    }

    public final void zzd(zzmn r2) {
        if (r2 != this.zzc) goto L6;
        this.zzd = null;
        this.zzc = null;
        this.zze = true;
        return;
    }

    public final void zze(zzmn r3) throws zzjh {
        zzlp r0 = r3.zzk();
        if (r0 == null) goto L11;
        zzlp r1 = this.zzd;
        if (r0 == r1) goto L12;
        if (r1 != null) goto L10;
        this.zzd = r0;
        this.zzc = r3;
        r0.zzg(this.zza.zzc());
        return;
    L10:
        throw zzjh.zzd(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
    L12:
        return;
    }

    public final void zzf(long r2) {
        this.zza.zzb(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final void zzg(zzcl r2) {
        zzlp r0 = this.zzd;
        if (r0 == null) goto L5;
        r0.zzg(r2);
        r2 = this.zzd.zzc();
    L5:
        this.zza.zzg(r2);
    }

    public final void zzh() {
        this.zzf = true;
        this.zza.zzd();
    }

    public final void zzi() {
        this.zzf = false;
        this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final boolean zzj() {
        if (this.zze == false) goto L6;
        return false;
    L6:
        zzlp r0 = this.zzd;
        r0.getClass();
        return r0.zzj();
    }
}
