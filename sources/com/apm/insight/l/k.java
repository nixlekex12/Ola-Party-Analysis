package com.apm.insight.l;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static void a(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public static void a(String r2, int r3) {
        com.apm.insight.h.a.a("android.os.FileUtils", "setPermissions", new Object[]{r2, Integer.valueOf(r3), -1, -1});
    }

    public static void a(ZipFile r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        r0.close();     // Catch: IOException -> L6
        return;
    }
}
