package com.yy.transvod.player.cronet;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import org.chromium.net.impl.CronetLibraryLoader;

/* JADX INFO: loaded from: classes10.dex */
public class CronetInitializer {
    private static boolean s_initial;

    static {
    }

    public CronetInitializer() {
    }

    public static synchronized void initial(final Context r3) {
        monitor-enter(CronetInitializer.class);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.equals("full", "nocronet") == false) goto L9;
        monitor-exit(CronetInitializer.class);
        return;
    L9:
        if (s_initial == false) goto L13;
        monitor-exit(CronetInitializer.class);
        return;
    L13:
        s_initial = true;     // Catch: Throwable -> L16
        Log.i("[cronet]", "cronet_lib load");     // Catch: Throwable -> L16
        CronetLibraryLoader.a(r3, new AnonymousClass1(r3));     // Catch: Throwable -> L16
        monitor-exit(CronetInitializer.class);
    }
}
