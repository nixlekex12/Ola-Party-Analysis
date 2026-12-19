package com.google.android.gms.common.util;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class CrashUtils {
    private static final String[] zza = null;

    static {
        zza = new String[]{"android.", "com.android.", "dalvik.", "java.", "javax."};
    }

    public CrashUtils() {
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static boolean addDynamiteErrorToDropBox(@NonNull Context r1, @NonNull Throwable r2) {
        Preconditions.checkNotNull(r1);     // Catch: Exception -> L4
        Preconditions.checkNotNull(r2);     // Catch: Exception -> L4
        return false;
    L4:
        e = move-exception;
        Log.e("CrashUtils", "Error adding exception to DropBox!", e);
        return false;
    }
}
