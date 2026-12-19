package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzmt extends zzm implements zzjr {
    private final zzkw zzb;
    private final zzeu zzc;

    zzmt(zzjq r3) {
        zzeu r0 = new zzeu(zzer.zza);
        this.zzc = r0;
        this.zzb = new zzkw(r3, this);     // Catch: Throwable -> L6
        r0.zze();
        return;
    L6:
        th = move-exception;
        this.zzc.zze();
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzA(zzna r2) {
        this.zzc.zzb();
        this.zzb.zzA(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzB(zzvq r2) {
        this.zzc.zzb();
        this.zzb.zzB(r2);
    }

    @Nullable
    public final zzjh zzC() {
        this.zzc.zzb();
        return this.zzb.zzE();
    }

    @Override // com.google.android.gms.internal.ads.zzm
    @VisibleForTesting
    public final void zza(int r7, long r8, int r10, boolean r11) {
        this.zzc.zzb();
        this.zzb.zza(r7, r8, 5, false);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzb() {
        this.zzc.zzb();
        return this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzc() {
        this.zzc.zzb();
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzd() {
        this.zzc.zzb();
        return this.zzb.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zze() {
        this.zzc.zzb();
        return this.zzb.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzf() {
        this.zzc.zzb();
        return this.zzb.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzg() {
        this.zzc.zzb();
        return this.zzb.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final int zzh() {
        this.zzc.zzb();
        this.zzb.zzh();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzi() {
        this.zzc.zzb();
        return this.zzb.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzj() {
        this.zzc.zzb();
        return this.zzb.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzk() {
        this.zzc.zzb();
        return this.zzb.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzl() {
        this.zzc.zzb();
        return this.zzb.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final long zzm() {
        this.zzc.zzb();
        return this.zzb.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final zzdc zzn() {
        this.zzc.zzb();
        return this.zzb.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final zzdp zzo() {
        this.zzc.zzb();
        return this.zzb.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzp() {
        this.zzc.zzb();
        this.zzb.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzq() {
        this.zzc.zzb();
        this.zzb.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzr(boolean r2) {
        this.zzc.zzb();
        this.zzb.zzr(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzs(@Nullable Surface r2) {
        this.zzc.zzb();
        this.zzb.zzs(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzt(float r2) {
        this.zzc.zzb();
        this.zzb.zzt(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final void zzu() {
        this.zzc.zzb();
        this.zzb.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzv() {
        this.zzc.zzb();
        return this.zzb.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzw() {
        this.zzc.zzb();
        this.zzb.zzw();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzct
    public final boolean zzx() {
        this.zzc.zzb();
        return this.zzb.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final int zzy() {
        this.zzc.zzb();
        this.zzb.zzy();
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzjr
    public final void zzz(zzna r2) {
        this.zzc.zzb();
        this.zzb.zzz(r2);
    }
}
