package com.facebook.ads.internal.util.common;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Base64;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public class FbValidationUtils {
    public FbValidationUtils() {
    }

    private static String a(byte[] r1) throws NoSuchAlgorithmException {
        return Base64.encodeToString(MessageDigest.getInstance("SHA256").digest(r1), 2);
    }

    public static String getSigningCertificate(@Nullable PackageInfo r2) {
        if (r2 != null) goto L11;
        return "";
    L11:
        Signature[] r3 = r2.signatures;     // Catch: NoSuchAlgorithmException -> L10
        if (r3.length != 0) goto L8;
        return "";
    L8:
        return a(r3[0].toByteArray());
    L10:
        return "";
    }

    public static boolean isFbSigningCertificateValid(String r1) {
        return "4/nh4M+Z0OVqBVumXiQbM5n3zqUkMmsM3W7BMn7Q/cE=".equals(r1);
    }
}
