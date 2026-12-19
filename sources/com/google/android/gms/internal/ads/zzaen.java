package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaen {
    public int zza;

    @Nullable
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public zzaen() {
    }

    public final boolean zza(int r10) {
        if (zzaeo.zzd(r10) == false) goto L48;
        int r0 = (r10 >>> 19) & 3;
        if (r0 == 1) goto L42;
        int r3 = (r10 >>> 17) & 3;
        if (r3 == 0) goto L44;
        int r4 = (r10 >>> 12) & 15;
        if (r4 == 0) goto L45;
        if (r4 == 15) goto L46;
        int r5 = (r10 >>> 10) & 3;
        if (r5 == 3) goto L47;
        int r6 = r4 - 1;
        this.zza = r0;
        this.zzb = zzaeo.zzk()[3 - r3];
        int r7 = zzaeo.zzj()[r5];
        this.zzd = r7;
        int r8 = 2;
        if (r0 != 2) goto L18;
        r7 = r7 / 2;
    L17:
        this.zzd = r7;
    L20:
        int r9 = (r10 >>> 9) & 1;
        this.zzg = zzaeo.zza(r0, r3);
        if (r3 != 3) goto L27;
        if (r0 != 3) goto L24;
        int r1 = zzaeo.zze()[r6];
    L25:
        this.zzf = r1;
        int r2 = (((r1 * 12) / r7) + r9) * 4;
    L26:
        this.zzc = r2;
    L38:
        if (((r10 >> 6) & 3) != 3) goto L40;
        r8 = 1;
    L40:
        this.zze = r8;
        return true;
    L24:
        r1 = zzaeo.zzi()[r6];
        goto L25
    L27:
        int r11 = 144;
        if (r0 != 3) goto L33;
        if (r3 != 2) goto L31;
        int r12 = zzaeo.zzf()[r6];
    L32:
        this.zzf = r12;
        r2 = ((r12 * 144) / r7) + r9;
        goto L26
    L31:
        r12 = zzaeo.zzg()[r6];
        goto L32
    L33:
        int r13 = zzaeo.zzh()[r6];
        this.zzf = r13;
        if (r3 != 1) goto L36;
        r11 = 72;
    L36:
        this.zzc = ((r11 * r13) / r7) + r9;
        goto L38
    L18:
        if (r0 != 0) goto L20;
        r7 = r7 / 4;
        goto L17
    L47:
        return false;
    L46:
        return false;
    L45:
        return false;
    L44:
        return false;
    L42:
        return false;
    L48:
        return false;
    }
}
