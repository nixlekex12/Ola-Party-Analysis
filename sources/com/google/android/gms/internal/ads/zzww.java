package com.google.android.gms.internal.ads;

import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzww extends zzuo implements zzwn {
    private final zzha zza;
    private final zzst zzb;
    private final int zzc;
    private boolean zzd;
    private long zze;
    private boolean zzf;
    private boolean zzg;

    @Nullable
    private zzie zzh;

    @GuardedBy
    private zzbu zzi;
    private final zzwt zzj;
    private final zzzz zzk;

    /* synthetic */ zzww(zzbu r1, zzha r2, zzwt r3, zzst r4, zzzz r5, int r6, zzwv r7) {
        this.zzi = r1;
        this.zza = r2;
        this.zzj = r3;
        this.zzb = r4;
        this.zzk = r5;
        this.zzc = r6;
        this.zzd = true;
        this.zze = -9223372036854775807L;
    }

    private final void zzw() {
        long r8 = this.zze;
        boolean r11 = this.zzf;
        boolean r1 = this.zzg;
        zzbu r14 = zzJ();
        if (r1 == false) goto L5;
        zzbk r2 = r14.zzf;
    L6:
        zzxj r10 = new zzxj(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, r8, r8, 0, 0, r11, false, false, null, r14, r2);
        if (this.zzd == false) goto L9;
        zzdc r12 = new zzws(this, r10);
    L10:
        zzo(r12);
        return;
    L9:
        r12 = r10;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzG(zzvm r1) {
        ((zzwr) r1).zzN();
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final zzvm zzI(zzvo r17, zzzv r18, long r19) {
        zzhb r2 = this.zza.zza();
        zzie r0 = this.zzh;
        if (r0 == null) goto L5;
        r2.zzf(r0);
    L5:
        zzbn r1 = zzJ().zzd;
        r1.getClass();
        zzwt r3 = this.zzj;
        zzb();
        zzuq r4 = new zzuq(r3.zza);
        zzst r5 = this.zzb;
        zzso r6 = zzc(r17);
        zzzz r7 = this.zzk;
        zzvx r8 = zze(r17);
        int r11 = this.zzc;
        return new zzwr(r1.zzb, r2, r4, r5, r6, r7, r8, this, r18, null, r11, zzgd.zzr(-9223372036854775807L));
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final synchronized zzbu zzJ() {
        monitor-enter(this);
        zzbu r0 = this.zzi;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzwn
    public final void zza(long r4, boolean r6, boolean r7) {
        if (r4 != (-9223372036854775807L)) goto L6;
        r4 = this.zze;
    L6:
        if (this.zzd == false) goto L8;
    L14:
        this.zze = r4;
        this.zzf = r6;
        this.zzg = r7;
        this.zzd = false;
        zzw();
        return;
    L8:
        if (this.zze != r4) goto L14;
        if (this.zzf != r6) goto L14;
        if (this.zzg != r7) goto L14;
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    protected final void zzn(@Nullable zzie r1) {
        this.zzh = r1;
        Looper.myLooper().getClass();
        zzb();
        zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    protected final void zzq() {
    }

    @Override // com.google.android.gms.internal.ads.zzuo, com.google.android.gms.internal.ads.zzvq
    public final synchronized void zzt(zzbu r1) {
        monitor-enter(this);
        this.zzi = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzz() {
    }
}
