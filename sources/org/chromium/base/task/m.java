package org.chromium.base.task;

import android.os.Process;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.TraceEvent;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class m implements k {
    private static final ReferenceQueue<Object> j = null;

    @GuardedBy
    private static final Set<b> k = null;
    private final o a;
    private final String b;
    private final int c;
    private volatile long d;
    protected final Runnable e;
    private final Object f;

    @GuardedBy
    private boolean g;

    @Nullable
    @GuardedBy
    private LinkedList<Runnable> h;

    @Nullable
    @GuardedBy
    private List<Pair<Runnable, Long>> i;

    interface a {
        void a(long r1);

        void b(long r1, Runnable r3, long r4, String r6);

        long c(int r1, int r2, boolean r3, boolean r4, byte r5, byte[] r6);
    }

    private static class b extends WeakReference<m> {
        final long a;

        b(m r3) {
            super(r3, m.b());
            this.a = m.c(r3);
        }

        void a() {
            n.d().a(this.a);
        }
    }

    static {
        j = new ReferenceQueue();
        k = new HashSet();
    }

    m(o r3) {
        this(r3, "TaskRunnerImpl", 0);
        d();
    }

    protected m(o r2, String r3, int r4) {
        this.e = new l(this);
        this.f = new Object();
        this.a = r2.e();
        this.b = r3 + ".PreNativeTask.run";
        this.c = r4;
    }

    static /* synthetic */ ReferenceQueue b() {
        return j;
    }

    static /* synthetic */ long c(m r2) {
        return r2.d;
    }

    private static void d() {
    L2:
        b r0 = (b) j.poll();
        if (r0 == null) goto L4;
        r0.a();
        Set<b> r1 = k;
        monitor-enter(r1);
        r1.remove(r0);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @GuardedBy
    private void f() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        if (PostTask.f(this) == true) goto L8;
        e();
        return;
    L8:
        this.h = new LinkedList();
        this.i = new ArrayList();
    }

    @Override // org.chromium.base.task.k
    public void a(Runnable r13, long r14) {
        if (this.d == 0) goto L6;
        n.d().b(this.d, r13, r14, r13.getClass().getName());
        return;
    L6:
        Object r0 = this.f;
        monitor-enter(r0);
        f();     // Catch: Throwable -> L19
        if (this.d == 0) goto L14;
        n.d().b(this.d, r13, r14, r13.getClass().getName());     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L14:
        if (r14 != 0) goto L16;
        this.h.add(r13);     // Catch: Throwable -> L19
        h();     // Catch: Throwable -> L19
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L16:
        Pair<Runnable, Long> r1 = new Pair(r13, Long.valueOf(r14));     // Catch: Throwable -> L19
        this.i.add(r1);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    void e() {
        a r0 = n.d();
        int r1 = this.c;
        o r2 = this.a;
        long r3 = r0.c(r1, r2.a, r2.b, r2.c, r2.d, r2.e);
        Object r4 = this.f;
        monitor-enter(r4);
        LinkedList<Runnable> r5 = this.h;     // Catch: Throwable -> L29
        if (r5 == null) goto L11;
        Iterator<Runnable> r6 = r5.iterator();     // Catch: Throwable -> L29
    L8:
        if (r6.hasNext() == false) goto L10;
        Runnable r11 = r6.next();     // Catch: Throwable -> L29
        n.d().b(r3, r11, 0, r11.getClass().getName());     // Catch: Throwable -> L29
        goto L8
    L10:
        this.h = null;     // Catch: Throwable -> L29
    L11:
        List<Pair<Runnable, Long>> r7 = this.i;     // Catch: Throwable -> L29
        if (r7 == null) goto L18;
        Iterator<Pair<Runnable, Long>> r8 = r7.iterator();     // Catch: Throwable -> L29
    L15:
        if (r8.hasNext() == false) goto L17;
        Pair<Runnable, Long> r9 = r8.next();     // Catch: Throwable -> L29
        n.d().b(r3, (Runnable) r9.first, ((Long) r9.second).longValue(), r9.getClass().getName());     // Catch: Throwable -> L29
        goto L15
    L17:
        this.i = null;     // Catch: Throwable -> L29
    L18:
        this.d = r3;     // Catch: Throwable -> L29
        monitor-exit(r4);     // Catch: Throwable -> L29
        Set<b> r10 = k;
        monitor-enter(r10);
        r10.add(new b(this));     // Catch: Throwable -> L26
        monitor-exit(r10);     // Catch: Throwable -> L26
        d();
        return;
    L26:
        th = move-exception;
        throw th;
    L29:
        th = move-exception;
        throw th;
    }

    protected void g() {
        TraceEvent r0 = TraceEvent.i(this.b);
        Object r1 = this.f;     // Catch: Throwable -> L27
        monitor-enter(r1);     // Catch: Throwable -> L27
        LinkedList<Runnable> r2 = this.h;     // Catch: Throwable -> L24
        if (r2 != null) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L24
        if (r0 == null) goto L38;
        r0.close();
        return;
    L38:
        return;
    L11:
        Runnable r3 = r2.poll();     // Catch: Throwable -> L24
        monitor-exit(r1);     // Catch: Throwable -> L24
        int r4 = this.a.a;     // Catch: Throwable -> L27
        if (r4 != 1) goto L16;
        Process.setThreadPriority(0);     // Catch: Throwable -> L27
    L20:
        r3.run();     // Catch: Throwable -> L27
        if (r0 == null) goto L39;
        r0.close();
        return;
    L39:
        return;
    L16:
        if (r4 == 2) goto L18;
        Process.setThreadPriority(10);     // Catch: Throwable -> L27
        goto L20
    L18:
        Process.setThreadPriority(-1);     // Catch: Throwable -> L27
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        if (r0 != null) goto L35;
    L33:
        throw th;
    L35:
        r0.close();     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        th.addSuppressed(th);
        goto L33
    }

    protected void h() {
        PostTask.b().execute(this.e);
    }
}
