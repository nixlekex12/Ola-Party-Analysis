package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmr {
    public static final zzmr zza = null;
    public static final zzmr zzb = null;
    public static final zzmr zzc = null;
    public static final zzmr zzd = null;
    public static final zzmr zze = null;
    public final long zzf;
    public final long zzg;

    static {
        zzmr r0 = new zzmr(0, 0);
        zza = r0;
        zzb = new zzmr(Long.MAX_VALUE, Long.MAX_VALUE);
        zzc = new zzmr(Long.MAX_VALUE, 0);
        zzd = new zzmr(0, Long.MAX_VALUE);
        zze = r0;
    }

    public zzmr(long r6, long r8) {
        boolean r0 = true;
        if (r6 < 0) goto L5;
        boolean r4 = true;
    L6:
        zzeq.zzd(r4);
        if (r8 >= 0) goto L10;
        r0 = false;
    L10:
        zzeq.zzd(r0);
        this.zzf = r6;
        this.zzg = r8;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzmr.class != r8.getClass()) goto L15;
        zzmr r9 = (zzmr) r8;
        if (this.zzf != r9.zzf) goto L15;
        if (this.zzg != r9.zzg) goto L15;
        return true;
    }

    public final int hashCode() {
        int r1 = (int) this.zzf;
        return (r1 * 31) + ((int) this.zzg);
    }
}
