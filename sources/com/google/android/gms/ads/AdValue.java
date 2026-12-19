package com.google.android.gms.ads;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class AdValue {
    private final int zza;
    private final String zzb;
    private final long zzc;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PrecisionType {
    }

    private AdValue(int r1, String r2, long r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @NonNull
    public static AdValue zza(int r1, @NonNull String r2, long r3) {
        return new AdValue(r1, r2, r3);
    }

    @NonNull
    public String getCurrencyCode() {
        return this.zzb;
    }

    public int getPrecisionType() {
        return this.zza;
    }

    public long getValueMicros() {
        return this.zzc;
    }
}
