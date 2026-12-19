package com.hgrouter.service;

import com.hgrouter.annotation.FakeService;
import com.hgrouter.generated.m1;
import com.hgrouter.history.HistoryRecorder;
import com.hgrouter.utils.HgRouterLinkedList;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.hgrouter.service.a {

    @NotNull
    public static final a g = null;

    @NotNull
    private final HgRouterLinkedList<e> a;

    @NotNull
    private final ConcurrentHashMap<Class<?>, d<?>> b;

    @NotNull
    private final j c;

    @NotNull
    private final ConcurrentHashMap<Class<? extends com.hgrouter.service.b>, ArrayList<com.hgrouter.service.c<?>>> d;

    @NotNull
    private final com.hgrouter.utils.a e;

    @Nullable
    private b f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        @Nullable
        <T extends com.hgrouter.service.b> T a(@NotNull Class<T> r1);
    }

    public static final class c extends com.hgrouter.utils.a {
        final /* synthetic */ i d;

        c(i r1) {
            this.d = r1;
            super("ServiceLoader");
        }

        @Override // com.hgrouter.utils.a
        protected void a() {
            this.d.n();
        }
    }

    static {
        g = new a(null);
    }

    public i() {
        this.a = new HgRouterLinkedList(50);
        this.b = new ConcurrentHashMap();
        this.c = new j();
        this.d = new ConcurrentHashMap();
        this.e = new c(this);
    }

    public static /* synthetic */ void e(com.hgrouter.service.c r0, com.hgrouter.service.b r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void f(com.hgrouter.service.c r0, com.hgrouter.service.b r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void g() {
        o();
    }

    private final <T extends com.hgrouter.service.b> T i(Class<T> r9, Object... r10) {
        com.yy.base.a.l("ServiceLoader", "createInstance service:" + r9.getSimpleName(), new Object[0]);
        if (com.yy.base.a.b == false) goto L8;
        if (com.yy.base.g.o == true) goto L8;
        com.yy.base.a.c("ServiceLoader", "createInstance service:" + r9.getSimpleName() + ", but app not start finished", new Object[0]);
    L8:
        if (m(r9) == false) goto L12;
        T r11 = (T) j(r9);
        if (r11 == null) goto L12;
        return r11;
    L12:
        this.e.b();
        this.a.readLock().lock();
        Iterator<e> r12 = this.a.iterator();
        T r4 = null;
    L14:
        if (r12.hasNext() == false) goto L43;
        T r5 = (T) r12.next().create(r9);
        if (r5 == null) goto L14;
        if (com.yy.base.a.b == false) goto L23;
        if (com.yy.base.g.o == true) goto L23;
        com.yy.base.a.c("ServiceLoader", "createInstance service from factories:" + r9.getSimpleName() + ", but app not start finished", new Object[0]);
    L23:
        if (r5.getClass().isAnnotationPresent(FakeService.class) == false) goto L25;
        com.yy.base.a.l("ServiceLoader", "create service from fake service::===" + r9 + "===" + r5.getClass().getSimpleName() + r5.hashCode(), new Object[0]);
        r4 = r5;
        goto L14
    L25:
        com.yy.base.a.l("ServiceLoader", "create service from factory::===" + r9 + "===" + r5.getClass().getSimpleName() + r5.hashCode(), new Object[0]);
        this.a.readLock().unlock();     // Catch: Exception -> L28
    L30:
        return r5;
    L28:
        e = move-exception;
        com.yy.base.a.d("ServiceLoader", e);
        goto L30
    L43:
        this.a.readLock().unlock();     // Catch: Exception -> L33
    L35:
        if (r4 == null) goto L37;
        return r4;
    L37:
        com.yy.base.a.q("ServiceLoader", "service not found: " + r9 + ", try to use protector", new Object[0]);
        b r13 = this.f;
        if (r13 != null) goto L40;
        return null;
    L40:
        return (T) r13.a(r9);
    L33:
        e = move-exception;
        com.yy.base.a.d("ServiceLoader", e);
        goto L35
    }

    private final <T> T j(Class<T> r4) {
        d<?> r0 = this.b.get(r4);
        if (r0 == null) goto L8;
        T r1 = (T) r0.a();
        if (r1 == null) goto L10;
        com.yy.base.a.l("ServiceLoader", "create service from creator::===" + r4 + "===" + r1.getClass().getSimpleName() + r1.hashCode(), new Object[0]);
        return r1;
    L10:
        return r1;
    L8:
        return null;
    }

    private static final void o() {
        z.i().l(y.a(com.yy.framework.core.e.g));
    }

    private final <T extends com.hgrouter.service.b> void q(Class<T> r6) {
        monitor-enter(r6);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (this.d.isEmpty() == true) goto L20;
        ArrayList<com.hgrouter.service.c<?>> r0 = this.d.get(r6);     // Catch: Throwable -> L23
        if (r0 != null) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == true) goto L20;
        final com.hgrouter.service.b r2 = k(r6);     // Catch: Throwable -> L23
        if (r2 == null) goto L19;
        Iterator<com.hgrouter.service.c<?>> r3 = r0.iterator();     // Catch: Throwable -> L23
    L17:
        if (r3.hasNext() == false) goto L19;
        final com.hgrouter.service.c<?> r4 = r3.next();     // Catch: Throwable -> L23
        com.yy.base.f.p(new h(r4, r2));     // Catch: Throwable -> L23
    L19:
        r0.clear();     // Catch: Throwable -> L23
        goto L20
    L8:
        if (r0.isEmpty() == true) goto L11;
        r1 = false;
    L20:
        Unit r5 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(r6);
    }

    private static final void r(com.hgrouter.service.c r1, com.hgrouter.service.b r2) {
        Intrinsics.checkNotNullParameter(r1, "$item");
        Intrinsics.checkNotNullParameter(r2, "$it");
        r1.a(r2);
    }

    private static final void t(com.hgrouter.service.c r1, com.hgrouter.service.b r2) {
        Intrinsics.checkNotNullParameter(r1, "$createdListener");
        Intrinsics.f(r2, "null cannot be cast to non-null type T of com.hgrouter.service.ServiceLoader.observeService$lambda$2");
        r1.a(r2);
    }

    public final <T extends com.hgrouter.service.b> void h(@NotNull Class<T> r2, @NotNull d<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "serviceClass");
        Intrinsics.checkNotNullParameter(r3, "creator");
        this.b.put(r2, r3);
        q(r2);
    }

    @Nullable
    public final <T extends com.hgrouter.service.b> T k(@NotNull Class<T> r4) {
        Intrinsics.checkNotNullParameter(r4, "clazz");
        if (com.yy.base.a.b == false) goto L5;
        HistoryRecorder.b(new com.hgrouter.history.c(r4 + ".provider()"));
    L5:
        Object r0 = this.c.a(r4);
        if (r0 != null) goto L19;
        monitor-enter(r4);
        r0 = this.c.a(r4);     // Catch: Throwable -> L16
        if (r0 != null) goto L13;
        r0 = i(r4, new Object[0]);     // Catch: Throwable -> L16
        if (r0 == null) goto L13;
        r0 = this.c.b(r4, r0);     // Catch: Throwable -> L16
    L13:
        Unit r1 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r4);
    L16:
        th = move-exception;
        throw th;
    L19:
        com.yy.base.a.o(r0, "service not found: " + r4);
        return (T) r0;
    }

    @Nullable
    public final <T extends com.hgrouter.service.b> T l(@NotNull Class<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        return (T) this.c.a(r2);
    }

    public final <T extends com.hgrouter.service.b> boolean m(@NotNull Class<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "tClass");
        return this.b.containsKey(r2);
    }

    public final void n() {
        m1.d();
        com.yy.base.f.i(new g());
    }

    public final void p() {
        this.e.c();
    }

    public final <T extends com.hgrouter.service.b> void s(@NotNull Class<T> r3, @NotNull final com.hgrouter.service.c<? super T> r4) {
        Intrinsics.checkNotNullParameter(r3, "klass");
        Intrinsics.checkNotNullParameter(r4, "createdListener");
        final com.hgrouter.service.b r0 = (com.hgrouter.service.b) this.c.a(r3);
        if (r0 == null) goto L5;
        com.yy.base.f.p(new f(r4, r0));
        return;
    L5:
        monitor-enter(r3);
        ArrayList<com.hgrouter.service.c<?>> r1 = this.d.get(r3);     // Catch: Throwable -> L18
        if (r1 != null) goto L10;
        r1 = new ArrayList();     // Catch: Throwable -> L18
        this.d.put(r3, r1);     // Catch: Throwable -> L18
    L10:
        if (r1.contains(r4) == true) goto L12;
        r1.add(r4);     // Catch: Throwable -> L18
    L12:
        Unit r5 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(r3);
        if (m(r3) == false) goto L24;
        q(r3);
        return;
    L24:
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public final void u(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "factory");
        this.a.add(r2);
    }

    public final void v(@Nullable b r1) {
        this.f = r1;
    }
}
