package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class SplitInstallHelper {
    private static final com.google.android.play.core.splitinstall.internal.zzu zza = null;

    static {
        zza = new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallHelper");
    }

    private SplitInstallHelper() {
    }

    public static void loadLibrary(@NonNull Context r3, @NonNull String r4) throws UnsatisfiedLinkError {
        monitor-enter(zzn.class);
        System.loadLibrary(r4);     // Catch: Throwable -> L6 UnsatisfiedLinkError -> L8
    L12:
        monitor-exit(zzn.class);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    L8:
        e = move-exception;
        String r5 = r3.getApplicationInfo().nativeLibraryDir + "/" + System.mapLibraryName(r4);     // Catch: Throwable -> L6
        if (new File(r5).exists() == false) goto L14;
        System.load(r5);     // Catch: Throwable -> L6
        goto L12
    L14:
        throw e;     // Catch: Throwable -> L6
    }

    public static void updateAppInfo(@NonNull Context r9) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 > 25) goto L5;
        return;
    L5:
        if (r0 >= 28) goto L16;
        com.google.android.play.core.splitinstall.internal.zzu r1 = zza;
        r1.zzd("Calling dispatchPackageBroadcast", new Object[0]);
        Class<?> r2 = Class.forName("android.app.ActivityThread");     // Catch: Exception -> L10
        Method r3 = r2.getMethod("currentActivityThread", new Class[0]);     // Catch: Exception -> L10
        r3.setAccessible(true);     // Catch: Exception -> L10
        Object r4 = r3.invoke(null, new Object[0]);     // Catch: Exception -> L10
        Field r5 = r2.getDeclaredField("mAppThread");     // Catch: Exception -> L10
        r5.setAccessible(true);     // Catch: Exception -> L10
        Object r6 = r5.get(r4);     // Catch: Exception -> L10
        r6.getClass().getMethod("dispatchPackageBroadcast", new Class[]{Integer.TYPE, String[].class}).invoke(r6, new Object[]{3, new String[]{r9.getPackageName()}});     // Catch: Exception -> L10
        r1.zzd("Called dispatchPackageBroadcast", new Object[0]);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        zza.zzc(e, "Update app info with dispatchPackageBroadcast failed!", new Object[0]);
        return;
    }
}
