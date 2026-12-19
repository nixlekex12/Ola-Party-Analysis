package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzark {

    @Nullable
    public final Object zza;

    @Nullable
    public final zzaqn zzb;

    @Nullable
    public final zzarn zzc;
    public boolean zzd;

    private zzark(zzarn r1) {
        this.zzc = r1;
    }

    private zzark(@Nullable Object r1, @Nullable zzaqn r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzark zza(zzarn r1) {
        return new zzark(r1);
    }

    public static zzark zzb(@Nullable Object r1, @Nullable zzaqn r2) {
        return new zzark(r1, r2);
    }

    public final boolean zzc() {
        if (this.zzc != null) goto L6;
        return true;
    L6:
        return false;
    }
}
