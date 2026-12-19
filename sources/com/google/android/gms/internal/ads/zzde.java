package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzde {

    @Deprecated
    public static final zzn zza = null;
    private static final String zze = null;
    private static final String zzf = null;
    public final int zzb;
    public final String zzc;
    public final int zzd;
    private final zzan[] zzg;
    private int zzh;

    static {
        zze = Integer.toString(0, 36);
        zzf = Integer.toString(1, 36);
        zza = new zzdd();
    }

    public zzde(String r5, zzan... r6) {
        int r0 = r6.length;
        int r1 = 1;
        if (r0 <= 0) goto L5;
        boolean r3 = true;
    L6:
        zzeq.zzd(r3);
        this.zzc = r5;
        this.zzg = r6;
        this.zzb = r0;
        int r7 = zzcg.zzb(r6[0].zzn);
        if (r7 != (-1)) goto L9;
        r7 = zzcg.zzb(r6[0].zzm);
    L9:
        this.zzd = r7;
        String r8 = zzc(r6[0].zze);
        int r9 = r6[0].zzg | 16384;
    L10:
        zzan[] r2 = this.zzg;
        if (r1 >= r2.length) goto L21;
        if (r8.equals(zzc(r2[r1].zze)) == false) goto L14;
        zzan[] r4 = this.zzg;
        if (r9 != (r4[r1].zzg | 16384)) goto L18;
        r1 = r1 + 1;
        goto L10
    L18:
        zzd("role flags", Integer.toBinaryString(r4[0].zzg), Integer.toBinaryString(this.zzg[r1].zzg), r1);
        return;
    L14:
        zzan[] r10 = this.zzg;
        zzd("languages", r10[0].zze, r10[r1].zze, r1);
        return;
    L21:
        return;
    L5:
        r3 = false;
        goto L6
    }

    private static String zzc(@Nullable String r1) {
        if (r1 != null) goto L4;
        return "";
    L4:
        if (r1.equals("und") == true) goto L9;
        return r1;
    L9:
        return "";
    }

    private static void zzd(String r3, @Nullable String r4, @Nullable String r5, int r6) {
        zzfk.zzd("TrackGroup", "", new IllegalStateException("Different " + r3 + " combined in one TrackGroup: '" + r4 + "' (track 0) and '" + r5 + "' (track " + r6 + ")"));
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzde.class != r5.getClass()) goto L15;
        zzde r6 = (zzde) r5;
        if (this.zzc.equals(r6.zzc) == false) goto L15;
        if (Arrays.equals(this.zzg, r6.zzg) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzh;
        if (r0 != 0) goto L6;
        int r1 = this.zzc.hashCode() + 527;
        int r2 = (r1 * 31) + Arrays.hashCode(this.zzg);
        this.zzh = r2;
        return r2;
    L6:
        return r0;
    }

    public final int zza(zzan r4) {
        int r0 = 0;
    L3:
        zzan[] r1 = this.zzg;
        if (r0 >= r1.length) goto L9;
        if (r4 == r1[r0]) goto L7;
        r0 = r0 + 1;
        goto L3
    L7:
        return r0;
    L9:
        return -1;
    }

    public final zzan zzb(int r2) {
        return this.zzg[r2];
    }
}
