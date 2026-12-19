package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzaki {
    public final zzakp zza;
    public final zzaks zzb;
    public final zzafa zzc;

    @Nullable
    public final zzafb zzd;
    public int zze;

    public zzaki(zzakp r1, zzaks r2, zzafa r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        if ("audio/true-hd".equals(r1.zzf.zzn) == false) goto L5;
        zzafb r4 = new zzafb();
    L6:
        this.zzd = r4;
        return;
    L5:
        r4 = null;
        goto L6
    }
}
