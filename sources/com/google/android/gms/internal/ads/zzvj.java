package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvj extends zzxt {
    private final boolean zzb;
    private final zzdb zzc;
    private final zzcz zzd;
    private zzvh zze;

    @Nullable
    private zzvg zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zzvj(zzvq r1, boolean r2) {
        super(r1);
        if (r2 == false) goto L5;
        r1.zzv();
        boolean r3 = true;
    L6:
        this.zzb = r3;
        this.zzc = new zzdb();
        this.zzd = new zzcz();
        r1.zzM();
        this.zze = zzvh.zzq(r1.zzJ());
        return;
    L5:
        r3 = false;
        goto L6
    }

    private final Object zzK(Object r2) {
        if (zzvh.zzs(this.zze) != null) goto L5;
        return r2;
    L5:
        if (r2.equals(zzvh.zzd) == true) goto L7;
        return r2;
    L7:
        return zzvh.zzs(this.zze);
    }

    @RequiresNonNull
    private final void zzL(long r7) {
        zzvg r0 = this.zzf;
        int r1 = this.zze.zza(r0.zza.zza);
        if (r1 != (-1)) goto L5;
        return;
    L5:
        zzvh r2 = this.zze;
        zzcz r3 = this.zzd;
        r2.zzd(r1, r3, false);
        long r4 = r3.zze;
        if (r4 != (-9223372036854775807L)) goto L8;
    L10:
        r0.zzs(r7);
        return;
    L8:
        if (r7 < r4) goto L10;
        r7 = Math.max(0, r4 - 1);
        goto L10
    }

    public final zzdc zzC() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    @Nullable
    protected final zzvo zzD(zzvo r3) {
        Object r0 = zzvh.zzs(this.zze);
        Object r1 = r3.zza;
        if (r0 == null) goto L8;
        if (zzvh.zzs(this.zze).equals(r1) == false) goto L8;
        r1 = zzvh.zzd;
    L8:
        return r3.zza(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    protected final void zzE(zzdc r15) {
        zzvo r1 = null;
        if (this.zzh == false) goto L8;
        this.zze = this.zze.zzp(r15);
        zzvg r16 = this.zzf;
        if (r16 == null) goto L27;
        zzL(r16.zzn());
    L27:
        this.zzi = true;
        this.zzh = true;
        zzo(this.zze);
        if (r1 == null) goto L31;
        zzvg r17 = this.zzf;
        r17.getClass();
        r17.zzr(r1);
        return;
    L31:
        return;
    L8:
        if (r15.zzo() == true) goto L10;
        r15.zze(0, this.zzc, 0);
        Object r0 = this.zzc.zzc;
        zzvg r5 = this.zzf;
        if (r5 == null) goto L19;
        long r6 = r5.zzq();
        this.zze.zzn(r5.zza.zza, this.zzd);
        this.zze.zze(0, this.zzc, 0);
        if (r6 == 0) goto L19;
        long r12 = r6;
    L20:
        Pair r2 = r15.zzl(this.zzc, this.zzd, 0, r12);
        Object r3 = r2.first;
        long r4 = ((Long) r2.second).longValue();
        if (this.zzi == false) goto L23;
        zzvh r18 = this.zze.zzp(r15);
    L24:
        this.zze = r18;
        zzvg r19 = this.zzf;
        if (r19 == null) goto L27;
        zzL(r4);
        zzvo r110 = r19.zza;
        r1 = r110.zza(zzK(r110.zza));
        goto L27
    L23:
        r18 = zzvh.zzr(r15, r0, r3);
    L19:
        r12 = 0;
        goto L20
    L10:
        if (this.zzi == false) goto L12;
        zzvh r111 = this.zze.zzp(r15);
    L13:
        this.zze = r111;
        goto L27
    L12:
        r111 = zzvh.zzr(r15, zzdb.zza, zzvh.zzd);
        goto L13
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void zzF() {
        if (this.zzb == true) goto L6;
        this.zzg = true;
        zzB(null, this.zza);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzxt, com.google.android.gms.internal.ads.zzvq
    public final void zzG(zzvm r2) {
        ((zzvg) r2).zzt();
        if (r2 != this.zzf) goto L6;
        this.zzf = null;
        return;
    }

    public final zzvg zzH(zzvo r2, zzzv r3, long r4) {
        zzvg r0 = new zzvg(r2, r3, r4);
        r0.zzu(this.zza);
        if (this.zzh == false) goto L5;
        r0.zzr(r2.zza(zzK(r2.zza)));
    L8:
        return r0;
    L5:
        this.zzf = r0;
        if (this.zzg == true) goto L8;
        this.zzg = true;
        zzB(null, this.zza);
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzxt, com.google.android.gms.internal.ads.zzvq
    public final /* bridge */ /* synthetic */ zzvm zzI(zzvo r1, zzzv r2, long r3) {
        return zzH(r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzuw, com.google.android.gms.internal.ads.zzuo
    public final void zzq() {
        this.zzh = false;
        this.zzg = false;
        super.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzuo, com.google.android.gms.internal.ads.zzvq
    public final void zzt(zzbu r4) {
        if (this.zzi == false) goto L5;
        zzvh r0 = this.zze.zzp(new zzxo(this.zze.zzc, r4));
    L6:
        this.zze = r0;
        this.zza.zzt(r4);
        return;
    L5:
        r0 = zzvh.zzq(r4);
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzuw, com.google.android.gms.internal.ads.zzvq
    public final void zzz() {
    }
}
