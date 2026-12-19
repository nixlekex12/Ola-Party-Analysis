package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzapg {
    private final zzgb zza;
    private final zzfu zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private long zzf;
    private long zzg;
    private long zzh;

    zzapg(int r3) {
        this.zza = new zzgb(0);
        this.zzf = -9223372036854775807L;
        this.zzg = -9223372036854775807L;
        this.zzh = -9223372036854775807L;
        this.zzb = new zzfu();
    }

    private final int zze(zzadv r4) {
        byte[] r0 = zzgd.zzf;
        int r1 = r0.length;
        this.zzb.zzI(r0, 0);
        this.zzc = true;
        r4.zzj();
        return 0;
    }

    public final int zza(zzadv r12, zzaeq r13, int r14) throws IOException {
        if (r14 > 0) goto L6;
        zze(r12);
        return 0;
    L6:
        long r5 = -9223372036854775807L;
        if (this.zze == true) goto L32;
        long r8 = r12.zzd();
        int r1 = (int) Math.min(112800, r8);
        long r9 = r8 - ((long) r1);
        if (r12.zzf() == r9) goto L11;
    L10:
        r13.zza = r9;
        return 1;
    L11:
        this.zzb.zzH(r1);
        r12.zzj();
        ((zzadi) r12).zzm(this.zzb.zzM(), 0, r1, false);
        zzfu r15 = this.zzb;
        int r16 = r15.zzd();
        int r2 = r15.zze();
        int r3 = r2 - 188;
    L12:
        if (r3 < r16) goto L30;
        byte[] r4 = r15.zzM();
        int r10 = -4;
        int r11 = 0;
    L15:
        if (r10 > 4) goto L29;
        int r17 = (r10 * 188) + r3;
        if (r17 < r16) goto L27;
        if (r17 >= r2) goto L27;
        if (r4[r17] != 71) goto L27;
        r11 = r11 + 1;
        if (r11 != 5) goto L28;
        long r18 = zzapq.zzb(r15, r3, r14);
        if (r18 == (-9223372036854775807L)) goto L29;
        r5 = r18;
    L28:
        r10 = r10 + 1;
    L27:
        r11 = 0;
    L29:
        r3 = r3 - 1;
    L30:
        this.zzg = r5;
        this.zze = true;
        return 0;
    L32:
        if (this.zzg != (-9223372036854775807L)) goto L36;
        zze(r12);
        return 0;
    L36:
        if (this.zzd == true) goto L51;
        int r6 = (int) Math.min(112800, r12.zzd());
        r9 = 0;
        if (r12.zzf() != 0) goto L10;
        this.zzb.zzH(r6);
        r12.zzj();
        ((zzadi) r12).zzm(this.zzb.zzM(), 0, r6, false);
        zzfu r19 = this.zzb;
        int r110 = r19.zzd();
        int r7 = r19.zze();
    L41:
        if (r110 >= r7) goto L49;
        if (r19.zzM()[r110] != 71) goto L48;
        long r20 = zzapq.zzb(r19, r110, r14);
        if (r20 == (-9223372036854775807L)) goto L48;
        r5 = r20;
    L48:
        r110 = r110 + 1;
    L49:
        this.zzf = r5;
        this.zzd = true;
        return 0;
    L51:
        long r111 = this.zzf;
        if (r111 != (-9223372036854775807L)) goto L55;
        zze(r12);
        return 0;
    L55:
        zzgb r21 = this.zza;
        this.zzh = r21.zzc(this.zzg) - r21.zzb(r111);
        zze(r12);
        return 0;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzgb zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }
}
