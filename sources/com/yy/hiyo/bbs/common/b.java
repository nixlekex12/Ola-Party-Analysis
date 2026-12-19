package com.yy.hiyo.bbs.common;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;
    private static long b;

    @NotNull
    private static AtomicBoolean c;
    private static long d;

    @NotNull
    private static AtomicBoolean e;

    @NotNull
    private static AtomicBoolean f;

    static {
        a = new b();
        c = new AtomicBoolean(false);
        e = new AtomicBoolean(false);
        f = new AtomicBoolean(false);
    }

    private b() {
    }

    public final void a() {
        if (b != 0) goto L6;
        b = SystemClock.elapsedRealtime();
        return;
    }

    public final void b() {
        if (f.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (d == 0) goto L9;
        long r0 = SystemClock.elapsedRealtime() - d;
        com.yy.hiyo.bbs.base.a.a.m(r0);
        return;
    }

    public final void c() {
        if (e.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (d == 0) goto L9;
        long r0 = SystemClock.elapsedRealtime() - d;
        com.yy.hiyo.bbs.base.a.a.l(r0);
        return;
    }

    public final void d(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "token");
        if (c.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (b == 0) goto L9;
        long r0 = SystemClock.elapsedRealtime() - b;
        com.yy.hiyo.bbs.base.a.a.k(r0, r6);
        return;
    }

    public final void e() {
        e.set(true);
        f.set(true);
    }
}
