package com.bumptech.glide.load.engine;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class i implements k, com.bumptech.glide.load.engine.cache.i.a, n.a {
    private static final boolean i = false;
    private final p a;
    private final m b;
    private final com.bumptech.glide.load.engine.cache.i c;
    private final b d;
    private final w e;
    private final c f;
    private final a g;
    private final com.bumptech.glide.load.engine.a h;

    @VisibleForTesting
    static class a {
        final DecodeJob.f a;
        final androidx.core.util.e<DecodeJob<?>> b;
        private int c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.i$a$a, reason: collision with other inner class name */
        class C0163a implements com.bumptech.glide.util.pool.a.d<DecodeJob<?>> {
            final /* synthetic */ a a;

            C0163a(a r1) {
                this.a = r1;
            }

            @Override // com.bumptech.glide.util.pool.a.d
            public /* bridge */ /* synthetic */ DecodeJob<?> a() {
                return b();
            }

            public DecodeJob<?> b() {
                a r1 = this.a;
                return new DecodeJob(r1.a, r1.b);
            }
        }

        a(DecodeJob.f r3) {
            this.b = com.bumptech.glide.util.pool.a.d(150, new C0163a(this));
            this.a = r3;
        }

        <R> DecodeJob<R> a(com.bumptech.glide.e r20, Object r21, l r22, com.bumptech.glide.load.c r23, int r24, int r25, Class<?> r26, Class<R> r27, Priority r28, h r29, Map<Class<?>, com.bumptech.glide.load.i<?>> r30, boolean r31, boolean r32, boolean r33, com.bumptech.glide.load.f r34, DecodeJob.b<R> r35) {
            DecodeJob r1 = (DecodeJob) com.bumptech.glide.util.l.d(this.b.a());
            int r2 = this.c;
            this.c = r2 + 1;
            return r1.s(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r2);
        }
    }

    @VisibleForTesting
    static class b {
        final com.bumptech.glide.load.engine.executor.a a;
        final com.bumptech.glide.load.engine.executor.a b;
        final com.bumptech.glide.load.engine.executor.a c;
        final com.bumptech.glide.load.engine.executor.a d;
        final k e;
        final n.a f;
        final androidx.core.util.e<j<?>> g;

        class a implements com.bumptech.glide.util.pool.a.d<j<?>> {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.bumptech.glide.util.pool.a.d
            public /* bridge */ /* synthetic */ j<?> a() {
                return b();
            }

            public j<?> b() {
                b r0 = this.a;
                return new j(r0.a, r0.b, r0.c, r0.d, r0.e, r0.f, r0.g);
            }
        }

        b(com.bumptech.glide.load.engine.executor.a r3, com.bumptech.glide.load.engine.executor.a r4, com.bumptech.glide.load.engine.executor.a r5, com.bumptech.glide.load.engine.executor.a r6, k r7, n.a r8) {
            this.g = com.bumptech.glide.util.pool.a.d(150, new a(this));
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
        }

        <R> j<R> a(com.bumptech.glide.load.c r8, boolean r9, boolean r10, boolean r11, boolean r12) {
            return ((j) com.bumptech.glide.util.l.d(this.g.a())).l(r8, r9, r10, r11, r12);
        }
    }

    private static class c implements DecodeJob.f {
        private final com.bumptech.glide.load.engine.cache.a.InterfaceC0158a a;
        private volatile com.bumptech.glide.load.engine.cache.a b;

        c(com.bumptech.glide.load.engine.cache.a.InterfaceC0158a r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.f
        public com.bumptech.glide.load.engine.cache.a a() {
            if (this.b != null) goto L17;
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L6:
            if (this.b != null) goto L9;
            this.b = this.a.build();     // Catch: Throwable -> L13
        L9:
            if (this.b != null) goto L11;
            this.b = new com.bumptech.glide.load.engine.cache.b();     // Catch: Throwable -> L13
        L11:
            monitor-exit(this);     // Catch: Throwable -> L13
        L17:
            return this.b;
        }
    }

    public class d {
        private final j<?> a;
        private final com.bumptech.glide.request.j b;
        final /* synthetic */ i c;

        d(i r1, com.bumptech.glide.request.j r2, j<?> r3) {
            this.c = r1;
            this.b = r2;
            this.a = r3;
        }

        public void a() {
            i r0 = this.c;
            monitor-enter(r0);
            this.a.r(this.b);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static {
        i = com.bumptech.glide.util.m.u("Engine", 2);
    }

    @VisibleForTesting
    i(com.bumptech.glide.load.engine.cache.i r12, com.bumptech.glide.load.engine.cache.a.InterfaceC0158a r13, com.bumptech.glide.load.engine.executor.a r14, com.bumptech.glide.load.engine.executor.a r15, com.bumptech.glide.load.engine.executor.a r16, com.bumptech.glide.load.engine.executor.a r17, p r18, m r19, com.bumptech.glide.load.engine.a r20, b r21, a r22, w r23, boolean r24) {
        this.c = r12;
        c r9 = new c(r13);
        this.f = r9;
        if (r20 != null) goto L5;
        com.bumptech.glide.load.engine.a r0 = new com.bumptech.glide.load.engine.a(r24);
    L6:
        this.h = r0;
        r0.f(this);
        if (r19 != null) goto L9;
        m r1 = new m();
    L10:
        this.b = r1;
        if (r18 != null) goto L13;
        p r2 = new p();
    L14:
        this.a = r2;
        if (r21 != null) goto L17;
        b r10 = new b(r14, r15, r16, r17, this, this);
    L18:
        this.d = r10;
        if (r22 != null) goto L21;
        a r3 = new a(r9);
    L22:
        this.g = r3;
        if (r23 != null) goto L25;
        w r4 = new w();
    L26:
        this.e = r4;
        r12.e(this);
        return;
    L25:
        r4 = r23;
        goto L26
    L21:
        r3 = r22;
        goto L22
    L17:
        r10 = r21;
        goto L18
    L13:
        r2 = r18;
        goto L14
    L9:
        r1 = r19;
        goto L10
    L5:
        r0 = r20;
        goto L6
    }

    public i(com.bumptech.glide.load.engine.cache.i r15, com.bumptech.glide.load.engine.cache.a.InterfaceC0158a r16, com.bumptech.glide.load.engine.executor.a r17, com.bumptech.glide.load.engine.executor.a r18, com.bumptech.glide.load.engine.executor.a r19, com.bumptech.glide.load.engine.executor.a r20, boolean r21) {
        this(r15, r16, r17, r18, r19, r20, null, null, null, null, null, null, r21);
    }

    private boolean e(@Nullable n<?> r6) {
        if (r6 != null) goto L5;
        return true;
    L5:
        Object r0 = r6.get();
        if ((r0 instanceof Bitmap) == false) goto L22;
        boolean r1 = ((Bitmap) r0).isRecycled();
        if (r1 == true) goto L24;
    L21:
        return r1;
    L24:
        r6.f();     // Catch: IllegalStateException -> L11
    L11:
        e = move-exception;
        com.hiyo.hgimage.glide.k r2 = RuntimeContextKt.c();
        if (r2 == null) goto L21;
        com.hiyo.hgimage.glide.j r3 = r2.logger();
        if (r3 == null) goto L18;
        r3.error("Engine", "release resource exception", e);
    L18:
        if (r2.a() == false) goto L21;
        throw e;
    L22:
        return false;
    }

    private n<?> g(com.bumptech.glide.load.c r8) {
        t<?> r2 = this.c.d(r8);
        if (r2 != null) goto L6;
        return null;
    L6:
        if ((r2 instanceof n) == false) goto L9;
        return (n) r2;
    L9:
        return new n(r2, true, true, r8, this);
    }

    @Nullable
    private n<?> i(com.bumptech.glide.load.c r2) {
        n<?> r3 = this.h.e(r2);
        if (r3 == null) goto L5;
        r3.c();
    L5:
        return r3;
    }

    private n<?> j(com.bumptech.glide.load.c r3) {
        n<?> r0 = g(r3);
        if (r0 == null) goto L5;
        r0.c();
        this.h.a(r3, r0);
    L5:
        return r0;
    }

    @Nullable
    private n<?> k(l r2, boolean r3, long r4) {
        if (r3 == true) goto L5;
        return null;
    L5:
        n<?> r5 = i(r2);
        if (r5 != null) goto L8;
        n<?> r6 = j(r2);
        if (r6 != null) goto L14;
        return null;
    L14:
        if (i == false) goto L16;
        l("Loaded resource from cache", r4, r2);
    L16:
        return r6;
    L8:
        if (i == false) goto L10;
        l("Loaded resource from active resources", r4, r2);
    L10:
        return r5;
    }

    private static void l(String r0, long r1, com.bumptech.glide.load.c r3) {
    }

    private <R> d n(com.bumptech.glide.e r21, Object r22, com.bumptech.glide.load.c r23, int r24, int r25, Class<?> r26, Class<R> r27, Priority r28, h r29, Map<Class<?>, com.bumptech.glide.load.i<?>> r30, boolean r31, boolean r32, com.bumptech.glide.load.f r33, boolean r34, boolean r35, boolean r36, boolean r37, com.bumptech.glide.request.j r38, Executor r39, l r40, long r41) {
        j<?> r3 = this.a.a(r40, r37);
        if (r3 == null) goto L9;
        r3.a(r38, r39);
        if (i == false) goto L8;
        l("Added to existing load", r41, r40);
    L8:
        return new d(this, r38, r3);
    L9:
        j<R> r11 = this.d.a(r40, r34, r35, r36, r37);
        DecodeJob<R> r4 = this.g.a(r21, r22, r40, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r37, r33, r11);
        this.a.c(r40, r11);
        r11.a(r38, r39);
        r11.s(r4);
        if (i == false) goto L13;
        l("Started new load", r41, r40);
    L13:
        return new d(this, r38, r11);
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void a(j<?> r2, com.bumptech.glide.load.c r3, n<?> r4) {
        monitor-enter(this);
        if (r4 != null) goto L13;
    L7:
        this.a.d(r3, r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    L13:
        if (r4.e() == false) goto L7;
        this.h.a(r3, r4);     // Catch: Throwable -> L10
        goto L7
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void b(j<?> r2, com.bumptech.glide.load.c r3) {
        monitor-enter(this);
        this.a.d(r3, r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.n.a
    public void c(com.bumptech.glide.load.c r2, n<?> r3) {
        this.h.d(r2);
        if (r3.e() == false) goto L5;
        this.c.b(r2, r3);
        return;
    L5:
        this.e.a(r3, false);
    }

    @Override // com.bumptech.glide.load.engine.cache.i.a
    public void d(@NonNull t<?> r3) {
        this.e.a(r3, true);
    }

    public void f() {
        this.f.a().clear();
    }

    public <R> d h(com.bumptech.glide.e r25, Object r26, com.bumptech.glide.load.c r27, int r28, int r29, Class<?> r30, Class<R> r31, Priority r32, h r33, Map<Class<?>, com.bumptech.glide.load.i<?>> r34, boolean r35, boolean r36, com.bumptech.glide.load.f r37, boolean r38, boolean r39, boolean r40, boolean r41, com.bumptech.glide.request.j r42, Executor r43) {
        if (i == false) goto L5;
        long r0 = com.bumptech.glide.util.g.b();
    L6:
        long r13 = r0;
        l r1 = this.b.a(r26, r27, r28, r29, r34, r30, r31, r37);
        monitor-enter(this);
        n<?> r2 = k(r1, r38, r13);     // Catch: Throwable -> L19
        if (e(r2) == false) goto L12;
        r2 = null;
    L12:
        if (r2 != null) goto L16;
        d r3 = n(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r1, r13);     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return r3;
    L16:
        monitor-exit(this);     // Catch: Throwable -> L19
        r42.d(r2, DataSource.MEMORY_CACHE, false, null);
        return null;
    L19:
        th = move-exception;
        throw th;
    L5:
        r0 = 0;
        goto L6
    }

    public void m(t<?> r2) {
        if ((r2 instanceof n) == false) goto L7;
        ((n) r2).f();
        return;
    L7:
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }
}
