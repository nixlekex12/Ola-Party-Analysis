package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import javax.annotation.Nullable;
import org.greenrobot.essentials.collections.MultimapSet;

/* JADX INFO: loaded from: classes10.dex */
@Internal
class g implements io.objectbox.reactive.b<Class>, Runnable {
    final BoxStore a;
    final MultimapSet<Integer, io.objectbox.reactive.a<Class>> b;
    private final Deque<a> c;
    volatile boolean d;

    private static class a {

        @Nullable
        private final io.objectbox.reactive.a<Class> a;
        private final int[] b;

        a(@Nullable io.objectbox.reactive.a<Class> r1, int[] r2) {
            this.a = r1;
            this.b = r2;
        }

        static /* synthetic */ int[] a(a r0) {
            return r0.b;
        }

        static /* synthetic */ io.objectbox.reactive.a b(a r0) {
            return r0.a;
        }
    }

    g(BoxStore r2) {
        this.b = MultimapSet.i(MultimapSet.SetType.THREAD_SAFE);
        this.c = new ArrayDeque();
        this.a = r2;
    }

    private void d(Class r4) {
        RuntimeException r0 = new RuntimeException("Observer failed while processing data for " + r4 + ". Consider using an ErrorObserver");
        r0.printStackTrace();
        throw r0;
    }

    private void f(@Nullable io.objectbox.reactive.a<Class> r4, int[] r5) {
        Deque<a> r0 = this.c;
        monitor-enter(r0);
        this.c.add(new a(r4, r5));     // Catch: Throwable -> L9
        if (this.d == true) goto L7;
        this.d = true;     // Catch: Throwable -> L9
        this.a.b0(this);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void g(io.objectbox.reactive.a<Class> r2, int r3) {
        io.objectbox.reactive.c.a(this.b.d(Integer.valueOf(r3)), r2);
    }

    @Override // io.objectbox.reactive.b
    public void a(io.objectbox.reactive.a<Class> r4, @Nullable Object r5) {
        if (r5 == null) goto L4;
        g(r4, this.a.K((Class) r5));
        return;
    L4:
        int[] r6 = this.a.s();
        int r0 = r6.length;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L9;
        g(r4, r6[r1]);
        r1 = r1 + 1;
        goto L5
    }

    @Override // io.objectbox.reactive.b
    public void b(io.objectbox.reactive.a<Class> r5, @Nullable Object r6) {
        if (r6 != null) goto L6;
        int[] r7 = this.a.s();
        int r0 = r7.length;
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L9;
        int r2 = r7[r1];
        this.b.g(Integer.valueOf(r2), r5);
        r1 = r1 + 1;
        goto L4
    L9:
        return;
    L6:
        int r8 = this.a.K((Class) r6);
        this.b.g(Integer.valueOf(r8), r5);
    }

    @Override // io.objectbox.reactive.b
    public void c(io.objectbox.reactive.a<Class> r4, @Nullable Object r5) {
        if (r5 == null) goto L4;
        int[] r0 = {this.a.K((Class) r5)};
    L5:
        f(r4, r0);
        return;
    L4:
        r0 = this.a.s();
        goto L5
    }

    void e(int[] r2) {
        f(null, r2);
    }

    @Override // java.lang.Runnable
    public void run() {
    L38:
        Deque<a> r1 = this.c;     // Catch: Throwable -> L33
        monitor-enter(r1);     // Catch: Throwable -> L33
        a r2 = this.c.pollFirst();     // Catch: Throwable -> L30
        if (r2 == null) goto L7;
        monitor-exit(r1);     // Catch: Throwable -> L30
        int[] r3 = a.a(r2);     // Catch: Throwable -> L33
        int r4 = r3.length;     // Catch: Throwable -> L33
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L38;
        int r6 = r3[r5];     // Catch: Throwable -> L33
        if (a.b(r2) == null) goto L17;
        Collection r7 = Collections.singletonList(a.b(r2));     // Catch: Throwable -> L33
    L18:
        if (r7 != null) goto L20;
    L29:
        r5 = r5 + 1;
        goto L13
    L20:
        if (r7.isEmpty() == true) goto L29;
        Class<?> r8 = this.a.B(r6);     // Catch: Throwable -> L33
        Iterator r9 = r7.iterator();     // Catch: RuntimeException -> L28 Throwable -> L33
    L25:
        if (r9.hasNext() == false) goto L29;
        ((io.objectbox.reactive.a) r9.next()).a(r8);     // Catch: RuntimeException -> L28 Throwable -> L33
    L28:
        d(r8);     // Catch: Throwable -> L33
        goto L29
    L17:
        r7 = this.b.d(Integer.valueOf(r6));     // Catch: Throwable -> L33
        goto L18
    L7:
        this.d = false;     // Catch: Throwable -> L30
        monitor-exit(r1);     // Catch: Throwable -> L30
        this.d = false;
        return;
    L30:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        this.d = false;
        throw th;
    }
}
