package com.google.android.gms.common.util;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class Base64Utils {
    public Base64Utils() {
    }

    @NonNull
    @KeepForSdk
    public static byte[] decode(@NonNull String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return Base64.decode(r1, 0);
    }

    @NonNull
    @KeepForSdk
    public static byte[] decodeUrlSafe(@NonNull String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return Base64.decode(r1, 10);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static byte[] decodeUrlSafeNoPadding(@NonNull String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return Base64.decode(r1, 11);
    }

    @NonNull
    @KeepForSdk
    public static String encode(@NonNull byte[] r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return Base64.encodeToString(r1, 0);
    }

    @NonNull
    @KeepForSdk
    public static String encodeUrlSafe(@NonNull byte[] r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return Base64.encodeToString(r1, 10);
    }

    @NonNull
    @KeepForSdk
    public static String encodeUrlSafeNoPadding(@NonNull byte[] r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return Base64.encodeToString(r1, 11);
    }
}
