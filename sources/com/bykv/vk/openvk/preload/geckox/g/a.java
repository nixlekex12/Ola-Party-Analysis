package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final Map<String, Lock> a = null;
    private FileLock b;
    private String c;

    static {
        a = new HashMap();
    }

    private a(String r1, FileLock r2) {
        this.c = r1;
        this.b = r2;
    }

    public static a a(String r4) throws Exception {
        Map<String, Lock> r0 = a;
        monitor-enter(r0);
        Lock r1 = r0.get(r4);     // Catch: Throwable -> L23
        if (r1 != null) goto L8;
        r1 = new ReentrantLock();     // Catch: Throwable -> L23
        r0.put(r4, r1);     // Catch: Throwable -> L23
    L8:
        if (r1.tryLock() == true) goto L26;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return null;
    L26:
        FileLock r2 = FileLock.c(r4);     // Catch: Exception -> L19 Throwable -> L23
        if (r2 != null) goto L16;
        r1.unlock();     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return null;
    L16:
        a r3 = new a(r4, r2);     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return r3;
    L19:
        e = move-exception;
        r1.lock();     // Catch: Throwable -> L23
        com.bykv.vk.openvk.preload.geckox.utils.b.a(new RuntimeException(e));     // Catch: Throwable -> L23
        return null;
    L23:
        th = move-exception;
        throw th;
    }

    public final void a() {
        Map<String, Lock> r0 = a;
        monitor-enter(r0);
        this.b.a();     // Catch: Throwable -> L8
        this.b.b();     // Catch: Throwable -> L8
        r0.get(this.c).unlock();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L8:
        th = move-exception;
        a.get(this.c).unlock();     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    }
}
