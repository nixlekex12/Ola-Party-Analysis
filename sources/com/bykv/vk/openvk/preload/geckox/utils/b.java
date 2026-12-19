package com.bykv.vk.openvk.preload.geckox.utils;

import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(Throwable r3) {
        if (d.a() == true) goto L6;
        GeckoLogger.w("gecko-debug-tag", "throwIfDebug:", r3);
        return;
    L6:
        GeckoLogger.e("gecko-debug-tag", "throwIfDebug:", r3);
        throw new RuntimeException(r3);
    }
}
