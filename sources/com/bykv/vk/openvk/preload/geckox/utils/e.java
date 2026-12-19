package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class e implements Executor {
    private static volatile e a;

    public e() {
    }

    public static e a() {
        if (a != null) goto L15;
        monitor-enter(e.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new e();     // Catch: Throwable -> L11
    L9:
        monitor-exit(e.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) {
        com.bykv.vk.openvk.preload.geckox.b.c().execute(r2);
    }
}
