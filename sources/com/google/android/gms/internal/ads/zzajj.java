package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
final class zzajj implements zzaji {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    private zzajj(long[] r1, long[] r2, long r3, long r5, int r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r5;
        this.zze = r7;
    }

    @Nullable
    public static zzajj zzb(long r19, long r21, zzaen r23, zzfu r24) {
        r24.zzL(10);
        int r4 = r24.zzg();
        if (r4 <= 0) goto L19;
        int r5 = r23.zzd;
        if (r5 < 32000) goto L8;
        int r6 = 1152;
    L9:
        long r7 = zzgd.zzt(r4, ((long) r6) * 1000000, r5, RoundingMode.FLOOR);
        int r8 = r24.zzq();
        int r9 = r24.zzq();
        int r10 = r24.zzq();
        r24.zzL(2);
        long r11 = r21 + ((long) r23.zzc);
        long[] r12 = new long[r8];
        long[] r13 = new long[r8];
        long r14 = r21;
        int r15 = 0;
    L10:
        if (r15 >= r8) goto L26;
        long r17 = r7;
        r12[r15] = (((long) r15) * r7) / ((long) r8);
        r13[r15] = Math.max(r14, r11);
        if (r10 != 1) goto L14;
        int r3 = r24.zzm();
    L25:
        r14 = r14 + (r3 * ((long) r9));
        r15 = r15 + 1;
        r7 = r17;
        goto L10
    L14:
        if (r10 != 2) goto L16;
        r3 = r24.zzq();
        goto L25
    L16:
        if (r10 != 3) goto L18;
        r3 = r24.zzo();
        goto L25
    L18:
        if (r10 != 4) goto L39;
        r3 = r24.zzp();
        goto L25
    L39:
        return null;
    L26:
        long r18 = r7;
        if (r19 == (-1)) goto L32;
        if (r19 == r14) goto L32;
        zzfk.zzf("VbriSeeker", "VBRI data size mismatch: " + r19 + ", " + r14);
    L32:
        return new zzajj(r12, r13, r18, r14, r23.zzf);
    L8:
        r6 = 576;
        goto L9
    L19:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final int zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaji
    public final long zze(long r4) {
        long[] r0 = this.zzb;
        return this.zza[zzgd.zzc(r0, r4, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r9) {
        long[] r0 = this.zza;
        int r2 = zzgd.zzc(r0, r9, true, true);
        zzaeu r3 = new zzaeu(r0[r2], this.zzb[r2]);
        if (r3.zzb >= r9) goto L10;
        long[] r10 = this.zza;
        if (r2 == (r10.length - 1)) goto L10;
        int r4 = r2 + 1;
        return new zzaer(r3, new zzaeu(r10[r4], this.zzb[r4]));
    L10:
        return new zzaer(r3, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
