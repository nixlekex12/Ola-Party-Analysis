package com.hiyo.grace.singlerequest;

import com.hiyo.grace.Grace;
import com.hiyo.grace.RequestAdapter;
import com.hiyo.grace.r1;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class i<T> {

    @NotNull
    private final f a;

    @Nullable
    private final com.hiyo.grace.singlerequest.strategy.b b;

    @NotNull
    private final Grace c;

    @NotNull
    private final RequestAdapter<T> d;

    @NotNull
    private final kotlinx.atomicfu.a e;
    private volatile boolean f;

    @Nullable
    private r1<T> g;

    public i(@NotNull RequestAdapter<T> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "requestAdapter");
        Intrinsics.checkNotNullParameter(r4, "uniqueKey");
        this.e = kotlinx.atomicfu.b.a(false);
        com.hiyo.grace.singlerequest.strategy.b r0 = r3.H();
        if (r0 != null) goto L5;
        r0 = new com.hiyo.grace.singlerequest.strategy.a();
    L5:
        this.b = r0;
        this.c = r3.D();
        this.d = r3.x();
        this.a = new f(r3.D(), r4, r0.a());
    }

    private final void g(RequestAdapter<?> r2, Throwable r3) {
        com.hiyo.grace.singlerequest.metric.a r0 = this.c.N();
        if (r0 == null) goto L6;
        Intrinsics.e(r2);
        r0.f(r2.request(), r3);
        return;
    }

    public final void a() {
        if (this.c.P() == false) goto L7;
        com.hago.kmmbase.g r0 = this.c.r();
        if (r0 == null) goto L7;
        r0.d("UniqueRequest", "request delegate call cancel url:" + this.d.F());
    L7:
        this.e.d(true);
        if (this.f == true) goto L11;
        this.d.cancel();
        return;
    }

    @Nullable
    public final r1<T> b() throws IOException {
        boolean r3 = false;
        this.d.c0(d());     // Catch: Throwable -> L13
        r1<T> r5 = this.d.execute();     // Catch: Throwable -> L13
        d().s(r5);     // Catch: Throwable -> L13
        this.g = r5;     // Catch: Throwable -> L13
        this.f = true;
        if (this.c.P() == false) goto L12;
        com.hago.kmmbase.g r6 = this.c.r();
        if (r6 == null) goto L12;
        StringBuilder r7 = new StringBuilder();
        r7.append("execute finish and response == ");
        if (d().j() != null) goto L11;
        r3 = true;
    L11:
        r7.append(r3);
        r7.append(", key: ");
        r7.append(this.d.F());
        r6.d("UniqueRequest", r7.toString());
    L12:
        return r5;
    L13:
        th = move-exception;
        g(this.d, th);     // Catch: Throwable -> L19
        if ((th instanceof IOException) == false) goto L18;
        throw th;     // Catch: Throwable -> L19
    L18:
        throw new IOException(th.getMessage());     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        this.f = true;
        if (this.c.P() == false) goto L28;
        com.hago.kmmbase.g r8 = this.c.r();
        if (r8 == null) goto L28;
        StringBuilder r9 = new StringBuilder();
        r9.append("execute finish and response == ");
        if (d().j() != null) goto L27;
        r3 = true;
    L27:
        r9.append(r3);
        r9.append(", key: ");
        r9.append(this.d.F());
        r8.d("UniqueRequest", r9.toString());
    L28:
        throw th;
    }

    public final long c() {
        com.hiyo.grace.singlerequest.strategy.b r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.c(this.d.request(), d().j());
    }

    @NotNull
    public final f d() {
        return this.a;
    }

    @Nullable
    public final r1<T> e() {
        return this.g;
    }

    public final boolean f() {
        return this.e.c();
    }
}
