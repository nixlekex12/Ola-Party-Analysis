package com.facebook.ads.internal.util.process;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@AnyThread
@Keep
public final class ProcessUtils {

    @Nullable
    private static String sProcessName;
    private static final AtomicBoolean sRemoteRenderingProcess = null;

    static {
        sRemoteRenderingProcess = new AtomicBoolean();
    }

    private ProcessUtils() {
    }

    @Nullable
    public static String getProcessName(Context r3) {
        monitor-enter(ProcessUtils.class);
        String r1 = sProcessName;     // Catch: Throwable -> L25
        if (r1 == null) goto L8;
        monitor-exit(ProcessUtils.class);     // Catch: Throwable -> L25
        return r1;
    L8:
        monitor-exit(ProcessUtils.class);     // Catch: Throwable -> L25
        if (Build.VERSION.SDK_INT >= 28) goto L12;
        Context r4 = r3.getApplicationContext();
        if ((r4 instanceof Application) == false) goto L23;
        String r5 = getProcessNameViaReflection((Application) r4);
        monitor-enter(ProcessUtils.class);
        sProcessName = r5;     // Catch: Throwable -> L20
        monitor-exit(ProcessUtils.class);     // Catch: Throwable -> L20
        return r5;
    L20:
        th = move-exception;
        throw th;
    L23:
        return null;
    L12:
        return getProcessNameAPI28();
    L25:
        th = move-exception;
        throw th;
    }

    @Nullable
    private static String getProcessNameAPI28() {
        return (String) Application.class.getMethod("getProcessName", null).invoke(null, null);
    L5:
        return null;
    }

    @Nullable
    private static String getProcessNameViaReflection(Application r4) {
        Field r1 = r4.getClass().getField("mLoadedApk");     // Catch: Exception -> L5
        r1.setAccessible(true);     // Catch: Exception -> L5
        Object r5 = r1.get(r4);     // Catch: Exception -> L5
        Field r2 = r5.getClass().getDeclaredField("mActivityThread");     // Catch: Exception -> L5
        r2.setAccessible(true);     // Catch: Exception -> L5
        Object r6 = r2.get(r5);     // Catch: Exception -> L5
        return (String) r6.getClass().getDeclaredMethod("getProcessName", null).invoke(r6, null);
    L5:
        return null;
    }

    public static String getProcessSpecificName(String r2, Context r3) {
        String r0 = r3.getPackageName();
        String r4 = getProcessName(r3);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r2;
    L5:
        if (r0.equals(r4) == false) goto L7;
        return r2;
    L7:
        if (r4.contains(":") == false) goto L10;
        r4 = r4.split(":")[1];
    L10:
        return r2 + "_" + r4;
    }

    public static boolean isRemoteRenderingProcess() {
        return sRemoteRenderingProcess.get();
    }

    public static void setRemoteRenderingProcess(boolean r1) {
        sRemoteRenderingProcess.set(r1);
    }
}
