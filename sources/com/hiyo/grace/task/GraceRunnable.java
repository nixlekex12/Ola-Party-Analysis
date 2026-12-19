package com.hiyo.grace.task;

import com.hiyo.grace.Grace;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class GraceRunnable {

    @NotNull
    private final Grace a;
    private final long b;

    @NotNull
    private final Runnable c;

    @Nullable
    private final Runnable d;

    @NotNull
    private final kotlinx.atomicfu.a e;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    public GraceRunnable(@NotNull Grace r2, long r3, @NotNull Runnable r5, @Nullable Runnable r6) {
        Intrinsics.checkNotNullParameter(r2, "grace");
        Intrinsics.checkNotNullParameter(r5, "onSuccess");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = kotlinx.atomicfu.b.a(false);
        this.f = k.b(new GraceRunnable$mSuccessRun$2(this));
        this.g = k.b(new GraceRunnable$mFailureRun$2(this));
    }

    public static final /* synthetic */ Grace a(GraceRunnable r0) {
        return r0.a;
    }

    public static final /* synthetic */ Runnable b(GraceRunnable r0) {
        return r0.f();
    }

    public static final /* synthetic */ kotlinx.atomicfu.a c(GraceRunnable r0) {
        return r0.e;
    }

    public static final /* synthetic */ Runnable d(GraceRunnable r0) {
        return r0.d;
    }

    public static final /* synthetic */ Runnable e(GraceRunnable r0) {
        return r0.c;
    }

    private final Runnable f() {
        return (Runnable) this.g.getValue();
    }

    private final Runnable g() {
        return (Runnable) this.f.getValue();
    }

    public final void h() {
        if (this.e.c() == true) goto L9;
        long r0 = this.b;
        if (r0 > 0) goto L7;
        r0 = this.a.K();
    L7:
        this.a.m(g());
        this.a.W(r0, f());
        return;
    }
}
