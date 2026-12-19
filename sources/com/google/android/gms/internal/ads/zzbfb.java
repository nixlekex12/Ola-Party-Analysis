package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbfb {
    private final long zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final zzbfb zzc;

    public zzbfb(long r1, @Nullable String r3, @Nullable zzbfb r4) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
    }

    public final long zza() {
        return this.zza;
    }

    @Nullable
    public final zzbfb zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzb;
    }
}
