package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class j<R> implements DecodeJob.b<R>, com.bumptech.glide.util.pool.a.f {
    private static final c B = null;
    private boolean A;
    final e a;
    private final com.bumptech.glide.util.pool.c b;
    private final n.a c;
    private final androidx.core.util.e<j<?>> d;
    private final c f;
    private final k g;
    private final com.bumptech.glide.load.engine.executor.a h;
    private final com.bumptech.glide.load.engine.executor.a i;
    private final com.bumptech.glide.load.engine.executor.a j;
    private final com.bumptech.glide.load.engine.executor.a k;
    private final AtomicInteger l;
    private com.bumptech.glide.load.c m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private t<?> r;
    DataSource s;
    s t;
    private boolean u;
    GlideException v;
    private boolean w;
    n<?> x;
    private DecodeJob<R> y;
    private volatile boolean z;

    private class a implements Runnable {
        private final com.bumptech.glide.request.j a;
        final /* synthetic */ j b;

        a(j r1, com.bumptech.glide.request.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.a.i();
            monitor-enter(r0);
            j r1 = this.b;     // Catch: Throwable -> L16
            monitor-enter(r1);     // Catch: Throwable -> L16
        L13:
            th = move-exception;
            throw th;     // Catch: Throwable -> L16
        L7:
            if (this.b.a.b(this.a) == false) goto L9;
            this.b.b(this.a);     // Catch: Throwable -> L13
        L9:
            this.b.i();     // Catch: Throwable -> L13
            monitor-exit(r1);     // Catch: Throwable -> L13
            monitor-exit(r0);     // Catch: Throwable -> L16
            return;
        L16:
            th = move-exception;
            throw th;
        }
    }

    private class b implements Runnable {
        private final com.bumptech.glide.request.j a;
        final /* synthetic */ j b;

        b(j r1, com.bumptech.glide.request.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.a.i();
            monitor-enter(r0);
            j r1 = this.b;     // Catch: Throwable -> L16
            monitor-enter(r1);     // Catch: Throwable -> L16
        L13:
            th = move-exception;
            throw th;     // Catch: Throwable -> L16
        L7:
            if (this.b.a.b(this.a) == false) goto L9;
            this.b.x.c();     // Catch: Throwable -> L13
            this.b.g(this.a);     // Catch: Throwable -> L13
            this.b.r(this.a);     // Catch: Throwable -> L13
        L9:
            this.b.i();     // Catch: Throwable -> L13
            monitor-exit(r1);     // Catch: Throwable -> L13
            monitor-exit(r0);     // Catch: Throwable -> L16
            return;
        L16:
            th = move-exception;
            throw th;
        }
    }

    @VisibleForTesting
    static class c {
        c() {
        }

        public <R> n<R> a(t<R> r8, boolean r9, com.bumptech.glide.load.c r10, n.a r11) {
            return new n(r8, r9, true, r10, r11);
        }
    }

    static final class d {
        final com.bumptech.glide.request.j a;
        final Executor b;

        d(com.bumptech.glide.request.j r1, Executor r2) {
            this.a = r1;
            this.b = r2;
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof d) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((d) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    static final class e implements Iterable<d> {
        private final List<d> a;

        e() {
            this(new ArrayList(2));
        }

        e(List<d> r1) {
            this.a = r1;
        }

        private static d d(com.bumptech.glide.request.j r2) {
            return new d(r2, com.bumptech.glide.util.e.a());
        }

        void a(com.bumptech.glide.request.j r3, Executor r4) {
            this.a.add(new d(r3, r4));
        }

        boolean b(com.bumptech.glide.request.j r2) {
            return this.a.contains(d(r2));
        }

        e c() {
            return new e(new ArrayList(this.a));
        }

        void clear() {
            this.a.clear();
        }

        void e(com.bumptech.glide.request.j r2) {
            this.a.remove(d(r2));
        }

        boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.a.iterator();
        }

        int size() {
            return this.a.size();
        }
    }

    static {
        B = new c();
    }

    j(com.bumptech.glide.load.engine.executor.a r10, com.bumptech.glide.load.engine.executor.a r11, com.bumptech.glide.load.engine.executor.a r12, com.bumptech.glide.load.engine.executor.a r13, k r14, n.a r15, androidx.core.util.e<j<?>> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, B);
    }

    @VisibleForTesting
    j(com.bumptech.glide.load.engine.executor.a r2, com.bumptech.glide.load.engine.executor.a r3, com.bumptech.glide.load.engine.executor.a r4, com.bumptech.glide.load.engine.executor.a r5, k r6, n.a r7, androidx.core.util.e<j<?>> r8, c r9) {
        this.a = new e();
        this.b = com.bumptech.glide.util.pool.c.a();
        this.l = new AtomicInteger();
        this.h = r2;
        this.i = r3;
        this.j = r4;
        this.k = r5;
        this.g = r6;
        this.c = r7;
        this.d = r8;
        this.f = r9;
    }

    private com.bumptech.glide.load.engine.executor.a j() {
        if (this.o == false) goto L6;
        return this.j;
    L6:
        if (this.p == false) goto L9;
        return this.k;
    L9:
        return this.i;
    }

    private boolean m() {
        if (this.w == false) goto L5;
    L10:
        return true;
    L5:
        if (this.u == true) goto L10;
        if (this.z == true) goto L10;
        return false;
    }

    private synchronized void q() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.m == null) goto L9;
        this.a.clear();     // Catch: Throwable -> L10
        this.m = null;     // Catch: Throwable -> L10
        this.x = null;     // Catch: Throwable -> L10
        this.r = null;     // Catch: Throwable -> L10
        this.w = false;     // Catch: Throwable -> L10
        this.z = false;     // Catch: Throwable -> L10
        this.u = false;     // Catch: Throwable -> L10
        this.A = false;     // Catch: Throwable -> L10
        this.y.B(false);     // Catch: Throwable -> L10
        this.y = null;     // Catch: Throwable -> L10
        this.v = null;     // Catch: Throwable -> L10
        this.s = null;     // Catch: Throwable -> L10
        this.t = null;     // Catch: Throwable -> L10
        this.d.b(this);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L9:
        throw new IllegalArgumentException();     // Catch: Throwable -> L10
    }

    synchronized void a(com.bumptech.glide.request.j r3, Executor r4) {
        monitor-enter(this);
        this.b.c();     // Catch: Throwable -> L17
        this.a.a(r3, r4);     // Catch: Throwable -> L17
        boolean r1 = true;
        if (this.u == false) goto L8;
        k(1);     // Catch: Throwable -> L17
        Runnable r0 = new b(this, r3);     // Catch: Throwable -> L17
    L6:
        r4.execute(r0);     // Catch: Throwable -> L17
    L15:
        monitor-exit(this);
        return;
    L8:
        if (this.w == false) goto L11;
        k(1);     // Catch: Throwable -> L17
        r0 = new a(this, r3);     // Catch: Throwable -> L17
        goto L6
    L11:
        if (this.z == false) goto L14;
        r1 = false;
    L14:
        com.bumptech.glide.util.l.a(r1, "Cannot add callbacks to a cancelled EngineJob");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @GuardedBy
    void b(com.bumptech.glide.request.j r2) {
        r2.c(this.v);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw new CallbackException(th);
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(GlideException r1) {
        monitor-enter(this);
        this.v = r1;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        n();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void d(t<R> r1, DataSource r2, boolean r3, s r4) {
        monitor-enter(this);
        this.r = r1;     // Catch: Throwable -> L7
        this.s = r2;     // Catch: Throwable -> L7
        this.A = r3;     // Catch: Throwable -> L7
        this.t = r4;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        o();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void e(DecodeJob<?> r2) {
        j().execute(r2);
    }

    @Override // com.bumptech.glide.util.pool.a.f
    @NonNull
    public com.bumptech.glide.util.pool.c f() {
        return this.b;
    }

    @GuardedBy
    void g(com.bumptech.glide.request.j r5) {
        r5.d(this.x, this.s, this.A, this.t);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw new CallbackException(th);
    }

    void h() {
        if (m() == false) goto L5;
        return;
    L5:
        this.z = true;
        this.y.cancel();
        this.g.b(this, this.m);
    }

    void i() {
        monitor-enter(this);
        this.b.c();     // Catch: Throwable -> L15
        com.bumptech.glide.util.l.a(m(), "Not yet complete!");     // Catch: Throwable -> L15
        int r0 = this.l.decrementAndGet();     // Catch: Throwable -> L15
        if (r0 < 0) goto L6;
        boolean r1 = true;
    L7:
        com.bumptech.glide.util.l.a(r1, "Can't decrement below 0");     // Catch: Throwable -> L15
        if (r0 != 0) goto L10;
        n<?> r2 = this.x;     // Catch: Throwable -> L15
        q();     // Catch: Throwable -> L15
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r2 == null) goto L20;
        r2.f();
        return;
    L20:
        return;
    L10:
        r2 = null;
        goto L11
    L6:
        r1 = false;
    L15:
        th = move-exception;
        throw th;
    }

    synchronized void k(int r3) {
        monitor-enter(this);
        com.bumptech.glide.util.l.a(m(), "Not yet complete!");     // Catch: Throwable -> L10
        if (this.l.getAndAdd(r3) != 0) goto L8;
        n<?> r4 = this.x;     // Catch: Throwable -> L10
        if (r4 == null) goto L8;
        r4.c();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    synchronized j<R> l(com.bumptech.glide.load.c r1, boolean r2, boolean r3, boolean r4, boolean r5) {
        monitor-enter(this);
        this.m = r1;     // Catch: Throwable -> L6
        this.n = r2;     // Catch: Throwable -> L6
        this.o = r3;     // Catch: Throwable -> L6
        this.p = r4;     // Catch: Throwable -> L6
        this.q = r5;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    void n() {
        monitor-enter(this);
        this.b.c();     // Catch: Throwable -> L24
        if (this.z == false) goto L9;
        q();     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L9:
        if (this.a.isEmpty() == true) goto L23;
        if (this.w == true) goto L21;
        this.w = true;     // Catch: Throwable -> L24
        com.bumptech.glide.load.c r1 = this.m;     // Catch: Throwable -> L24
        e r2 = this.a.c();     // Catch: Throwable -> L24
        k(r2.size() + 1);     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        this.g.a(this, r1, null);
        Iterator<d> r0 = r2.iterator();
    L16:
        if (r0.hasNext() == false) goto L18;
        d r3 = r0.next();
        r3.b.execute(new a(this, r3.a));
        goto L16
    L18:
        i();
        return;
    L21:
        throw new IllegalStateException("Already failed once");     // Catch: Throwable -> L24
    L23:
        throw new IllegalStateException("Received an exception without any callbacks to notify");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        monitor-enter(this);
        this.b.c();     // Catch: Throwable -> L24
        if (this.z == false) goto L9;
        this.r.a();     // Catch: Throwable -> L24
        q();     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L9:
        if (this.a.isEmpty() == true) goto L23;
        if (this.u == true) goto L21;
        this.x = this.f.a(this.r, this.n, this.m, this.c);     // Catch: Throwable -> L24
        this.u = true;     // Catch: Throwable -> L24
        e r1 = this.a.c();     // Catch: Throwable -> L24
        k(r1.size() + 1);     // Catch: Throwable -> L24
        com.bumptech.glide.load.c r0 = this.m;     // Catch: Throwable -> L24
        n<?> r2 = this.x;     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        this.g.a(this, r0, r2);
        Iterator<d> r3 = r1.iterator();
    L16:
        if (r3.hasNext() == false) goto L18;
        d r4 = r3.next();
        r4.b.execute(new b(this, r4.a));
        goto L16
    L18:
        i();
        return;
    L21:
        throw new IllegalStateException("Already have resource");     // Catch: Throwable -> L24
    L23:
        throw new IllegalStateException("Received a resource without any callbacks to notify");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    boolean p() {
        return this.q;
    }

    synchronized void r(com.bumptech.glide.request.j r2) {
        monitor-enter(this);
        this.b.c();     // Catch: Throwable -> L18
        this.a.e(r2);     // Catch: Throwable -> L18
        if (this.a.isEmpty() == false) goto L16;
        h();     // Catch: Throwable -> L18
        if (this.u == false) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == false) goto L16;
        if (this.l.get() != 0) goto L16;
        q();     // Catch: Throwable -> L18
        goto L16
    L8:
        if (this.w == true) goto L11;
        r3 = false;
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public synchronized void s(DecodeJob<R> r2) {
        monitor-enter(this);
        this.y = r2;     // Catch: Throwable -> L10
        if (r2.H() == false) goto L6;
        com.bumptech.glide.load.engine.executor.a r0 = this.h;     // Catch: Throwable -> L10
    L7:
        r0.execute(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r0 = j();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
