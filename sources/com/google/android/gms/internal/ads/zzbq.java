package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbq {
    public static final zzbq zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzf = null;
    private static final String zzg = null;
    private static final String zzh = null;

    @Nullable
    public final Uri zzc;

    @Nullable
    public final String zzd;

    @Nullable
    public final Bundle zze;

    static {
        zza = new zzbq(new zzbp());
        zzf = Integer.toString(0, 36);
        zzg = Integer.toString(1, 36);
        zzh = Integer.toString(2, 36);
        zzb = new zzbo();
    }

    private zzbq(zzbp r1) {
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzbq) == true) goto L8;
        return false;
    L8:
        Uri r5 = ((zzbq) r4).zzc;
        if (zzgd.zzG(null, null) == true) goto L11;
    L13:
        return false;
    L11:
        if (zzgd.zzG(null, null) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return 0;
    }
}
