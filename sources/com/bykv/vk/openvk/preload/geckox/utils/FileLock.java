package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FileLock {
    private static final Map<String, Integer> a = null;
    private final int b;
    private final String c;

    static {
        a = new HashMap();
        com.yy.hiyo.aab.aop.a.d("file_lock_pg");
    }

    private FileLock(String r1, int r2) {
        this.c = r1;
        this.b = r2;
    }

    public static FileLock a(String r4) {
        int r0 = d(r4);     // Catch: Exception -> L5
        nLockFile(r0);     // Catch: Exception -> L5
        return new FileLock(r4, r0);
    L5:
        e = move-exception;
        throw new RuntimeException("lock failed, file:" + r4 + ", pid:" + Process.myPid() + " caused by:" + e.getMessage());
    }

    public static FileLock a(String r3, int r4) {
        int r0 = d(r3);     // Catch: Exception -> L5
        nLockFileSegment(r0, r4);     // Catch: Exception -> L5
        return new FileLock(r3, r0);
    L5:
        e = move-exception;
        throw new RuntimeException("lock segment failed, file:" + r3 + " caused by:" + e.getMessage());
    }

    public static FileLock b(String r4) {
        int r0 = d(r4);     // Catch: Exception -> L8
        if (nTryLock(r0) == true) goto L7;
        return null;
    L7:
        return new FileLock(r4, r0);
    L8:
        e = move-exception;
        throw new RuntimeException("try lock failed, file:" + r4 + " caused by:" + e.getMessage());
    }

    public static FileLock c(String r4) throws Exception {
        int r0 = d(r4);     // Catch: Exception -> L8
        if (nTryLock(r0) == true) goto L7;
        new FileLock(r4, r0).b();
        return null;
    L7:
        return new FileLock(r4, r0);
    L8:
        e = move-exception;
        throw new RuntimeException("try lock failed, file:" + r4 + " caused by:" + e.getMessage());
    }

    private static int d(String r2) throws Exception {
        Map<String, Integer> r0 = a;
        monitor-enter(r0);
        Integer r1 = r0.get(r2);     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        new File(r2).getParentFile().mkdirs();     // Catch: Throwable -> L10
        r1 = Integer.valueOf(nGetFD(r2));     // Catch: Throwable -> L10
        r0.put(r2, r1);     // Catch: Throwable -> L10
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1.intValue();
    L10:
        th = move-exception;
        throw th;
    }

    private static native int nGetFD(String r0) throws Exception;

    private static native void nLockFile(int r0) throws Exception;

    private static native void nLockFileSegment(int r0, int r1) throws Exception;

    private static native void nRelease(int r0) throws Exception;

    private static native boolean nTryLock(int r0) throws Exception;

    private static native void nUnlockFile(int r0) throws Exception;

    public final void a() {
        nUnlockFile(this.b);     // Catch: Exception -> L4
        return;
    L5:
        throw new RuntimeException("release lock failed，path:" + this.c);
    }

    public final void b() {
        Map<String, Integer> r0 = a;
        monitor-enter(r0);
        Integer r1 = r0.remove(this.c);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        nRelease(r1.intValue());     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("release lock failed, file:" + this.c + " caused by:" + e.getMessage());
    L11:
        th = move-exception;
        throw th;
    }
}
