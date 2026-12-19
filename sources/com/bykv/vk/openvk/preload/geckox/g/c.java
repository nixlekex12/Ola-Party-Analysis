package com.bykv.vk.openvk.preload.geckox.g;

import android.os.Process;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final Map<String, Pair<FileLock, AtomicLong>> a = null;

    static {
        a = new HashMap();
    }

    public static void a(String r6) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> r0 = a;
        monitor-enter(r0);
        Pair<FileLock, AtomicLong> r1 = r0.get(r6);     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        Pair<FileLock, AtomicLong> r2 = new Pair(FileLock.a(r6, Process.myPid()), new AtomicLong(0));     // Catch: Throwable -> L10
        r0.put(r6, r2);     // Catch: Throwable -> L10
        r1 = r2;
    L7:
        ((AtomicLong) r1.second).incrementAndGet();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static void b(String r7) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> r0 = a;
        monitor-enter(r0);
        Pair<FileLock, AtomicLong> r1 = r0.get(r7);     // Catch: Throwable -> L16
        if (r1 == null) goto L15;
        long r2 = ((AtomicLong) r1.second).decrementAndGet();     // Catch: Throwable -> L16
        if (r2 < 0) goto L13;
        if (r2 != 0) goto L10;
        ((FileLock) r1.first).a();     // Catch: Throwable -> L16
        r0.remove(r7);     // Catch: Throwable -> L16
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L13:
        throw new RuntimeException("using.lock count illegal");     // Catch: Throwable -> L16
    L15:
        throw new RuntimeException("using.lock illegal state");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public static void c(String r7) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> r0 = a;
        monitor-enter(r0);
        FileLock r1 = FileLock.b(r7);     // Catch: Throwable -> L20
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L8:
        Pair<FileLock, AtomicLong> r2 = r0.get(r7);     // Catch: Throwable -> L20
        if (r2 != null) goto L11;
    L15:
        File r8 = new File(r7).getParentFile();     // Catch: Throwable -> L20
        final File r3 = new File(r8.getAbsolutePath() + "--pending-delete");     // Catch: Throwable -> L20
        if (r8.renameTo(r3) == false) goto L18;
        r1.a();     // Catch: Throwable -> L20
        r1.b();     // Catch: Throwable -> L20
        e.a().execute(new AnonymousClass1(r3));     // Catch: Throwable -> L20
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L11:
        if (((AtomicLong) r2.second).get() == 0) goto L15;
        r1.a();     // Catch: Throwable -> L20
        FileLock.a(r7, Process.myPid());     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }
}
