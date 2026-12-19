package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzus implements zzvm, zzvl {
    public final zzvm zza;
    long zzb;

    @Nullable
    private zzvl zzc;
    private zzur[] zzd;
    private long zze;

    public zzus(zzvm r1, boolean r2, long r3, long r5) {
        this.zza = r1;
        this.zzd = new zzur[0];
        this.zzb = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zza(long r12, zzmr r14) {
        if (r12 == 0) goto L15;
        long r2 = Math.max(0, Math.min(r14.zzf, r12));
        long r4 = r14.zzg;
        long r6 = this.zzb;
        if (r6 != Long.MIN_VALUE) goto L7;
        long r7 = Long.MAX_VALUE;
    L8:
        long r0 = Math.max(0, Math.min(r4, r7));
        if (r2 == r14.zzf) goto L11;
    L12:
        r14 = new zzmr(r2, r0);
    L14:
        return this.zza.zza(r12, r14);
    L11:
        if (r0 == r14.zzg) goto L14;
    L7:
        r7 = r6 - r12;
        goto L8
    L15:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzb() {
        long r0 = this.zza.zzb();
        if (r0 == Long.MIN_VALUE) goto L10;
        long r4 = this.zzb;
        if (r4 != Long.MIN_VALUE) goto L7;
    L9:
        return r0;
    L7:
        if (r0 < r4) goto L9;
    L10:
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzc() {
        long r0 = this.zza.zzc();
        if (r0 == Long.MIN_VALUE) goto L10;
        long r4 = this.zzb;
        if (r4 != Long.MIN_VALUE) goto L7;
    L9:
        return r0;
    L7:
        if (r0 < r4) goto L9;
    L10:
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzd() {
        if (zzq() == false) goto L8;
        long r3 = this.zze;
        this.zze = -9223372036854775807L;
        long r5 = zzd();
        if (r5 == (-9223372036854775807L)) goto L7;
        return r5;
    L7:
        return r3;
    L8:
        long r4 = this.zza.zzd();
        if (r4 != (-9223372036854775807L)) goto L11;
        return -9223372036854775807L;
    L11:
        boolean r2 = false;
        if (r4 < 0) goto L14;
        boolean r0 = true;
    L15:
        zzeq.zzf(r0);
        long r1 = this.zzb;
        if (r1 != Long.MIN_VALUE) goto L18;
    L19:
        r2 = true;
    L20:
        zzeq.zzf(r2);
        return r4;
    L18:
        if (r4 > r1) goto L20;
    L14:
        r0 = false;
        goto L15
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zze(long r8) {
        this.zze = -9223372036854775807L;
        zzur[] r0 = this.zzd;
        int r1 = r0.length;
        boolean r2 = false;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L8;
        zzur r4 = r0[r3];
        if (r4 == null) goto L7;
        r4.zzc();
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        long r5 = this.zza.zze(r8);
        if (r5 != r8) goto L11;
    L16:
        r2 = true;
    L17:
        zzeq.zzf(r2);
        return r5;
    L11:
        if (r5 < 0) goto L17;
        long r9 = this.zzb;
        if (r9 == Long.MIN_VALUE) goto L16;
        if (r5 > r9) goto L17;
        goto L16
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzf(zzzg[] r15, boolean[] r16, zzxf[] r17, boolean[] r18, long r19) {
        int r2 = r17.length;
        this.zzd = new zzur[r2];
        zzxf[] r3 = new zzxf[r2];
        int r4 = 0;
        int r5 = 0;
    L3:
        zzxf r11 = null;
        if (r5 >= r17.length) goto L9;
        zzur[] r6 = this.zzd;
        zzur r7 = (zzur) r17[r5];
        r6[r5] = r7;
        if (r7 == null) goto L8;
        r11 = r7.zza;
    L8:
        r3[r5] = r11;
        r5 = r5 + 1;
        goto L3
    L9:
        long r8 = this.zza.zzf(r15, r16, r3, r18, r19);
        if (zzq() == true) goto L12;
    L14:
        long r9 = r19;
    L15:
        this.zze = -9223372036854775807L;
        boolean r10 = true;
        if (r8 != r9) goto L18;
    L25:
        zzeq.zzf(r10);
    L27:
        if (r4 >= r17.length) goto L37;
        zzxf r12 = r3[r4];
        if (r12 != null) goto L31;
        this.zzd[r4] = null;
    L36:
        r17[r4] = this.zzd[r4];
        r4 = r4 + 1;
        goto L27
    L31:
        zzur[] r13 = this.zzd;
        zzur r14 = r13[r4];
        if (r14 != null) goto L34;
    L35:
        r13[r4] = new zzur(this, r12);
        goto L36
    L34:
        if (r14.zza == r12) goto L36;
    L37:
        return r8;
    L18:
        if (r8 < 0) goto L24;
        long r20 = this.zzb;
        if (r20 == Long.MIN_VALUE) goto L25;
        if (r8 <= r20) goto L25;
    L24:
        r10 = false;
        goto L25
    L12:
        if (r19 != 0) goto L14;
        r9 = 0;
        goto L15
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
    public final void zzj(long r2, boolean r4) {
        this.zza.zzj(r2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzk() throws IOException {
        this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzl(zzvl r1, long r2) {
        this.zzc = r1;
        this.zza.zzl(this, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final void zzm(long r2) {
        this.zza.zzm(r2);
    }

    public final void zzn(long r1, long r3) {
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzo(zzlo r2) {
        return this.zza.zzo(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzp() {
        return this.zza.zzp();
    }

    final boolean zzq() {
        if (this.zze == (-9223372036854775807L)) goto L6;
        return true;
    L6:
        return false;
    }
}
