package com.google.android.gms.internal.ads;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqx {

    @VisibleForTesting
    protected static final byte[] zza = null;

    @VisibleForTesting
    protected static final byte[] zzb = null;
    private final byte[] zzc;
    private final byte[] zzd;

    static {
        zza = new byte[]{61, 122, 18, 35, 1, -102, -93, -99, -98, -96, -29, 67, 106, -73, -64, -119, 107, -5, 79, -74, 121, -12, -34, 95, -25, -62, Utf8.REPLACEMENT_BYTE, 50, 108, -113, -103, 74};
        zzb = new byte[]{-110, -13, -34, 70, -83, 43, 97, 21, -44, 16, -54, -125, -28, -57, -125, -127, -7, 17, 102, -69, 116, -121, -79, 43, -13, 120, 58, 55, -29, -108, 95, 83};
    }

    public zzfqx() {
        this.zzc = zzb;
        this.zzd = zza;
    }

    public final boolean zza(File r5) throws GeneralSecurityException {
        X509Certificate[][] r6 = zzaqk.zza(r5.getAbsolutePath());     // Catch: RuntimeException -> L18 IOException -> L20 zzaqh -> L23
    L5:
        if (r6.length != 1) goto L17;
        X509Certificate r7 = r6[0][0];
        byte[] r8 = MessageDigest.getInstance("SHA-256").digest(r7.getEncoded());
        if (Arrays.equals(this.zzd, r8) == false) goto L9;
        return true;
    L9:
        if ("user".equals(Build.TYPE) == false) goto L11;
        return false;
    L11:
        if (Arrays.equals(this.zzc, r8) == true) goto L29;
        return false;
    L29:
        return true;
    L17:
        throw new GeneralSecurityException("APK has more than one signature.");
    L23:
        e = move-exception;
        throw new GeneralSecurityException("Package is not signed", e);
    L20:
        e = e;
    L22:
        throw new GeneralSecurityException("Failed to verify signatures", e);
    L18:
        e = e;
        goto L22
    }
}
