package com.yy.hiyo.gamelist.home.data;

import androidx.annotation.AnyThread;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@AnyThread
public class d0<T> {
    private volatile boolean a;

    @Nullable
    private volatile T b;

    @Nullable
    private Function1<? super T, Unit> c;

    public d0() {
    }

    private final void b(T r2) {
        if (r2 == null) goto L7;
        d(r2);
        Function1<? super T, Unit> r0 = this.c;
        if (r0 == null) goto L8;
        r0.invoke(r2);
        return;
    L8:
        return;
    }

    @Nullable
    public final T a() {
        return this.b;
    }

    public final void c(@NotNull Function1<? super T, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        this.c = r2;
        b(this.b);
    }

    protected void d(T r1) {
    }

    public final void e() {
        this.c = null;
    }

    public final void f(@Nullable T r2) {
        if (this.a == false) goto L6;
    L4:
        this.b = r2;
        b(r2);
        return;
    L6:
        if (Intrinsics.c(r2, this.b) == false) goto L4;
    }
}
