package io.objectbox.query;

import io.objectbox.BoxStore;
import io.objectbox.annotation.apihint.Internal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
class k<T> implements io.objectbox.reactive.b<List<T>>, Runnable {
    private final Query<T> a;
    private final io.objectbox.a<T> b;
    private final Set<io.objectbox.reactive.a<List<T>>> c;
    private final Deque<io.objectbox.reactive.a<List<T>>> d;
    private volatile boolean f;
    private final b<T> g;
    private io.objectbox.reactive.a<Class<T>> h;
    private io.objectbox.reactive.d i;

    static /* synthetic */ class a {
    }

    private static class b<T> implements io.objectbox.reactive.a<List<T>> {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // io.objectbox.reactive.a
        public /* bridge */ /* synthetic */ void a(Object r1) {
            b((List) r1);
        }

        public void b(List<T> r1) {
        }
    }

    k(Query<T> r3, io.objectbox.a<T> r4) {
        this.c = new CopyOnWriteArraySet();
        this.d = new ArrayDeque();
        this.f = false;
        this.g = new b(null);
        this.a = r3;
        this.b = r4;
    }

    public static /* synthetic */ void d(k r0, Class r1) {
        r0.e(r1);
    }

    private /* synthetic */ void e(Class r1) {
        f();
    }

    private void g(io.objectbox.reactive.a<List<T>> r3) {
        Deque<io.objectbox.reactive.a<List<T>>> r0 = this.d;
        monitor-enter(r0);
        this.d.add(r3);     // Catch: Throwable -> L9
        if (this.f == true) goto L7;
        this.f = true;     // Catch: Throwable -> L9
        this.b.j().b0(this);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // io.objectbox.reactive.b
    public synchronized void a(io.objectbox.reactive.a<List<T>> r1, @Nullable Object r2) {
        monitor-enter(this);
        io.objectbox.reactive.c.a(this.c, r1);     // Catch: Throwable -> L8
        if (this.c.isEmpty() == false) goto L6;
        this.i.cancel();     // Catch: Throwable -> L8
        this.i = null;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // io.objectbox.reactive.b
    public synchronized void b(io.objectbox.reactive.a<List<T>> r2, @Nullable Object r3) {
        monitor-enter(this);
        BoxStore r4 = this.b.j();     // Catch: Throwable -> L16
        if (this.h != null) goto L7;
        this.h = new j(this);     // Catch: Throwable -> L16
    L7:
        if (this.c.isEmpty() == true) goto L9;
    L13:
        this.c.add(r2);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L9:
        if (this.i != null) goto L12;
        this.i = r4.j0(this.b.g()).h().g().e(this.h);     // Catch: Throwable -> L16
        goto L13
    L12:
        throw new IllegalStateException("Existing subscription found");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    @Override // io.objectbox.reactive.b
    public void c(io.objectbox.reactive.a<List<T>> r1, @Nullable Object r2) {
        g(r1);
    }

    void f() {
        g(this.g);
    }

    @Override // java.lang.Runnable
    public void run() {
    L38:
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L33
        Deque<io.objectbox.reactive.a<List<T>>> r2 = this.d;     // Catch: Throwable -> L33
        monitor-enter(r2);     // Catch: Throwable -> L33
        boolean r3 = false;
    L36:
        io.objectbox.reactive.a<List<T>> r4 = this.d.poll();     // Catch: Throwable -> L30
        if (r4 == null) goto L12;
        if (this.g.equals(r4) == true) goto L10;
        r1.add(r4);     // Catch: Throwable -> L30
        goto L36
    L10:
        r3 = true;
        goto L36
    L12:
        if (r3 == false) goto L14;
    L19:
        monitor-exit(r2);     // Catch: Throwable -> L30
        List<T> r5 = this.a.m();     // Catch: Throwable -> L33
        Iterator r6 = r1.iterator();     // Catch: Throwable -> L33
    L22:
        if (r6.hasNext() == false) goto L24;
        ((io.objectbox.reactive.a) r6.next()).a(r5);     // Catch: Throwable -> L33
        goto L22
    L24:
        if (r3 == false) goto L38;
        Iterator<io.objectbox.reactive.a<List<T>>> r7 = this.c.iterator();     // Catch: Throwable -> L33
    L27:
        if (r7.hasNext() == false) goto L38;
        r7.next().a(r5);     // Catch: Throwable -> L33
        goto L27
    L14:
        if (r1.isEmpty() == false) goto L19;
        this.f = false;     // Catch: Throwable -> L30
        monitor-exit(r2);     // Catch: Throwable -> L30
        this.f = false;
        return;
    L30:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        this.f = false;
        throw th;
    }
}
