package com.hiyo.grace;

import com.hiyo.grace.singlerequest.RequestTaskQueue;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class x1<T> {

    @NotNull
    private final String a;

    @NotNull
    private final RequestAdapter<T> b;

    public x1(@NotNull String r2, @NotNull RequestAdapter<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "requestAdapter");
        this.a = r2;
        this.b = r3;
    }

    private final com.hago.kmmbase.g e() {
        return this.b.D().r();
    }

    public final synchronized void a() {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (this.b.J() == true) goto L15;
        com.hago.kmmbase.g r0 = e();     // Catch: Throwable -> L17
        if (r0 == null) goto L8;
        r0.d("UniqueRequest", "call cancel, key: " + this.a);     // Catch: Throwable -> L17
    L8:
        this.b.N();     // Catch: Throwable -> L17
        RequestTaskQueue r1 = com.hiyo.grace.singlerequest.j.a.c(this.a);     // Catch: Throwable -> L17
        if (r1 == null) goto L11;
        r1.k(this.b);     // Catch: Throwable -> L17
        goto L15
    L11:
        com.hago.kmmbase.g r2 = e();     // Catch: Throwable -> L17
        if (r2 == null) goto L14;
        r2.d("UniqueRequest", "queue is null and call cancel, key: " + this.a);     // Catch: Throwable -> L17
    L14:
        this.b.cancel();     // Catch: Throwable -> L17
    L15:
        monitor-exit(this);
    }

    public final void b() {
        a();
    }

    public final void c(@NotNull h<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.b.e0(r3);
        com.hiyo.grace.singlerequest.j.a.b(this.a, this.b).m(this.b);
    }

    @Nullable
    public final r1<T> d() throws IOException {
        return com.hiyo.grace.singlerequest.j.a.b(this.a, this.b).n(this.b);
    }
}
