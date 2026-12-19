package com.hiyo.grace.singlerequest;

import com.hago.kmmbase.k;
import com.hago.kmmbase.l;
import com.hiyo.grace.Grace;
import com.hiyo.grace.RequestAdapter;
import com.hiyo.grace.exception.CancelException;
import com.hiyo.grace.exception.InterruptedException;
import com.hiyo.grace.r1;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class RequestTaskQueue implements f.b {

    @NotNull
    private final String a;

    @NotNull
    private final Grace b;

    @NotNull
    private final com.hago.kmmbase.i c;

    @NotNull
    private final k d;

    @NotNull
    private final Object e;
    private volatile boolean f;

    @NotNull
    private final ConcurrentHashMap<RequestAdapter<?>, Object> g;

    @NotNull
    private final kotlinx.atomicfu.c h;

    @NotNull
    private final kotlinx.atomicfu.a i;

    @NotNull
    private final kotlinx.atomicfu.a j;

    @Nullable
    private IOException k;
    private boolean l;

    @Nullable
    private volatile i<?> m;

    public RequestTaskQueue(@NotNull String r2, @NotNull Grace r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "grace");
        this.a = r2;
        this.b = r3;
        this.c = new com.hago.kmmbase.i();
        this.d = new k();
        this.e = new Object();
        this.g = new ConcurrentHashMap();
        this.h = kotlinx.atomicfu.b.c(0);
        this.i = kotlinx.atomicfu.b.a(false);
        this.j = kotlinx.atomicfu.b.a(false);
    }

    private static final void A(i r2, RequestTaskQueue r3) {
        Intrinsics.checkNotNullParameter(r2, "$delegate");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r2.b();     // Catch: Throwable -> L5 IOException -> L7
    L4:
        r3.j.d(true);
        r3.i();
        return;
    L7:
        e = move-exception;
        r3.k = e;     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        r3.j.d(true);
        r3.i();
        throw th;
    }

    public static /* synthetic */ void c(i r0, RequestTaskQueue r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void d(RequestTaskQueue r0, RequestAdapter r1) {
        j(r0, r1);
    }

    public static final /* synthetic */ f e(RequestTaskQueue r0) {
        return r0.o();
    }

    public static final /* synthetic */ i f(RequestTaskQueue r0) {
        return r0.m;
    }

    public static final /* synthetic */ boolean g(RequestTaskQueue r0) {
        return r0.f;
    }

    public static final /* synthetic */ void h(RequestTaskQueue r0, boolean r1) {
        r0.f = r1;
    }

    private final void i() {
        Iterator<RequestAdapter<?>> r0 = this.g.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        final RequestAdapter<?> r1 = r0.next();
        if (this.l == true) goto L7;
        this.b.m(new h(this, r1));
        goto L4
    L7:
        r1.B();
        return;
    L10:
        this.c.a();
    }

    private static final void j(RequestTaskQueue r1, RequestAdapter r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$adapter");
        r1.y(r2);
    }

    private final f o() {
        i<?> r0 = this.m;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    private final com.hago.kmmbase.g q() {
        return this.b.r();
    }

    private final com.hiyo.grace.singlerequest.metric.a r() {
        return this.b.N();
    }

    private final <T> r1<T> s(RequestAdapter<T> r4) throws IOException {
        r1<?> r1 = null;
        if (r4.J() == true) goto L24;
        if (this.l == false) goto L9;
        return r4.execute();
    L9:
        if (this.b.P() == false) goto L17;
        f r0 = o();
        if (r0 == null) goto L13;
        r1 = r0.j();
    L13:
        if (r1 != null) goto L17;
        com.hago.kmmbase.g r2 = q();
        if (r2 == null) goto L17;
        r2.d("UniqueRequest", "prepare execute ,but response is null,isCancel:" + r4.J() + ",isComplete:" + this.j.c());
    L17:
        IOException r5 = this.k;
        if (r5 != null) goto L21;
        i<?> r6 = this.m;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.hiyo.grace.singlerequest.UniqueRequestDelegate<T of com.hiyo.grace.singlerequest.RequestTaskQueue.handleSyncRequestWakeup>");
        r1<T> r7 = (r1<T>) r6.e();
        Intrinsics.e(r7);
        return r7;
    L21:
        Intrinsics.e(r5);
        throw r5;
    L24:
        throw new CancelException(null, 1, null);
    }

    private final void u(RequestAdapter<?> r2) {
        com.hiyo.grace.singlerequest.metric.a r0 = r();
        if (r0 == null) goto L6;
        r0.a(r2.request());
        return;
    }

    private final void v(RequestAdapter<?> r2, Throwable r3) {
        com.hiyo.grace.singlerequest.metric.a r0 = r();
        if (r0 == null) goto L6;
        r0.c(r2.request(), r3);
        return;
    }

    private final void w() {
        int r0 = this.h.f();
        if (this.b.P() == false) goto L8;
        com.hago.kmmbase.g r1 = q();
        if (r1 == null) goto L9;
        r1.d("UniqueRequest", "url: " + this.a + ",onNewRequest" + r0);
        return;
    L9:
        return;
    }

    private final void x(RequestAdapter<?> r2) {
        com.hiyo.grace.singlerequest.metric.a r0 = r();
        if (r0 == null) goto L6;
        r0.d(r2.request());
        return;
    }

    private final <T> void y(RequestAdapter<T> r4) {
        IOException r0 = this.k;     // Catch: Throwable -> L26
        if (r0 != null) goto L5;
        IOException r1 = null;
        if (r4.J() == false) goto L14;
        r4.r(new CancelException(null, 1, null));     // Catch: Exception -> L22 Throwable -> L26
    L7:
        this.g.remove(r4);
        B();
        return;
    L14:
        f r2 = o();     // Catch: Exception -> L22 Throwable -> L26
        Intrinsics.e(r2);     // Catch: Exception -> L22 Throwable -> L26
        r1<T> r3 = r4.C(r2.h());     // Catch: Exception -> L22 Throwable -> L26
        if (r3 == null) goto L17;
        r1 = r3.d();     // Catch: Exception -> L22 Throwable -> L26
    L17:
        if (r1 == null) goto L19;
        v(r4, r3.d());     // Catch: Exception -> L22 Throwable -> L26
    L20:
        r4.t(r3);     // Catch: Exception -> L22 Throwable -> L26
    L24:
        this.g.remove(r4);
        B();
        return;
    L19:
        x(r4);     // Catch: Exception -> L22 Throwable -> L26
    L22:
        e = move-exception;
        r4.r(e);     // Catch: Throwable -> L26
        v(r4, e);     // Catch: Throwable -> L26
        goto L24
    L5:
        if ((r0 instanceof CancelException) == false) goto L9;
        r4.B();     // Catch: Throwable -> L26
        goto L7
    L9:
        r4.r(r0);     // Catch: Throwable -> L26
        v(r4, this.k);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        this.g.remove(r4);
        B();
        throw th;
    }

    private final <T> void z(RequestAdapter<T> r3) {
        final i<?> r0 = new i(r3, this.a);
        this.m = r0;
        this.b.m(new g(r0, this));
    }

    public final void B() {
        int r0 = this.h.b();
        if (this.b.P() == false) goto L7;
        com.hago.kmmbase.g r1 = q();
        if (r1 == null) goto L7;
        r1.d("UniqueRequest", "url: " + this.a + ",onRelease" + r0);
    L7:
        boolean r2 = true;
        if (this.k == null) goto L12;
        j r3 = j.a;
        String r4 = this.a;
        long r5 = 0;
    L10:
        r2 = r3.e(r4, r5);
    L20:
        if (r2 == true) goto L23;
        l();
        return;
    L23:
        return;
    L12:
        if (this.h.e() != 0) goto L20;
        i<?> r6 = this.m;
        if (r6 == null) goto L16;
        r6.a();
    L16:
        r3 = j.a;
        r4 = this.a;
        i<?> r7 = this.m;
        if (r7 == null) goto L19;
        r5 = r7.c();
        goto L10
    L19:
        r5 = 3000;
        goto L10
    }

    @Override // com.hiyo.grace.singlerequest.f.b
    public void a() {
    }

    @Override // com.hiyo.grace.singlerequest.f.b
    public void b(@Nullable IOException r2) {
        this.l = true;
        this.k = r2;
        i();
        this.g.clear();
        l();
        com.hiyo.grace.singlerequest.metric.a r0 = r();
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    public final <T> void k(@NotNull RequestAdapter<T> r5) {
        Intrinsics.checkNotNullParameter(r5, "adapter");
        if (this.g.remove(r5) != null) goto L5;
    L10:
        this.c.a();
        return;
    L5:
        if (r5.J() == true) goto L7;
    L9:
        B();
        goto L10
    L7:
        if (r5.request().h() == null) goto L9;
        com.hiyo.grace.h<T> r0 = r5.request().h();
        Intrinsics.e(r0);
        r0.onFailure(r5, new CancelException(null, 1, null));
        r5.e0(null);
        goto L9
    }

    public final void l() {
        if (this.h.e() != 0) goto L6;
        l.b(this.d, null, new RequestTaskQueue$doRelease$1(this), 1, null);
        return;
    }

    public final <T> void m(@NotNull RequestAdapter<T> r4) {
        Intrinsics.checkNotNullParameter(r4, "adapter");
        w();
        this.g.put(r4, this.e);
        if (this.j.c() == false) goto L6;
        y(r4);
    L6:
        if (this.i.a(false, true) == false) goto L8;
        z(r4);
        return;
    L8:
        u(r4);
    }

    @Nullable
    public final <T> r1<T> n(@NotNull RequestAdapter<T> r4) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "adapter");
        w();     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
        if (this.i.a(false, true) == false) goto L14;
        z(r4);     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
    L7:
        if (r4.J() == true) goto L11;
        if (this.j.c() == true) goto L11;
        this.c.b();     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
    L11:
        r1<T> r5 = s(r4);     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
        B();
        return r5;
    L14:
        u(r4);     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
        if (this.j.c() == false) goto L43;
        r1<T> r6 = s(r4);     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
        B();
        return r6;
    L43:
    L30:
        th = move-exception;
        throw new InterruptedException(th.getMessage());     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
    L20:
        if (this.l == true) goto L27;
        if (r4.J() == true) goto L27;
        if (this.j.c() == true) goto L27;
        this.c.b();     // Catch: Throwable -> L30
    L27:
        r1<T> r7 = s(r4);     // Catch: Throwable -> L33 Exception -> L35 IOException -> L38
        B();
        return r7;
    L33:
        th = move-exception;
        B();
        throw th;
    L38:
        e = move-exception;
        v(r4, e);     // Catch: Throwable -> L33
        throw e;     // Catch: Throwable -> L33
    L35:
        e = move-exception;
        IOException r1 = new IOException(e.getMessage(), e);     // Catch: Throwable -> L33
        v(r4, r1);     // Catch: Throwable -> L33
        throw r1;     // Catch: Throwable -> L33
    }

    @NotNull
    public final Grace p() {
        return this.b;
    }

    public final boolean t() {
        if (this.k == null) goto L5;
    L15:
        return true;
    L5:
        if (this.f == true) goto L15;
        if (this.m == null) goto L17;
        i<?> r0 = this.m;
        if (r0 != null) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L15;
        return false;
    L11:
        if (r0.f() != true) goto L13;
        r1 = true;
        goto L14
    L17:
        return false;
    }
}
