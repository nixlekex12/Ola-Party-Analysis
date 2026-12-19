package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.wrappers.Wrappers;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public class AndroidUtilsLight {
    private static volatile int zza = -1;

    static {
    }

    public AndroidUtilsLight() {
    }

    @Nullable
    @KeepForSdk
    @Deprecated
    public static byte[] getPackageCertificateHashBytes(@NonNull Context r1, @NonNull String r2) throws PackageManager.NameNotFoundException {
        PackageInfo r3 = Wrappers.packageManager(r1).getPackageInfo(r2, 64);
        Signature[] r4 = r3.signatures;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length != 1) goto L13;
        MessageDigest r5 = zza("SHA1");
        if (r5 != null) goto L10;
        return null;
    L10:
        return r5.digest(r3.signatures[0].toByteArray());
    L13:
        return null;
    }

    @Nullable
    public static MessageDigest zza(@NonNull String r2) {
        int r0 = 0;
    L4:
        if (r0 >= 2) goto L10;
        MessageDigest r1 = MessageDigest.getInstance(r2);     // Catch: NoSuchAlgorithmException -> L12
        if (r1 == null) goto L9;
        return r1;
    L9:
        r0 = r0 + 1;
        goto L4
    L10:
        return null;
    }
}
