package com.yy.hiyo.channel.plugins.chat.theme.panel.tab;

import android.os.SystemClock;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ProgressTimer {

    @NotNull
    private final a a;
    private final j b;

    @Nullable
    private Runnable c;
    private long d;

    public ProgressTimer(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
        this.b = u.k();
    }

    public static /* synthetic */ void a(ProgressTimer r0) {
        e(r0);
    }

    public static final /* synthetic */ a b(ProgressTimer r0) {
        return r0.a;
    }

    private final void d() {
        i();
        Runnable r0 = new b(this);
        this.c = r0;
        this.b.execute(r0, 0);
    }

    private static final void e(final ProgressTimer r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        final long r0 = r5.c();
        if (r0 <= 0) goto L7;
        k.w(r5, new ProgressTimer$innerStartTimer$1$1(r5, r0));
        Runnable r1 = r5.c;
        if (r1 == null) goto L9;
        r5.b.execute(r1, 49);
        return;
    L9:
        return;
    L7:
        k.w(r5, new ProgressTimer$innerStartTimer$1$2(r5));
        r5.c = null;
    }

    public final long c() {
        long r0 = this.d;
        if (r0 > 0) goto L6;
        return 0;
    L6:
        return (r0 - SystemClock.elapsedRealtime()) / 50;
    }

    public final void f() {
        if (this.d > 0) goto L5;
        return;
    L5:
        Runnable r0 = this.c;
        if (r0 == null) goto L9;
        this.b.a(r0);
        return;
    }

    public final void g() {
        if (this.d > 0) goto L6;
        return;
    L6:
        if (c() <= 0) goto L11;
        Runnable r0 = this.c;
        if (r0 == null) goto L12;
        this.b.execute(r0, 0);
        return;
    L12:
        return;
    }

    public final void h(long r5) {
        this.d = SystemClock.elapsedRealtime() + (r5 * 50);
        d();
    }

    public final void i() {
        Runnable r0 = this.c;
        if (r0 == null) goto L6;
        this.b.a(r0);
        this.c = null;
        return;
    }
}
