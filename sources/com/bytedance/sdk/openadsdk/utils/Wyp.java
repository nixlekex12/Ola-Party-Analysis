package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp {
    private static String pvs;

    public static String pvs() {
        if (TextUtils.isEmpty(pvs) == false) goto L6;
        pvs = com.bykv.vk.openvk.component.video.api.vG.pvs().getCacheDir() + File.separator + "proxy_cache";
    L6:
        return pvs;
    }

    public static void pvs(Closeable r0) {
        if (r0 == null) goto L10;
        r0.close();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        th.getMessage();
        return;
    }
}
