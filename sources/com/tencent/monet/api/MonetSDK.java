package com.tencent.monet.api;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.config.MonetConfig;
import com.tencent.monet.d.a;
import com.tencent.monet.process.common.MonetCommonParams;
import com.tencent.monet.process.common.MonetNativeLibraryLoader;
import com.tencent.monet.proxy.b;

/* JADX INFO: loaded from: classes4.dex */
public class MonetSDK {
    private static volatile boolean mIsInit;

    public MonetSDK() {
    }

    public static void addMonetConfig(String r0, @NonNull MonetConfig r1) {
        a.a(r0, r1);
    }

    @Nullable
    public static synchronized IMonetProxyFactory createMonetProxyFactory() {
        monitor-enter(MonetSDK.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (mIsInit == false) goto L7;
        b r1 = b.a();     // Catch: Throwable -> L12
        monitor-exit(MonetSDK.class);
        return r1;
    L7:
        monitor-exit(MonetSDK.class);
        return null;
    }

    public static synchronized boolean initSDK(@NonNull Context r3) {
        monitor-enter(MonetSDK.class);
    L16:
        th = move-exception;
        throw th;
    L6:
        if (mIsInit == false) goto L19;
        monitor-exit(MonetSDK.class);
        return true;
    L19:
        MonetNativeLibraryLoader.loadLibIfNeeded();     // Catch: UnsupportedOperationException -> L11 Throwable -> L16
        MonetCommonParams.saveApplicationContext(r3);     // Catch: UnsupportedOperationException -> L11 Throwable -> L16
        mIsInit = true;     // Catch: UnsupportedOperationException -> L11 Throwable -> L16
    L13:
        boolean r4 = mIsInit;     // Catch: Throwable -> L16
        monitor-exit(MonetSDK.class);
        return r4;
    L11:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetSDK", "init failed! ex=" + e.toString());     // Catch: Throwable -> L16
        goto L13
    }

    public static void setDebugEnable(boolean r0) {
        com.tencent.monet.e.b.d(r0);
    }

    public static synchronized void setExternalLibLoader(@Nullable IMonetNativeExternalLoader r2) {
        monitor-enter(MonetSDK.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (mIsInit == true) goto L10;
        MonetNativeLibraryLoader.setLibLoader(r2);     // Catch: Throwable -> L11
        monitor-exit(MonetSDK.class);
        return;
    L10:
        throw new IllegalStateException("player has init. need set before init.");     // Catch: Throwable -> L11
    }

    public static void setLogListener(@Nullable IMonetLogListener r0) {
        com.tencent.monet.e.b.b(r0);
    }
}
