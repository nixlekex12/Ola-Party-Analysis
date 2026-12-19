package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvg implements zzvm, zzvl {
    public final zzvo zza;
    private final long zzb;
    private zzvq zzc;
    private zzvm zzd;

    @Nullable
    private zzvl zze;
    private long zzf;
    private final zzzv zzg;

    public zzvg(zzvo r1, zzzv r2, long r3) {
        this.zza = r1;
        this.zzg = r2;
        this.zzb = r3;
        this.zzf = -9223372036854775807L;
    }

    private final long zzv(long r6) {
        long r0 = this.zzf;
        if (r0 == (-9223372036854775807L)) goto L5;
        return r0;
    L5:
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zza(long r3, zzmr r5) {
        zzvm r0 = this.zzd;
        int r1 = zzgd.zza;
        return r0.zza(r3, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzb() {
        zzvm r0 = this.zzd;
        int r1 = zzgd.zza;
        return r0.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzc() {
        zzvm r0 = this.zzd;
        int r1 = zzgd.zza;
        return r0.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzd() {
        zzvm r0 = this.zzd;
        int r1 = zzgd.zza;
        return r0.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zze(long r3) {
        zzvm r0 = this.zzd;
        int r1 = zzgd.zza;
        return r0.zze(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzf(zzzg[] r16, boolean[] r17, zzxf[] r18, boolean[] r19, long r20) {
        long r1 = this.zzf;
        if (r1 != (-9223372036854775807L)) goto L5;
    L7:
        long r13 = r20;
    L8:
        this.zzf = -9223372036854775807L;
        zzvm r8 = this.zzd;
        int r2 = zzgd.zza;
        return r8.zzf(r16, r17, r18, r19, r13);
    L5:
        if (r20 != this.zzb) goto L7;
        r13 = r1;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzxg
    public final /* bridge */ /* synthetic */ void zzg(zzxh r2) {
        zzvm r3 = (zzvm) r2;
        zzvl r4 = this.zze;
        int r0 = zzgd.zza;
        r4.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final zzxr zzh() {
        zzvm r0 = this.zzd;
        int r1 = zzgd.zza;
        return r0.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzvl
    public final void zzi(zzvm r2) {
        zzvl r3 = this.zze;
        int r0 = zzgd.zza;
        r3.zzi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzj(long r2, boolean r4) {
        zzvm r5 = this.zzd;
        int r0 = zzgd.zza;
        r5.zzj(r2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzk() throws IOException {
        zzvm r0 = this.zzd;     // Catch: IOException -> L10
        if (r0 == null) goto L6;
        r0.zzk();     // Catch: IOException -> L10
        return;
    L6:
        zzvq r1 = this.zzc;     // Catch: IOException -> L10
        if (r1 == null) goto L13;
        r1.zzz();     // Catch: IOException -> L10
        return;
    L13:
        return;
    L10:
        e = move-exception;
        throw e;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzl(zzvl r1, long r2) {
        this.zze = r1;
        zzvm r3 = this.zzd;
        if (r3 == null) goto L6;
        r3.zzl(this, zzv(this.zzb));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final void zzm(long r3) {
        zzvm r0 = this.zzd;
        int r1 = zzgd.zza;
        r0.zzm(r3);
    }

    public final long zzn() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzo(zzlo r2) {
        zzvm r0 = this.zzd;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zzo(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzp() {
        zzvm r0 = this.zzd;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zzp() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final long zzq() {
        return this.zzb;
    }

    public final void zzr(zzvo r5) {
        long r0 = zzv(this.zzb);
        zzvq r2 = this.zzc;
        r2.getClass();
        zzvm r6 = r2.zzI(r5, this.zzg, r0);
        this.zzd = r6;
        if (this.zze == null) goto L6;
        r6.zzl(this, r0);
        return;
    }

    public final void zzs(long r1) {
        this.zzf = r1;
    }

    public final void zzt() {
        zzvm r0 = this.zzd;
        if (r0 == null) goto L6;
        zzvq r1 = this.zzc;
        r1.getClass();
        r1.zzG(r0);
        return;
    }

    public final void zzu(zzvq r2) {
        if (this.zzc != null) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        this.zzc = r2;
        return;
    L5:
        r0 = false;
        goto L6
    }
}
