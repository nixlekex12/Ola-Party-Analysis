package com.google.android.gms.common;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.RestrictedInheritance;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
@ShowFirstParty
@KeepForSdk
@RestrictedInheritance(allowedOnPath = ".*javatests.*/com/google/android/gms/common/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class PackageSignatureVerifier {

    @Nullable
    @VisibleForTesting
    static volatile zzac zza;

    @Nullable
    private static zzad zzb;

    public PackageSignatureVerifier() {
    }

    private static zzad zza(Context r2) {
        monitor-enter(PackageSignatureVerifier.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L7;
        zzb = new zzad(r2);     // Catch: Throwable -> L10
    L7:
        zzad r3 = zzb;     // Catch: Throwable -> L10
        monitor-exit(PackageSignatureVerifier.class);     // Catch: Throwable -> L10
        return r3;
    }

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public PackageVerificationResult queryPackageSignatureVerified(@NonNull Context r4, @NonNull String r5) {
        boolean r0 = GooglePlayServicesUtilLight.honorsDebugCertificates(r4);
        zza(r4);
        if (zzn.zzf() == false) goto L20;
        if (true == r0) goto L7;
        String r1 = "-0";
    L8:
        String r2 = String.valueOf(r5).concat(r1);
        if (zza != null) goto L11;
    L13:
        zza(r4);
        zzx r6 = zzn.zzc(r5, r0, false, false);
        if (r6.zza == false) goto L17;
        zza = new zzac(r2, PackageVerificationResult.zzd(r5, r6.zzd));
    L21:
        return zzac.zza(zza);
    L17:
        Preconditions.checkNotNull(r6.zzb);
        return PackageVerificationResult.zza(r5, r6.zzb, r6.zzc);
    L11:
        if (zzac.zzb(zza).equals(r2) == false) goto L13;
    L7:
        r1 = "-1";
        goto L8
    L20:
        throw new zzae();
    }

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public PackageVerificationResult queryPackageSignatureVerifiedWithRetry(@NonNull Context r3, @NonNull String r4) {
        PackageVerificationResult r0 = queryPackageSignatureVerified(r3, r4);     // Catch: SecurityException -> L4
        r0.zzb();     // Catch: SecurityException -> L4
        return r0;
    L4:
        e = move-exception;
        PackageVerificationResult r5 = queryPackageSignatureVerified(r3, r4);
        if (r5.zzc() == false) goto L10;
        Log.e("PkgSignatureVerifier", "Got flaky result during package signature verification", e);
        return r5;
    L10:
        return r5;
    }
}
