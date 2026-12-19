package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzxn implements zzvm, zzvl {
    private final zzvm zza;
    private final long zzb;
    private zzvl zzc;

    public zzxn(zzvm r1, long r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zza(long r4, zzmr r6) {
        long r0 = this.zzb;
        return this.zza.zza(r4 - r0, r6) + r0;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzb() {
        long r0 = this.zza.zzb();
        if (r0 != Long.MIN_VALUE) goto L6;
        return Long.MIN_VALUE;
    L6:
        return r0 + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzc() {
        long r0 = this.zza.zzc();
        if (r0 != Long.MIN_VALUE) goto L6;
        return Long.MIN_VALUE;
    L6:
        return r0 + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzd() {
        long r0 = this.zza.zzd();
        if (r0 != (-9223372036854775807L)) goto L6;
        return -9223372036854775807L;
    L6:
        return r0 + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zze(long r4) {
        long r0 = this.zzb;
        return this.zza.zze(r4 - r0) + r0;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzf(zzzg[] r13, boolean[] r14, zzxf[] r15, boolean[] r16, long r17) {
        zzxf[] r2 = new zzxf[r15.length];
        int r10 = 0;
        int r3 = 0;
    L3:
        zzxf r11 = null;
        if (r3 >= r15.length) goto L9;
        zzxm r4 = (zzxm) r15[r3];
        if (r4 == null) goto L8;
        r11 = r4.zzc();
    L8:
        r2[r3] = r11;
        r3 = r3 + 1;
        goto L3
    L9:
        long r5 = this.zza.zzf(r13, r14, r2, r16, r17 - this.zzb);
    L11:
        if (r10 >= r15.length) goto L22;
        zzxf r6 = r2[r10];
        if (r6 != null) goto L15;
        r15[r10] = null;
    L20:
        r10 = r10 + 1;
        goto L11
    L15:
        zzxf r7 = r15[r10];
        if (r7 != null) goto L18;
    L19:
        r15[r10] = new zzxm(r6, this.zzb);
        goto L20
    L18:
        if (((zzxm) r7).zzc() == r6) goto L20;
    L22:
        return r5 + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxg
    public final /* bridge */ /* synthetic */ void zzg(zzxh r1) {
        zzvm r2 = (zzvm) r1;
        zzvl r3 = this.zzc;
        r3.getClass();
        r3.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final zzxr zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzvl
    public final void zzi(zzvm r1) {
        zzvl r2 = this.zzc;
        r2.getClass();
        r2.zzi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzj(long r3, boolean r5) {
        long r0 = this.zzb;
        this.zza.zzj(r3 - r0, false);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzk() throws IOException {
        this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzl(zzvl r3, long r4) {
        this.zzc = r3;
        long r5 = r4 - this.zzb;
        this.zza.zzl(this, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final void zzm(long r4) {
        long r0 = this.zzb;
        this.zza.zzm(r4 - r0);
    }

    public final zzvm zzn() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzo(zzlo r5) {
        long r0 = r5.zza;
        long r2 = this.zzb;
        zzlm r6 = r5.zza();
        r6.zze(r0 - r2);
        zzlo r7 = r6.zzg();
        return this.zza.zzo(r7);
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzp() {
        return this.zza.zzp();
    }
}
