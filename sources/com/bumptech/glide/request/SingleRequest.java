package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.util.m;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class SingleRequest<R> implements e, com.bumptech.glide.request.target.j, j {
    private static final boolean E = false;

    @GuardedBy
    private int A;

    @GuardedBy
    private int B;

    @GuardedBy
    private boolean C;

    @Nullable
    private RuntimeException D;
    private int a;

    @Nullable
    private final String b;
    private final com.bumptech.glide.util.pool.c c;
    private final Object d;

    @Nullable
    private final h<R> e;
    private final RequestCoordinator f;
    private final Context g;
    private final com.bumptech.glide.e h;

    @Nullable
    private final Object i;
    private final Class<R> j;
    private final a<?> k;
    private final int l;
    private final int m;
    private final Priority n;
    private final com.bumptech.glide.request.target.k<R> o;

    @Nullable
    private final List<h<R>> p;
    private final com.bumptech.glide.request.transition.g<? super R> q;
    private final Executor r;

    @GuardedBy
    private t<R> s;

    @GuardedBy
    private com.bumptech.glide.load.engine.i.d t;

    @GuardedBy
    private long u;
    private volatile com.bumptech.glide.load.engine.i v;

    @GuardedBy
    private Status w;

    @Nullable
    @GuardedBy
    private Drawable x;

    @Nullable
    @GuardedBy
    private Drawable y;

    @Nullable
    @GuardedBy
    private Drawable z;

    private static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status CLEARED = null;
        public static final Status COMPLETE = null;
        public static final Status FAILED = null;
        public static final Status PENDING = null;
        public static final Status RUNNING = null;
        public static final Status WAITING_FOR_SIZE = null;

        static {
            Status r0 = new Status("PENDING", 0);
            PENDING = r0;
            Status r1 = new Status("RUNNING", 1);
            RUNNING = r1;
            Status r3 = new Status("WAITING_FOR_SIZE", 2);
            WAITING_FOR_SIZE = r3;
            Status r5 = new Status("COMPLETE", 3);
            COMPLETE = r5;
            Status r7 = new Status("FAILED", 4);
            FAILED = r7;
            Status r9 = new Status("CLEARED", 5);
            CLEARED = r9;
            $VALUES = new Status[]{r0, r1, r3, r5, r7, r9};
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    static {
        E = m.u("GlideRequest", 2);
    }

    private SingleRequest(Context r4, com.bumptech.glide.e r5, @NonNull Object r6, @Nullable Object r7, Class<R> r8, a<?> r9, int r10, int r11, Priority r12, com.bumptech.glide.request.target.k<R> r13, @Nullable h<R> r14, @Nullable List<h<R>> r15, RequestCoordinator r16, com.bumptech.glide.load.engine.i r17, com.bumptech.glide.request.transition.g<? super R> r18, Executor r19) {
        if (E == false) goto L5;
        String r1 = String.valueOf(super.hashCode());
    L6:
        this.b = r1;
        this.c = com.bumptech.glide.util.pool.c.a();
        this.d = r6;
        this.g = r4;
        this.h = r5;
        this.i = r7;
        this.j = r8;
        this.k = r9;
        this.l = r10;
        this.m = r11;
        this.n = r12;
        this.o = r13;
        this.e = r14;
        this.p = r15;
        this.f = r16;
        this.v = r17;
        this.q = r18;
        this.r = r19;
        this.w = Status.PENDING;
        if (this.D == null) goto L9;
        return;
    L9:
        if (r5.g().a(com.bumptech.glide.d.b.class) == false) goto L13;
        this.D = new RuntimeException("Glide request origin trace");
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @GuardedBy
    private void A(t<R> r15, R r16, DataSource r17, boolean r18, s r19) {
        boolean r0 = s();
        this.w = Status.COMPLETE;
        this.s = r15;
        this.h.h();
        boolean r9 = true;
        this.C = true;
        List<h<R>> r2 = this.p;     // Catch: Throwable -> L21
        if (r2 == null) goto L9;
        Iterator<h<R>> r11 = r2.iterator();     // Catch: Throwable -> L21
        boolean r12 = false;
    L7:
        if (r11.hasNext() == false) goto L10;
        h<R> r13 = r11.next();     // Catch: Throwable -> L21
        r12 = r12 | r13.c(r16, this.i, this.o, r17, r0, r19);     // Catch: Throwable -> L21
        r13.j(r16, this.i, this.o, r17, r0);     // Catch: Throwable -> L21
    L10:
        h<R> r3 = this.e;     // Catch: Throwable -> L21
        if (r3 != null) goto L13;
    L15:
        r9 = false;
    L17:
        if ((r12 | r9) == true) goto L19;
        com.bumptech.glide.request.transition.f<? super R> r1 = this.q.a(r17, r0);     // Catch: Throwable -> L21
        this.o.e(r16, r1);     // Catch: Throwable -> L21
    L19:
        this.C = false;
        x();
        com.bumptech.glide.util.pool.b.f("GlideRequest", this.a);
        return;
    L13:
        if (r3.j(r16, this.i, this.o, r17, r0) == false) goto L15;
    L9:
        r12 = false;
    L21:
        th = move-exception;
        this.C = false;
        throw th;
    }

    @GuardedBy
    private void B() {
        if (l() == true) goto L5;
        return;
    L5:
        Drawable r0 = null;
        if (this.i != null) goto L8;
        r0 = q();
    L8:
        if (r0 != null) goto L10;
        r0 = p();
    L10:
        if (r0 != null) goto L12;
        r0 = r();
    L12:
        this.o.i(r0);
    }

    @GuardedBy
    private void j() {
        if (this.C == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    @GuardedBy
    private boolean k() {
        RequestCoordinator r0 = this.f;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.j(this) == true) goto L8;
        return false;
    }

    @GuardedBy
    private boolean l() {
        RequestCoordinator r0 = this.f;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.d(this) == true) goto L8;
        return false;
    }

    @GuardedBy
    private boolean m() {
        RequestCoordinator r0 = this.f;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.f(this) == true) goto L8;
        return false;
    }

    @GuardedBy
    private void n() {
        j();
        this.c.c();
        this.o.b(this);
        com.bumptech.glide.load.engine.i.d r0 = this.t;
        if (r0 == null) goto L6;
        r0.a();
        this.t = null;
        return;
    }

    private void o(Object r4) {
        List<h<R>> r0 = this.p;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<h<R>> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        h<R> r2 = r1.next();
        if ((r2 instanceof c) == false) goto L7;
        ((c) r2).a(r4);
        goto L7
    }

    @GuardedBy
    private Drawable p() {
        if (this.x != null) goto L10;
        Drawable r0 = this.k.p();
        this.x = r0;
        if (r0 != null) goto L10;
        if (this.k.o() <= 0) goto L10;
        this.x = t(this.k.o());
    L10:
        return this.x;
    }

    @GuardedBy
    private Drawable q() {
        if (this.z != null) goto L10;
        Drawable r0 = this.k.q();
        this.z = r0;
        if (r0 != null) goto L10;
        if (this.k.r() <= 0) goto L10;
        this.z = t(this.k.r());
    L10:
        return this.z;
    }

    @GuardedBy
    private Drawable r() {
        if (this.y != null) goto L10;
        Drawable r0 = this.k.w();
        this.y = r0;
        if (r0 != null) goto L10;
        if (this.k.x() <= 0) goto L10;
        this.y = t(this.k.x());
    L10:
        return this.y;
    }

    @GuardedBy
    private boolean s() {
        RequestCoordinator r0 = this.f;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.getRoot().a() == false) goto L8;
        return false;
    }

    @GuardedBy
    private Drawable t(@DrawableRes int r3) {
        if (this.k.C() == null) goto L5;
        Resources.Theme r0 = this.k.C();
    L7:
        return com.bumptech.glide.load.resource.drawable.a.a(this.h, r3, r0);
    L5:
        r0 = this.g.getTheme();
        goto L7
    }

    private void u(String r1) {
    }

    private static int v(int r1, float r2) {
        if (r1 != Integer.MIN_VALUE) goto L6;
        return r1;
    L6:
        return Math.round(r2 * r1);
    }

    @GuardedBy
    private void w() {
        RequestCoordinator r0 = this.f;
        if (r0 == null) goto L6;
        r0.i(this);
        return;
    }

    @GuardedBy
    private void x() {
        RequestCoordinator r0 = this.f;
        if (r0 == null) goto L6;
        r0.c(this);
        return;
    }

    public static <R> SingleRequest<R> y(Context r18, com.bumptech.glide.e r19, Object r20, Object r21, Class<R> r22, a<?> r23, int r24, int r25, Priority r26, com.bumptech.glide.request.target.k<R> r27, h<R> r28, @Nullable List<h<R>> r29, RequestCoordinator r30, com.bumptech.glide.load.engine.i r31, com.bumptech.glide.request.transition.g<? super R> r32, Executor r33) {
        return new SingleRequest(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33);
    }

    private void z(GlideException r9, int r10) {
        this.c.c();
        Object r0 = this.d;
        monitor-enter(r0);
        r9.setOrigin(this.D);     // Catch: Throwable -> L33
        int r1 = this.h.h();     // Catch: Throwable -> L33
        if (r1 > r10) goto L9;
        Log.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + "x" + this.B + "]", r9);     // Catch: Throwable -> L33
        if (r1 > 4) goto L9;
        r9.logRootCauses("Glide");     // Catch: Throwable -> L33
    L9:
        this.t = null;     // Catch: Throwable -> L33
        this.w = Status.FAILED;     // Catch: Throwable -> L33
        boolean r11 = true;
        this.C = true;     // Catch: Throwable -> L33
        List<h<R>> r2 = this.p;     // Catch: Throwable -> L30
        if (r2 == null) goto L17;
        Iterator<h<R>> r3 = r2.iterator();     // Catch: Throwable -> L30
        boolean r4 = false;
    L15:
        if (r3.hasNext() == false) goto L18;
        r4 = r4 | r3.next().f(r9, this.i, this.o, s());     // Catch: Throwable -> L30
    L18:
        h<R> r5 = this.e;     // Catch: Throwable -> L30
        if (r5 != null) goto L21;
    L23:
        r11 = false;
    L25:
        if ((r4 | r11) == true) goto L27;
        B();     // Catch: Throwable -> L30
    L27:
        this.C = false;     // Catch: Throwable -> L33
        w();     // Catch: Throwable -> L33
        com.bumptech.glide.util.pool.b.f("GlideRequest", this.a);     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L21:
        if (r5.f(r9, this.i, this.o, s()) == false) goto L23;
    L17:
        r4 = false;
    L30:
        th = move-exception;
        this.C = false;     // Catch: Throwable -> L33
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.e
    public boolean a() {
        Object r0 = this.d;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.w != Status.COMPLETE) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        Object r0 = this.d;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.w != Status.COMPLETE) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.j
    public void c(GlideException r2) {
        z(r2, 5);
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        Object r0 = this.d;
        monitor-enter(r0);
        j();     // Catch: Throwable -> L20
        this.c.c();     // Catch: Throwable -> L20
        Status r1 = this.w;     // Catch: Throwable -> L20
        Status r2 = Status.CLEARED;     // Catch: Throwable -> L20
        if (r1 != r2) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L8:
        n();     // Catch: Throwable -> L20
        t<R> r3 = this.s;     // Catch: Throwable -> L20
        if (r3 == null) goto L11;
        this.s = null;     // Catch: Throwable -> L20
    L13:
        if (k() == false) goto L15;
        this.o.d(r());     // Catch: Throwable -> L20
    L15:
        com.bumptech.glide.util.pool.b.f("GlideRequest", this.a);     // Catch: Throwable -> L20
        this.w = r2;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        if (r3 == null) goto L24;
        this.v.m(r3);
        return;
    L24:
        return;
    L11:
        r3 = null;
    L20:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.j
    public void d(t<?> r9, DataSource r10, boolean r11, s r12) {
        this.c.c();
        t<?> r0 = null;
        Object r1 = this.d;     // Catch: Throwable -> L42
        monitor-enter(r1);     // Catch: Throwable -> L42
        this.t = null;     // Catch: Throwable -> L39
        if (r9 != null) goto L10;
        c(new GlideException("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));     // Catch: Throwable -> L39
        monitor-exit(r1);     // Catch: Throwable -> L39
        return;
    L10:
        Object r4 = r9.get();     // Catch: Throwable -> L39
        if (r4 != null) goto L13;
    L25:
        this.s = null;     // Catch: Throwable -> L37
        StringBuilder r13 = new StringBuilder();     // Catch: Throwable -> L37
        r13.append("Expected to receive an object of ");     // Catch: Throwable -> L37
        r13.append(this.j);     // Catch: Throwable -> L37
        r13.append(" but instead got ");     // Catch: Throwable -> L37
        if (r4 == null) goto L28;
        Object r14 = r4.getClass();     // Catch: Throwable -> L37
    L29:
        r13.append(r14);     // Catch: Throwable -> L37
        r13.append("{");     // Catch: Throwable -> L37
        r13.append(r4);     // Catch: Throwable -> L37
        r13.append("} inside Resource{");     // Catch: Throwable -> L37
        r13.append(r9);     // Catch: Throwable -> L37
        r13.append("}.");     // Catch: Throwable -> L37
        if (r4 == null) goto L32;
        String r15 = "";
    L33:
        r13.append(r15);     // Catch: Throwable -> L37
        c(new GlideException(r13.toString()));     // Catch: Throwable -> L37
        monitor-exit(r1);     // Catch: Throwable -> L37
        this.v.m(r9);
        return;
    L32:
        r15 = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
        goto L33
    L28:
        r14 = "";
        goto L29
    L13:
        if (this.j.isAssignableFrom(r4.getClass()) == false) goto L25;
        if (m() == true) goto L22;
        this.s = null;     // Catch: Throwable -> L37
        this.w = Status.COMPLETE;     // Catch: Throwable -> L37
        com.bumptech.glide.util.pool.b.f("GlideRequest", this.a);     // Catch: Throwable -> L37
        monitor-exit(r1);     // Catch: Throwable -> L37
        this.v.m(r9);
        return;
    L22:
        A(r9, r4, r10, r11, r12);     // Catch: Throwable -> L39
        monitor-exit(r1);     // Catch: Throwable -> L39
        return;
    L37:
        th = move-exception;
        r0 = r9;
        th = th;
    L40:
        monitor-exit(r1);     // Catch: Throwable -> L39
        throw th;     // Catch: Throwable -> L42
    L39:
        th = th;
    L42:
        th = move-exception;
        if (r0 == null) goto L45;
        this.v.m(r0);
    L45:
        throw th;
    }

    @Override // com.bumptech.glide.request.e
    public void e() {
        Object r0 = this.d;
        monitor-enter(r0);
        j();     // Catch: Throwable -> L40
        this.c.c();     // Catch: Throwable -> L40
        this.u = com.bumptech.glide.util.g.b();     // Catch: Throwable -> L40
        Object r1 = this.i;     // Catch: Throwable -> L40
        if (r1 == null) goto L7;
        Status r2 = this.w;     // Catch: Throwable -> L40
        Status r3 = Status.RUNNING;     // Catch: Throwable -> L40
        if (r2 == r3) goto L39;
        if (r2 != Status.COMPLETE) goto L23;
        d(this.s, DataSource.MEMORY_CACHE, false, new s());     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L40
        return;
    L23:
        o(r1);     // Catch: Throwable -> L40
        this.a = com.bumptech.glide.util.pool.b.b("GlideRequest");     // Catch: Throwable -> L40
        Status r4 = Status.WAITING_FOR_SIZE;     // Catch: Throwable -> L40
        this.w = r4;     // Catch: Throwable -> L40
        if (m.y(this.l, this.m) == false) goto L26;
        f(this.l, this.m);     // Catch: Throwable -> L40
    L27:
        Status r5 = this.w;     // Catch: Throwable -> L40
        if (r5 == r3) goto L31;
        if (r5 == r4) goto L31;
    L34:
        if (E == false) goto L36;
        u("finished run method in " + com.bumptech.glide.util.g.a(this.u));     // Catch: Throwable -> L40
    L36:
        monitor-exit(r0);     // Catch: Throwable -> L40
        return;
    L31:
        if (l() == false) goto L34;
        this.o.g(r());     // Catch: Throwable -> L40
        goto L34
    L26:
        this.o.k(this);     // Catch: Throwable -> L40
        goto L27
    L39:
        throw new IllegalArgumentException("Cannot restart a running request");     // Catch: Throwable -> L40
    L7:
        if (m.y(this.l, this.m) == false) goto L10;
        this.A = this.l;     // Catch: Throwable -> L40
        this.B = this.m;     // Catch: Throwable -> L40
    L10:
        if (q() != null) goto L12;
        int r6 = 5;
    L13:
        z(new GlideException("Received null model"), r6);     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L40
        return;
    L12:
        r6 = 3;
    L40:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.j
    public void f(int r25, int r26) {
        this.c.c();
        Object r14 = this.d;
        monitor-enter(r14);
        boolean r0 = E;     // Catch: Throwable -> L27
        if (r0 == false) goto L8;
        u("Got onSizeReady in " + com.bumptech.glide.util.g.a(this.u));     // Catch: Throwable -> L27
    L8:
        if (this.w == Status.WAITING_FOR_SIZE) goto L11;
        monitor-exit(r14);     // Catch: Throwable -> L27
        return;
    L11:
        Status r13 = Status.RUNNING;     // Catch: Throwable -> L27
        this.w = r13;     // Catch: Throwable -> L27
        float r1 = this.k.B();     // Catch: Throwable -> L27
        this.A = v(r25, r1);     // Catch: Throwable -> L27
        this.B = v(r26, r1);     // Catch: Throwable -> L27
        if (r0 == false) goto L15;
        u("finished setup for calling load in " + com.bumptech.glide.util.g.a(this.u));     // Catch: Throwable -> L27
    L15:
        Object r23 = r14;
        this.t = this.v.h(this.h, this.i, this.k.A(), this.A, this.B, this.k.z(), this.j, this.n, this.k.n(), this.k.D(), this.k.P(), this.k.K(), this.k.t(), this.k.I(), this.k.F(), this.k.E(), this.k.s(), this, this.r);     // Catch: Throwable -> L31
        if (this.w == r13) goto L21;
        this.t = null;     // Catch: Throwable -> L31
    L21:
        if (r0 == false) goto L23;
        u("finished onSizeReady in " + com.bumptech.glide.util.g.a(this.u));     // Catch: Throwable -> L31
    L23:
        monitor-exit(r23);     // Catch: Throwable -> L31
        return;
    L25:
        th = th;
    L29:
        monitor-exit(r23);     // Catch: Throwable -> L31
        throw th;
    L31:
        th = th;
    L27:
        th = th;
        r23 = r14;
        goto L29
    }

    @Override // com.bumptech.glide.request.e
    public boolean g() {
        Object r0 = this.d;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.w != Status.CLEARED) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.e
    public boolean h(e r17) {
        if ((r17 instanceof SingleRequest) == true) goto L5;
        return false;
    L5:
        Object r2 = this.d;
        monitor-enter(r2);
        int r4 = this.l;     // Catch: Throwable -> L35
        int r5 = this.m;     // Catch: Throwable -> L35
        Object r6 = this.i;     // Catch: Throwable -> L35
        Class<R> r7 = this.j;     // Catch: Throwable -> L35
        a<?> r8 = this.k;     // Catch: Throwable -> L35
        Priority r9 = this.n;     // Catch: Throwable -> L35
        List<h<R>> r10 = this.p;     // Catch: Throwable -> L35
        if (r10 == null) goto L10;
        int r11 = r10.size();     // Catch: Throwable -> L35
    L11:
        monitor-exit(r2);     // Catch: Throwable -> L35
        SingleRequest r0 = (SingleRequest) r17;
        Object r12 = r0.d;
        monitor-enter(r12);
        int r3 = r0.l;     // Catch: Throwable -> L32
        int r13 = r0.m;     // Catch: Throwable -> L32
        Object r14 = r0.i;     // Catch: Throwable -> L32
        Class<R> r15 = r0.j;     // Catch: Throwable -> L32
        a<?> r16 = r0.k;     // Catch: Throwable -> L32
        Priority r18 = r0.n;     // Catch: Throwable -> L32
        List<h<R>> r1 = r0.p;     // Catch: Throwable -> L32
        if (r1 == null) goto L17;
        int r19 = r1.size();     // Catch: Throwable -> L32
    L18:
        monitor-exit(r12);     // Catch: Throwable -> L32
        if (r4 != r3) goto L30;
        if (r5 != r13) goto L30;
        if (m.d(r6, r14) == false) goto L30;
        if (r7.equals(r15) == false) goto L30;
        if (r8.equals(r16) == false) goto L30;
        if (r9 != r18) goto L30;
        if (r11 != r19) goto L30;
        return true;
    L30:
        return false;
    L17:
        r19 = 0;
    L32:
        th = move-exception;
        throw th;
    L10:
        r11 = 0;
    L35:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.j
    public Object i() {
        this.c.c();
        return this.d;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        Object r0 = this.d;
        monitor-enter(r0);
        Status r1 = this.w;     // Catch: Throwable -> L13
        if (r1 != Status.RUNNING) goto L7;
    L10:
        boolean r2 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r2;
    L7:
        if (r1 == Status.WAITING_FOR_SIZE) goto L10;
        r2 = false;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        Object r0 = this.d;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (isRunning() == false) goto L7;
        clear();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public String toString() {
        Object r0 = this.d;
        monitor-enter(r0);
        Object r1 = this.i;     // Catch: Throwable -> L8
        Class<R> r2 = this.j;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return super.toString() + "[model=" + r1 + ", transcodeClass=" + r2 + "]";
    L8:
        th = move-exception;
        throw th;
    }
}
