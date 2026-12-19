package com.yy.hiyo.dyres.inner;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Runnable {

    @NotNull
    private final com.yy.base.taskexecutor.j a;
    private final long b;

    @Nullable
    private final com.yy.hiyo.dyres.api.b c;

    @NotNull
    private final o d;

    public b(@NotNull com.yy.base.taskexecutor.j r2, long r3, @Nullable com.yy.hiyo.dyres.api.b r5, @NotNull o r6) {
        Intrinsics.checkNotNullParameter(r2, "mQueueTaskExecutor");
        Intrinsics.checkNotNullParameter(r6, "timeoutCallback");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        c();
    }

    public final void a() {
        this.a.a(this);
    }

    @Nullable
    public final com.yy.hiyo.dyres.api.b b() {
        return this.c;
    }

    public final void c() {
        this.a.execute(this, this.b);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.d.a(this);
    }
}
