package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzez {

    @NonNull
    public final String zza;

    @NonNull
    public final String zzb;
    public final long zzc;

    @NonNull
    public final Bundle zzd;

    public zzez(@NonNull String r1, @NonNull String r2, @Nullable Bundle r3, long r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzd = r3;
        this.zzc = r4;
    }

    public static zzez zzb(zzav r7) {
        return new zzez(r7.zza, r7.zzc, r7.zzb.zzc(), r7.zzd);
    }

    public final String toString() {
        return "origin=" + this.zzb + ",name=" + this.zza + ",params=" + this.zzd.toString();
    }

    public final zzav zza() {
        return new zzav(this.zza, new zzat(new Bundle(this.zzd)), this.zzb, this.zzc);
    }
}
