package com.tencent.monet.process.common;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.tencent.monet.api.IMonetNativeExternalLoader;
import com.tencent.monet.e.b;
import com.yy.hiyo.aab.aop.a;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MonetNativeLibraryLoader {
    private static final String LIB_MONET_CORE_MODULE_NAME = "monet";
    private static final int MAJOR_VERSION_LEN = 5;
    private static final String MONET_CORE_VERSION = "2.1.8.0000";
    private static final String MONET_DEFAULT_VERSION = "unknown";
    private static final String TAG = "MonetNativeLibraryLoader";
    private static boolean mIsLibLoaded;
    private static IMonetNativeExternalLoader mLibLoader;

    static {
    }

    public MonetNativeLibraryLoader() {
    }

    public static synchronized String getCoreVersion() {
        monitor-enter(MonetNativeLibraryLoader.class);
        String r1 = getMonetCoreVersion();     // Catch: Throwable -> L7
        monitor-exit(MonetNativeLibraryLoader.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static String getMonetCoreVersion() {
        String r1 = getNativeMonetCoreVersion();     // Catch: Throwable -> L7
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L7
        r2.append("getMonetCoreVersion, version:");     // Catch: Throwable -> L7
        r2.append(r1);     // Catch: Throwable -> L7
        b.f(TAG, r2.toString());     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        b.c(TAG, "getMonetCoreVersion, ex=" + th.getMessage());
        return MONET_DEFAULT_VERSION;
    }

    @Keep
    private static native String getNativeMonetCoreVersion();

    private static boolean isMatchJavaAndMonetCore(String r7, String r8) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
    L7:
        return false;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L7;
        return r7.regionMatches(true, 0, r8, 0, 5);
    }

    private static boolean loadLib() {
        b.f(TAG, "loadLib");
        if (mLibLoader == null) goto L5;
        b.f(TAG, "loadLib by loader!");
        boolean r1 = mLibLoader.loadLib(LIB_MONET_CORE_MODULE_NAME, getMonetCoreVersion());
    L6:
        if (r1 == false) goto L12;
        String r2 = getMonetCoreVersion();
        boolean r3 = isMatchJavaAndMonetCore(MONET_CORE_VERSION, r2);
        if (r3 == true) goto L11;
        b.f(TAG, "nativeMonetCoreVer(" + r2 + ") doesn't match javaMonetCoreVer:(" + MONET_CORE_VERSION + ")");
    L11:
        return r3;
    L12:
        return r1;
    L5:
        b.f(TAG, "loadLib by default!");
        r1 = loadLibDefault(LIB_MONET_CORE_MODULE_NAME);
        goto L6
    }

    private static boolean loadLibDefault(String r5) {
        boolean r1 = false;
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L11
        r2.append("loadLibDefault loading ");     // Catch: Throwable -> L11
        r2.append(r5);     // Catch: Throwable -> L11
        b.f(TAG, r2.toString());     // Catch: Throwable -> L11
        a.d(r5);     // Catch: Throwable -> L11
        r1 = true;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L11
        r3.append("loadLibDefault ");     // Catch: Throwable -> L11
        r3.append(r5);     // Catch: Throwable -> L11
        r3.append(" loaded successfully");     // Catch: Throwable -> L11
        b.f(TAG, r3.toString());     // Catch: Throwable -> L11
    L13:
        return r1;
    L11:
        th = move-exception;
        b.f(TAG, "loadLibDefault name=" + r5 + "failed," + th.getMessage());
        goto L13
    }

    public static synchronized void loadLibIfNeeded() {
        monitor-enter(MonetNativeLibraryLoader.class);
        b.f(TAG, "loadLibIfNeeded");     // Catch: Throwable -> L14
        if (mIsLibLoaded == true) goto L8;
        mIsLibLoaded = loadLib();     // Catch: Throwable -> L14
    L8:
        if (mIsLibLoaded == false) goto L12;
        b.f(TAG, "MonetNativeLibraryLoader load lib successfully");     // Catch: Throwable -> L14
        monitor-exit(MonetNativeLibraryLoader.class);
        return;
    L12:
        b.c(TAG, "MonetNativeLibraryLoader load lib failed");     // Catch: Throwable -> L14
        throw new UnsupportedOperationException("Failed to load native library");     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public static synchronized void setLibLoader(IMonetNativeExternalLoader r3) {
        monitor-enter(MonetNativeLibraryLoader.class);
        b.f(TAG, "setLibLoader");     // Catch: Throwable -> L7
        mLibLoader = r3;     // Catch: Throwable -> L7
        monitor-exit(MonetNativeLibraryLoader.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
