package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzdc {
    public static final zzdc zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzc = null;
    private static final String zzd = null;
    private static final String zze = null;

    static {
        zza = new zzcx();
        zzc = Integer.toString(0, 36);
        zzd = Integer.toString(1, 36);
        zze = Integer.toString(2, 36);
        zzb = new zzcw();
    }

    protected zzdc() {
    }

    public final boolean equals(@Nullable Object r11) {
        if (this != r11) goto L6;
        return true;
    L6:
        if ((r11 instanceof zzdc) == true) goto L8;
        return false;
    L8:
        zzdc r12 = (zzdc) r11;
        if (r12.zzc() == zzc()) goto L11;
    L38:
        return false;
    L11:
        if (r12.zzb() != zzb()) goto L38;
        zzdb r1 = new zzdb();
        zzcz r3 = new zzcz();
        zzdb r4 = new zzdb();
        zzcz r5 = new zzcz();
        int r6 = 0;
    L15:
        if (r6 >= zzc()) goto L20;
        if (zze(r6, r1, 0).equals(r12.zze(r6, r4, 0)) == false) goto L18;
        r6 = r6 + 1;
        goto L15
    L18:
        return false;
    L20:
        int r2 = 0;
    L22:
        if (r2 >= zzb()) goto L27;
        if (zzd(r2, r3, true).equals(r12.zzd(r2, r5, true)) == false) goto L25;
        r2 = r2 + 1;
        goto L22
    L25:
        return false;
    L27:
        int r7 = zzg(true);
        if (r7 == r12.zzg(true)) goto L30;
        return false;
    L30:
        int r8 = zzh(true);
        if (r8 != r12.zzh(true)) goto L38;
    L32:
        if (r7 == r8) goto L37;
        int r9 = zzj(r7, 0, true);
        if (r9 != r12.zzj(r7, 0, true)) goto L36;
        r7 = r9;
        goto L32
    L36:
        return false;
    L37:
        return true;
    }

    public final int hashCode() {
        zzdb r0 = new zzdb();
        zzcz r1 = new zzcz();
        int r2 = zzc() + 217;
        int r4 = 0;
    L3:
        int r3 = r2 * 31;
        if (r4 >= zzc()) goto L6;
        r2 = r3 + zze(r4, r0, 0).hashCode();
        r4 = r4 + 1;
        goto L3
    L6:
        int r5 = r3 + zzb();
        int r6 = 0;
    L8:
        if (r6 >= zzb()) goto L10;
        r5 = (r5 * 31) + zzd(r6, r1, true).hashCode();
        r6 = r6 + 1;
        goto L8
    L10:
        int r7 = zzg(true);
    L12:
        if (r7 == (-1)) goto L14;
        r5 = (r5 * 31) + r7;
        r7 = zzj(r7, 0, true);
        goto L12
    L14:
        return r5;
    }

    public abstract int zza(Object r1);

    public abstract int zzb();

    public abstract int zzc();

    public abstract zzcz zzd(int r1, zzcz r2, boolean r3);

    public abstract zzdb zze(int r1, zzdb r2, long r3);

    public abstract Object zzf(int r1);

    public int zzg(boolean r1) {
        if (zzo() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    public int zzh(boolean r2) {
        if (zzo() == false) goto L6;
        return -1;
    L6:
        return zzc() - 1;
    }

    public final int zzi(int r4, zzcz r5, zzdb r6, int r7, boolean r8) {
        int r9 = zzd(r4, r5, false).zzd;
        if (zze(r9, r6, 0).zzq != r4) goto L10;
        int r10 = zzj(r9, r7, r8);
        if (r10 != (-1)) goto L8;
        return -1;
    L8:
        return zze(r10, r6, 0).zzp;
    L10:
        return r4 + 1;
    }

    public int zzj(int r3, int r4, boolean r5) {
        if (r4 == 0) goto L16;
        if (r4 != 1) goto L6;
        return r3;
    L6:
        if (r4 != 2) goto L13;
        if (r3 != zzh(r5)) goto L11;
        return zzg(r5);
    L11:
        return r3 + 1;
    L13:
        throw new IllegalStateException();
    L16:
        if (r3 != zzh(r5)) goto L20;
        return -1;
    L20:
        return r3 + 1;
    }

    public int zzk(int r1, int r2, boolean r3) {
        if (r1 != zzg(false)) goto L6;
        return -1;
    L6:
        return r1 - 1;
    }

    public final Pair zzl(zzdb r9, zzcz r10, int r11, long r12) {
        Pair r13 = zzm(r9, r10, r11, r12, 0);
        r13.getClass();
        return r13;
    }

    @Nullable
    public final Pair zzm(zzdb r8, zzcz r9, int r10, long r11, long r13) {
        zzeq.zza(r10, 0, zzc());
        zze(r10, r8, r13);
        if (r11 != (-9223372036854775807L)) goto L5;
        long r12 = r8.zzn;
        r11 = 0;
    L5:
        int r14 = r8.zzp;
        zzd(r14, r9, false);
    L7:
        if (r14 >= r8.zzq) goto L13;
        long r4 = r9.zzf;
        if (r11 == 0) goto L13;
        int r5 = r14 + 1;
        long r6 = zzd(r5, r9, false).zzf;
        if (r11 < 0) goto L13;
        r14 = r5;
    L13:
        zzd(r14, r9, true);
        long r0 = r9.zzf;
        long r1 = r9.zze;
        if (r1 == (-9223372036854775807L)) goto L16;
        r11 = Math.min(r11, r1 - 1);
    L16:
        long r15 = Math.max(0, r11);
        Object r16 = r9.zzc;
        r16.getClass();
        return Pair.create(r16, Long.valueOf(r15));
    }

    public zzcz zzn(Object r2, zzcz r3) {
        return zzd(zza(r2), r3, true);
    }

    public final boolean zzo() {
        if (zzc() != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
