package com.yy.hiyo.channel.pk;

import android.os.SystemClock;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final e a;

    @Nullable
    private Runnable b;
    private long c;

    public b(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    public static /* synthetic */ void a(b r0) {
        d(r0);
    }

    private final void c() {
        i();
        Runnable r0 = new a(this);
        this.b = r0;
        u.W(r0);
    }

    private static final void d(b r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        long r0 = (r5.c - SystemClock.elapsedRealtime()) / ((long) 1000);
        if (r0 <= 0) goto L5;
        r5.a.a(r0);
        u.X(r5.b, 999);
        return;
    L5:
        r5.a.a(0);
        r5.b = null;
    }

    public final long b() {
        long r0 = this.c;
        if (r0 > 0) goto L6;
        return 0;
    L6:
        return (r0 - SystemClock.elapsedRealtime()) / ((long) 1000);
    }

    public final void e() {
        if (this.c > 0) goto L5;
        return;
    L5:
        Runnable r0 = this.b;
        if (r0 == null) goto L9;
        u.Z(r0);
        return;
    }

    public final void f() {
        long r0 = this.c;
        if (r0 > 0) goto L6;
        return;
    L6:
        if (((r0 - SystemClock.elapsedRealtime()) / ((long) 1000)) <= 0) goto L9;
        u.W(this.b);
        return;
    }

    public final void g(long r5) {
        this.c = SystemClock.elapsedRealtime() + (r5 * ((long) 1000));
        c();
    }

    public final void h(long r1) {
        this.c = r1;
        c();
    }

    public final void i() {
        Runnable r0 = this.b;
        if (r0 == null) goto L6;
        u.Z(r0);
        this.b = null;
        return;
    }
}
