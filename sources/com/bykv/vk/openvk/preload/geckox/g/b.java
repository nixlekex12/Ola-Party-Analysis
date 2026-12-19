package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final Map<String, Lock> a = null;
    private static ReentrantLock b;
    private String c;
    private FileLock d;

    static {
        a = new HashMap();
        b = new ReentrantLock();
    }

    private b(String r1, FileLock r2) {
        this.c = r1;
        this.d = r2;
    }

    public static b a(String r3) throws Exception {
        b.lock();
        FileLock r0 = FileLock.a(r3);     // Catch: Exception -> L8
        Map<String, Lock> r1 = a;     // Catch: Exception -> L8
        Lock r2 = r1.get(r3);     // Catch: Exception -> L8
        if (r2 != null) goto L6;
        r2 = new ReentrantLock();     // Catch: Exception -> L8
        r1.put(r3, r2);     // Catch: Exception -> L8
    L6:
        r2.lock();     // Catch: Exception -> L8
        return new b(r3, r0);
    L8:
        e = move-exception;
        b.unlock();
        throw e;
    }

    public final void a() {
        this.d.a();     // Catch: Throwable -> L8
        this.d.b();     // Catch: Throwable -> L8
        Lock r0 = a.get(this.c);     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
    L4:
        b.unlock();
        return;
    L6:
        r0.unlock();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        b.unlock();
        throw th;
    }
}
