package com.yy.appbase.util;

import com.yy.base.utils.p1;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    private static String a;

    static {
    }

    public static synchronized String a() {
        monitor-enter(h.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (p1.G(a) == false) goto L9;
        String r1 = a;     // Catch: Throwable -> L12
        monitor-exit(h.class);
        return r1;
    L9:
        String r2 = com.yy.base.utils.filestorage.b.l().d(false, "audio").getAbsolutePath() + File.separator + "%s";     // Catch: Throwable -> L12
        a = r2;     // Catch: Throwable -> L12
        monitor-exit(h.class);
        return r2;
    }
}
