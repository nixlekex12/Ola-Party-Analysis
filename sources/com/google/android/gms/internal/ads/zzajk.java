package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzajk {
    public final zzaen zza;
    public final long zzb;
    public final long zzc;
    public final int zzd;
    public final int zze;

    @Nullable
    public final long[] zzf;

    private zzajk(zzaen r1, long r2, long r4, @Nullable long[] r6, int r7, int r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
        this.zzf = r6;
        this.zzd = r7;
        this.zze = r8;
    }

    public static zzajk zza(zzaen r14, zzfu r15) {
        int r0 = r15.zzg();
        if ((r0 & 1) == 0) goto L5;
        int r1 = r15.zzp();
    L7:
        if ((r0 & 2) == 0) goto L9;
        long r3 = r15.zzu();
    L10:
        long r9 = r3;
        if ((r0 & 4) != 4) goto L16;
        long[] r5 = new long[100];
        int r6 = 0;
    L13:
        if (r6 >= 100) goto L15;
        r5[r6] = r15.zzm();
        r6 = r6 + 1;
        goto L13
    L15:
        long[] r11 = r5;
    L18:
        if ((r0 & 8) == 0) goto L21;
        r15.zzL(4);
    L21:
        if (r15.zzb() < 24) goto L23;
        r15.zzL(21);
        int r16 = r15.zzo();
        int r13 = r16 & 4095;
        int r12 = r16 >> 12;
    L25:
        return new zzajk(r14, r1, r9, r11, r12, r13);
    L23:
        r12 = -1;
        r13 = -1;
        goto L25
    L16:
        r11 = null;
        goto L18
    L9:
        r3 = -1;
        goto L10
    L5:
        r1 = -1;
        goto L7
    }
}
