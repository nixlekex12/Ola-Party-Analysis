package com.google.android.libraries.places.internal;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgm {
    @Nullable
    public static String zza(PackageManager r2, String r3) {
        PackageInfo r4 = r2.getPackageInfo(r3, 64);     // Catch: PackageManager.NameNotFoundException -> L15
        if (r4 == null) goto L14;
        Signature[] r5 = r4.signatures;     // Catch: PackageManager.NameNotFoundException -> L15
        if (r5 == null) goto L14;
        if (r5.length == 0) goto L14;
        Signature r6 = r5[0];     // Catch: PackageManager.NameNotFoundException -> L15
        if (r6 == null) goto L14;
        return zzb(r6);
    L14:
        return null;
    L15:
        e = move-exception;
        Log.e("CredentialsHelper", "Unable to get certificate fingerprint for package: ".concat(String.valueOf(r3)), e);
        return null;
    }

    @Nullable
    private static String zzb(Signature r3) {
        byte[] r4 = MessageDigest.getInstance("SHA-1").digest(r3.toByteArray());     // Catch: NoSuchAlgorithmException -> L4
        return zznb.zzd().zze(r4, 0, r4.length);
    L4:
        e = move-exception;
        Log.e("CredentialsHelper", "Unable to get certificate fingerprint.", e);
        return null;
    }
}
