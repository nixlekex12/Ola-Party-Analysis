package com.google.android.gms.common.util;

import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import androidx.work.impl.utils.h;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ProcessUtils {

    @Nullable
    private static String zza;
    private static int zzb;

    static {
    }

    private ProcessUtils() {
    }

    @androidx.annotation.Nullable
    @KeepForSdk
    public static String getMyProcessName() {
        if (zza != null) goto L30;
        if (Build.VERSION.SDK_INT < 28) goto L7;
        zza = h.a();
        goto L30
    L7:
        int r0 = zzb;
        if (r0 != 0) goto L10;
        r0 = Process.myPid();
        zzb = r0;
    L10:
        String r1 = null;
        r1 = null;
        r1 = null;
        BufferedReader r2 = null;
        if (r0 > 0) goto L36;
    L28:
        zza = r1;
        goto L30
    L36:
        String r3 = "/proc/" + r0 + "/cmdline";     // Catch: Throwable -> L23 IOException -> L26
        StrictMode.ThreadPolicy r4 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L23 IOException -> L26
        BufferedReader r5 = new BufferedReader(new FileReader(r3));     // Catch: Throwable -> L20
        StrictMode.setThreadPolicy(r4);     // Catch: Throwable -> L23 IOException -> L26
        String r6 = r5.readLine();     // Catch: Throwable -> L18 IOException -> L31
        Preconditions.checkNotNull(r6);     // Catch: Throwable -> L18 IOException -> L31
        r1 = r6.trim();     // Catch: Throwable -> L18 IOException -> L31
    L18:
        th = th;
        r2 = r5;
    L24:
        IOUtils.closeQuietly(r2);
        throw th;
    L27:
        IOUtils.closeQuietly(r5);
    L20:
        th = move-exception;
        StrictMode.setThreadPolicy(r4);     // Catch: Throwable -> L23 IOException -> L26
        throw th;     // Catch: Throwable -> L23 IOException -> L26
    L26:
        r5 = null;
    L23:
        th = th;
    L30:
        return zza;
    }
}
