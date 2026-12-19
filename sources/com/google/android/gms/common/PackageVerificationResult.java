package com.google.android.gms.common;

import androidx.annotation.NonNull;
import com.google.errorprone.annotations.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
public class PackageVerificationResult {
    private final String zza;
    private final boolean zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final Throwable zzd;

    private PackageVerificationResult(String r1, int r2, boolean r3, @Nullable String r4, @Nullable Throwable r5) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @NonNull
    public static PackageVerificationResult zza(@NonNull String r7, @NonNull String r8, @Nullable Throwable r9) {
        return new PackageVerificationResult(r7, 1, false, r8, r9);
    }

    @NonNull
    public static PackageVerificationResult zzd(@NonNull String r7, int r8) {
        return new PackageVerificationResult(r7, r8, true, null, null);
    }

    public final void zzb() {
        if (this.zzb == true) goto L10;
        String r0 = this.zzc;
        Throwable r1 = this.zzd;
        String r2 = "PackageVerificationRslt: ".concat(String.valueOf(r0));
        if (r1 == null) goto L9;
        throw new SecurityException(r2, r1);
    L9:
        throw new SecurityException(r2);
    }

    public final boolean zzc() {
        return this.zzb;
    }
}
