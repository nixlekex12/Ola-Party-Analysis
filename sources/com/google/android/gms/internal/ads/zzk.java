package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk {
    public static final zzk zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzc = null;
    private static final String zzd = null;
    private static final String zze = null;
    private static final String zzf = null;
    private static final String zzg = null;

    @Nullable
    private zzi zzh;

    static {
        zza = new zzk(0, 0, 1, 1, 0, null);
        zzc = Integer.toString(0, 36);
        zzd = Integer.toString(1, 36);
        zze = Integer.toString(2, 36);
        zzf = Integer.toString(3, 36);
        zzg = Integer.toString(4, 36);
        zzb = new zze();
    }

    /* synthetic */ zzk(int r1, int r2, int r3, int r4, int r5, zzj r6) {
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L5;
        return true;
    L5:
        if (r4 != null) goto L7;
        return false;
    L7:
        if (zzk.class != r4.getClass()) goto L13;
        zzk r5 = (zzk) r4;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        return 486696559;
    }

    @RequiresApi
    public final zzi zza() {
        if (this.zzh != null) goto L6;
        this.zzh = new zzi(this, null);
    L6:
        return this.zzh;
    }
}
