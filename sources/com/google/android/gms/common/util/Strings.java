package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class Strings {
    private static final Pattern zza = null;

    static {
        zza = Pattern.compile("\\$\\{(.*?)\\}");
    }

    private Strings() {
    }

    @Nullable
    @KeepForSdk
    public static String emptyToNull(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return null;
    L6:
        return r1;
    }

    @EnsuresNonNullIf
    @KeepForSdk
    public static boolean isEmptyOrWhitespace(@Nullable String r0) {
        if (r0 != null) goto L4;
        return true;
    L4:
        if (r0.trim().isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }
}
