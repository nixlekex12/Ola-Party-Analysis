package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaek {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final float zzh;

    @Nullable
    public final String zzi;

    private zzaek(List r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, float r10, @Nullable String r11) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
    }

    public static zzaek zza(zzfu r32) throws zzch {
        r32.zzL(21);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r1 = r32.zzm() & 3;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r2 = r32.zzm();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r3 = r32.zzd();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L5:
        if (r5 >= r2) goto L10;
        r32.zzL(1);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r7 = r32.zzq();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r8 = 0;
    L7:
        if (r8 >= r7) goto L9;
        int r9 = r32.zzq();     // Catch: ArrayIndexOutOfBoundsException -> L26
        r6 = r6 + (r9 + 4);     // Catch: ArrayIndexOutOfBoundsException -> L26
        r32.zzL(r9);     // Catch: ArrayIndexOutOfBoundsException -> L26
        r8 = r8 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        goto L7
    L9:
        r5 = r5 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        goto L5
    L10:
        r32.zzK(r3);     // Catch: ArrayIndexOutOfBoundsException -> L26
        byte[] r10 = new byte[r6];     // Catch: ArrayIndexOutOfBoundsException -> L26
        String r21 = null;
        int r11 = 0;
        int r12 = 0;
        int r13 = -1;
        int r14 = -1;
        int r15 = -1;
        int r16 = -1;
        int r17 = -1;
        int r18 = -1;
        int r19 = -1;
        float r20 = 1.0f;
    L11:
        if (r11 >= r2) goto L21;
        int r22 = r32.zzm() & 63;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r110 = r32.zzq();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r111 = 0;
    L13:
        if (r111 >= r110) goto L20;
        int r112 = r32.zzq();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r23 = r2;
        System.arraycopy(zzgr.zza, r4, r10, r12, 4);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r24 = r12 + 4;     // Catch: ArrayIndexOutOfBoundsException -> L26
        System.arraycopy(r32.zzM(), r32.zzd(), r10, r24, r112);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r25 = r24 + r112;     // Catch: ArrayIndexOutOfBoundsException -> L26
        if (r22 != 33) goto L19;
        if (r111 != 0) goto L19;
        zzgo r26 = zzgr.zzc(r10, r24 + 2, r25);     // Catch: ArrayIndexOutOfBoundsException -> L26
        r13 = r26.zzi;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r14 = r26.zzj;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r15 = r26.zze + 8;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r16 = r26.zzf + 8;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r27 = r26.zzl;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r113 = r26.zzm;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r28 = r26.zzn;     // Catch: ArrayIndexOutOfBoundsException -> L26
        float r29 = r26.zzk;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r21 = zzes.zzb(r26.zza, r26.zzb, r26.zzc, r26.zzd, r26.zzg, r26.zzh);     // Catch: ArrayIndexOutOfBoundsException -> L26
        r20 = r29;
        r17 = r27;
        r19 = r28;
        r18 = r113;
        r111 = 0;
    L19:
        r32.zzL(r112);     // Catch: ArrayIndexOutOfBoundsException -> L26
        r111 = r111 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r2 = r23;
        r12 = r25;
        r22 = r22;
        r110 = r110;
        r4 = 0;
        goto L13
    L20:
        r11 = r11 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r4 = 0;
        goto L11
    L21:
        if (r6 != 0) goto L23;
        List r0 = Collections.emptyList();     // Catch: ArrayIndexOutOfBoundsException -> L26
    L24:
        return new zzaek(r0, r1 + 1, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L23:
        r0 = Collections.singletonList(r10);     // Catch: ArrayIndexOutOfBoundsException -> L26
    L26:
        e = move-exception;
        throw zzch.zza("Error parsing HEVC config", e);
    }
}
