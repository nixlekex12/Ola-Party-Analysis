package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class i implements Executor {
    private static volatile i a;

    public i() {
    }

    public static i a() {
        if (a != null) goto L15;
        monitor-enter(i.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new i();     // Catch: Throwable -> L11
    L9:
        monitor-exit(i.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) {
        com.bykv.vk.openvk.preload.geckox.b.c().execute(r2);
    }
}
