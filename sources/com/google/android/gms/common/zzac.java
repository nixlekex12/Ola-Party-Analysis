package com.google.android.gms.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
final class zzac {
    private final String zza;
    private final PackageVerificationResult zzb;

    zzac(@NonNull String r1, @NonNull PackageVerificationResult r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ PackageVerificationResult zza(zzac r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ String zzb(zzac r0) {
        return r0.zza;
    }
}
