package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdhm {
    private final List zza;
    private final zzfoe zzb;
    private boolean zzc;

    public zzdhm(zzfgt r1, zzfoe r2) {
        this.zza = r1.zzq;
        this.zzb = r2;
    }

    public final void zza() {
        if (this.zzc == true) goto L6;
        this.zzb.zzd(this.zza);
        this.zzc = true;
        return;
    }
}
