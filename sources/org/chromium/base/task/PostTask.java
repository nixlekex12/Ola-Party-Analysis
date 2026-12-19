package org.chromium.base.task;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class PostTask {
    private static final Object a = null;

    @GuardedBy
    private static List<m> b;
    private static volatile boolean c;
    private static final Executor d = null;
    private static volatile Executor e;
    private static AtomicReferenceArray<j> f;

    interface a {
        void a(int r1, boolean r2, boolean r3, byte r4, byte[] r5, Runnable r6, long r7, String r9);
    }

    static {
        a = new Object();
        b = new ArrayList();
        d = new e();
        f = a();
    }

    public PostTask() {
    }

    private static AtomicReferenceArray<j> a() {
        AtomicReferenceArray<j> r0 = new AtomicReferenceArray(5);
        r0.set(0, new g());
        return r0;
    }

    static Executor b() {
        if (e == null) goto L7;
        return e;
    L7:
        return d;
    }

    private static j c(o r1) {
        return f.get(r1.d);
    }

    public static void d(o r10, Runnable r11, long r12) {
        if (c == true) goto L5;
    L8:
        c(r10).a(r10, r11, r12);
        return;
    L5:
        if (r10.f == true) goto L8;
        o r13 = r10.e();
        h.b().a(r13.a, r13.b, r13.c, r13.d, r13.e, r11, r12, r11.getClass().getName());
    }

    public static void e(o r2, Runnable r3) {
        d(r2, r3, 0);
    }

    static boolean f(m r2) {
        Object r0 = a;
        monitor-enter(r0);
        List<m> r1 = b;     // Catch: Throwable -> L12
        if (r1 == null) goto L7;
        r1.add(r2);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L12:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private static void onNativeSchedulerReady() {
        c = true;
        Object r0 = a;
        monitor-enter(r0);
        List<m> r1 = b;     // Catch: Throwable -> L11
        b = null;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        Iterator<m> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r2.next().e();
        goto L8
    L10:
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private static void onNativeSchedulerShutdownForTesting() {
        Object r0 = a;
        monitor-enter(r0);
        b = new ArrayList();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        c = false;
        f.set(0, new g());
        int r1 = 1;
    L8:
        if (r1 >= f.length()) goto L10;
        f.set(r1, null);
        r1 = r1 + 1;
        goto L8
    L10:
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
