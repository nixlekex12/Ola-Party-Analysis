package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import java.util.Arrays;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class zzcv {
    private final String zza;

    private zzcv(String r1) {
        this.zza = r1;
    }

    public static zzcv zza(zzcv r3, zzcv... r4) {
        return new zzcv(r3.zza.concat(zzit.zzb("").zze(zzjz.zza(Arrays.asList(r4), zzcu.zza))));
    }

    public static zzcv zzb(String r1) {
        return new zzcv(r1);
    }

    public final boolean equals(@Nullable Object r2) {
        if ((r2 instanceof zzcv) == true) goto L5;
        return false;
    L5:
        return this.zza.equals(((zzcv) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
