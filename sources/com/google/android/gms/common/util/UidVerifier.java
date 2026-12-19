package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.wrappers.Wrappers;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class UidVerifier {
    private UidVerifier() {
    }

    @KeepForSdk
    public static boolean isGooglePlayServicesUid(@NonNull Context r2, int r3) {
        if (uidHasPackageName(r2, r3, "com.google.android.gms") == true) goto L12;
        return false;
    L12:
        PackageInfo r4 = r2.getPackageManager().getPackageInfo("com.google.android.gms", 64);     // Catch: PackageManager.NameNotFoundException -> L9
        return GoogleSignatureVerifier.getInstance(r2).isGooglePublicSignedPackage(r4);
    L9:
        Log.isLoggable("UidVerifier", 3);
        return false;
    }

    @KeepForSdk
    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static boolean uidHasPackageName(@NonNull Context r0, int r1, @NonNull String r2) {
        return Wrappers.packageManager(r0).zza(r1, r2);
    }
}
