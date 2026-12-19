package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacx {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final float zzj;

    @Nullable
    public final String zzk;

    private zzacx(List r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, float r10, @Nullable String r11) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
    }

    public static zzacx zza(zzfu r14) throws zzch {
        r14.zzL(4);     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r4 = (r14.zzm() & 3) + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        if (r4 == 3) goto L18;
        ArrayList r3 = new ArrayList();     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r0 = r14.zzm() & 31;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L8;
        r3.add(zzb(r14));     // Catch: ArrayIndexOutOfBoundsException -> L19
        r2 = r2 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        goto L6
    L8:
        int r5 = r14.zzm();     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L12;
        r3.add(zzb(r14));     // Catch: ArrayIndexOutOfBoundsException -> L19
        r6 = r6 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        goto L9
    L12:
        if (r0 <= 0) goto L14;
        int r1 = r4 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        zzgq r15 = zzgr.zze((byte[]) r3.get(0), r1, ((byte[]) r3.get(0)).length);     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r7 = r15.zze;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r8 = r15.zzf;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r9 = r15.zzh + 8;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r10 = r15.zzi + 8;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r11 = r15.zzj;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r12 = r15.zzk;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r13 = r15.zzl;     // Catch: ArrayIndexOutOfBoundsException -> L19
        float r16 = r15.zzg;     // Catch: ArrayIndexOutOfBoundsException -> L19
        String r17 = zzes.zza(r15.zza, r15.zzb, r15.zzc);     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r18 = r12;
        int r19 = r13;
        float r110 = r16;
        int r20 = r9;
        int r21 = r10;
        int r22 = r11;
        int r23 = r7;
        int r24 = r8;
    L16:
        return new zzacx(r3, r4, r23, r24, r20, r21, r22, r18, r19, r110, r17);
    L14:
        r17 = null;
        r23 = -1;
        r24 = -1;
        r20 = -1;
        r21 = -1;
        r22 = -1;
        r18 = -1;
        r19 = -1;
        r110 = 1.0f;
        goto L16
    L18:
        throw new IllegalStateException();     // Catch: ArrayIndexOutOfBoundsException -> L19
    L19:
        e = move-exception;
        throw zzch.zza("Error parsing AVC config", e);
    }

    private static byte[] zzb(zzfu r2) {
        int r0 = r2.zzq();
        int r1 = r2.zzd();
        r2.zzL(r0);
        return zzes.zzc(r2.zzM(), r1, r0);
    }
}
