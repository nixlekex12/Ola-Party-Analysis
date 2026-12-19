package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqa {
    public static final zzqa zza = null;
    public final boolean zzb;
    public final boolean zzc;
    public final boolean zzd;

    static {
        zza = new zzpy().zzd();
    }

    /* synthetic */ zzqa(zzpy r1, zzpz r2) {
        this.zzb = zzpy.zze(r1);
        this.zzc = zzpy.zzf(r1);
        this.zzd = zzpy.zzg(r1);
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (zzqa.class != r5.getClass()) goto L17;
        zzqa r6 = (zzqa) r5;
        if (this.zzb != r6.zzb) goto L17;
        if (this.zzc != r6.zzc) goto L17;
        if (this.zzd != r6.zzd) goto L17;
        return true;
    }

    public final int hashCode() {
        boolean r0 = this.zzb;
        boolean r1 = this.zzc;
        return (((r0 ? 1 : 0) << 2) + ((r1 ? 1 : 0) + (r1 ? 1 : 0))) + (this.zzd ? 1 : 0);
    }
}
