package com.apm.insight.c;

import com.apm.insight.i;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static AtomicBoolean a;

    static {
        a = new AtomicBoolean(false);
    }

    public static boolean a() {
        AtomicBoolean r0 = a;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (a.get() == true) goto L7;
        a.set(true);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return b();
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    }

    public static boolean b() {
        if (com.apm.insight.runtime.a.h() == true) goto L9;
        return false;
    L9:
        File r0 = new File(i.h().getFilesDir(), "apminsight/crashCommand");     // Catch: Throwable -> L8
        r0.mkdirs();     // Catch: Throwable -> L8
        new File(r0, "0_" + System.currentTimeMillis()).createNewFile();     // Catch: Throwable -> L8
        return true;
    L8:
        return false;
    }
}
