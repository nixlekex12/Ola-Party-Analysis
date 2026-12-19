package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzaox {
    private final zzgb zza;
    private final zzfu zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private long zzf;
    private long zzg;
    private long zzh;

    zzaox() {
        this.zza = new zzgb(0);
        this.zzf = -9223372036854775807L;
        this.zzg = -9223372036854775807L;
        this.zzh = -9223372036854775807L;
        this.zzb = new zzfu();
    }

    public static long zzc(zzfu r20) {
        int r1 = r20.zzd();
        if (r20.zzb() < 9) goto L23;
        byte[] r2 = new byte[9];
        r20.zzG(r2, 0, 9);
        r20.zzK(r1);
        byte r0 = r2[0];
        if ((r0 & 196) != 68) goto L17;
        byte r3 = r2[2];
        if ((r3 & 4) != 4) goto L19;
        byte r4 = r2[4];
        if ((r4 & 4) == 4) goto L12;
        return -9223372036854775807L;
    L12:
        if ((r2[5] & 1) == 1) goto L14;
        return -9223372036854775807L;
    L14:
        if ((r2[8] & 3) != 3) goto L22;
        long r8 = r0;
        long r5 = r2[1];
        long r6 = r3;
        long r12 = (248 & r6) >> 3;
        long r7 = (r5 & 255) << 20;
        long r9 = (r6 & 3) << 13;
        long r10 = r9 | ((r7 | (((r8 & 3) << 28) | (((r8 & 56) >> 3) << 30))) | (r12 << 15));
        return (r10 | ((r2[3] & 255) << 5)) | ((((long) r4) & 248) >> 3);
    L22:
        return -9223372036854775807L;
    L19:
        return -9223372036854775807L;
    L17:
        return -9223372036854775807L;
    L23:
        return -9223372036854775807L;
    }

    private final int zzf(zzadv r4) {
        byte[] r0 = zzgd.zzf;
        int r1 = r0.length;
        this.zzb.zzI(r0, 0);
        this.zzc = true;
        r4.zzj();
        return 0;
    }

    private static final int zzg(byte[] r3, int r4) {
        int r0 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r1 = r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return (r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((r0 << 24) | (r1 << 16)) | (r2 << 8));
    }

    public final int zza(zzadv r12, zzaeq r13) throws IOException {
        long r5 = -9223372036854775807L;
        if (this.zze == true) goto L18;
        long r8 = r12.zzd();
        int r0 = (int) Math.min(20000, r8);
        long r9 = r8 - ((long) r0);
        if (r12.zzf() == r9) goto L7;
    L6:
        r13.zza = r9;
        return 1;
    L7:
        this.zzb.zzH(r0);
        r12.zzj();
        ((zzadi) r12).zzm(this.zzb.zzM(), 0, r0, false);
        zzfu r14 = this.zzb;
        int r15 = r14.zzd();
        int r1 = r14.zze() - 4;
    L8:
        if (r1 < r15) goto L15;
        if (zzg(r14.zzM(), r1) != 442) goto L14;
        r14.zzK(r1 + 4);
        long r2 = zzc(r14);
        if (r2 == (-9223372036854775807L)) goto L14;
        r5 = r2;
    L14:
        r1 = r1 - 1;
    L15:
        this.zzg = r5;
        this.zze = true;
    L16:
        return 0;
    L18:
        if (this.zzg != (-9223372036854775807L)) goto L22;
        zzf(r12);
        return 0;
    L22:
        if (this.zzd == true) goto L37;
        int r3 = (int) Math.min(20000, r12.zzd());
        r9 = 0;
        if (r12.zzf() != 0) goto L6;
        this.zzb.zzH(r3);
        r12.zzj();
        ((zzadi) r12).zzm(this.zzb.zzM(), 0, r3, false);
        zzfu r16 = this.zzb;
        int r17 = r16.zzd();
        int r4 = r16.zze();
    L28:
        if (r17 >= (r4 - 3)) goto L35;
        if (zzg(r16.zzM(), r17) != 442) goto L34;
        r16.zzK(r17 + 4);
        long r6 = zzc(r16);
        if (r6 == (-9223372036854775807L)) goto L34;
        r5 = r6;
    L34:
        r17 = r17 + 1;
    L35:
        this.zzf = r5;
        this.zzd = true;
        goto L16
    L37:
        long r7 = this.zzf;
        if (r7 != (-9223372036854775807L)) goto L41;
        zzf(r12);
        return 0;
    L41:
        zzgb r18 = this.zza;
        this.zzh = r18.zzc(this.zzg) - r18.zzb(r7);
        zzf(r12);
        return 0;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzgb zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return this.zzc;
    }
}
