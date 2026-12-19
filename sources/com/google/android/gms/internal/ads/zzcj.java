package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zzcj extends Exception {

    @Deprecated
    public static final zzn zza = null;
    private static final String zzd = null;
    private static final String zze = null;
    private static final String zzf = null;
    private static final String zzg = null;
    private static final String zzh = null;
    public final int zzb;
    public final long zzc;

    static {
        zzd = Integer.toString(0, 36);
        zze = Integer.toString(1, 36);
        zzf = Integer.toString(2, 36);
        zzg = Integer.toString(3, 36);
        zzh = Integer.toString(4, 36);
        zza = new zzci();
    }

    protected zzcj(@Nullable String r1, @Nullable Throwable r2, int r3, long r4) {
        super(r1, r2);
        this.zzb = r3;
        this.zzc = r4;
    }
}
