package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbk {
    public static final zzbk zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzh = null;
    private static final String zzi = null;
    private static final String zzj = null;
    private static final String zzk = null;
    private static final String zzl = null;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final float zzf;
    public final float zzg;

    static {
        zza = new zzbk(new zzbi());
        zzh = Integer.toString(0, 36);
        zzi = Integer.toString(1, 36);
        zzj = Integer.toString(2, 36);
        zzk = Integer.toString(3, 36);
        zzl = Integer.toString(4, 36);
        zzb = new zzbh();
    }

    private zzbk(zzbi r3) {
        this.zzc = -9223372036854775807L;
        this.zzd = -9223372036854775807L;
        this.zze = -9223372036854775807L;
        this.zzf = -3.4028235E38f;
        this.zzg = -3.4028235E38f;
    }

    /* synthetic */ zzbk(zzbi r1, zzbj r2) {
        this(r1);
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzbk) == true) goto L9;
        return false;
    L9:
        long r1 = ((zzbk) r4).zzc;
        return true;
    }

    public final int hashCode() {
        int r1 = (int) (-9223372034707292159L);
        return (((((((r1 * 31) + r1) * 31) + r1) * 31) + Float.floatToIntBits(-3.4028235E38f)) * 31) + Float.floatToIntBits(-3.4028235E38f);
    }
}
