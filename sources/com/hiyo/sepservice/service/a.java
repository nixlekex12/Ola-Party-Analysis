package com.hiyo.sepservice.service;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {
    private final int a;

    @NotNull
    private final AtomicInteger b;
    private boolean c;

    @NotNull
    private final HashMap<String, Class<?>> d;

    @NotNull
    private volatile e e;

    public a(int r2) {
        this.a = r2;
        this.b = new AtomicInteger(0);
        this.c = true;
        this.d = new HashMap();
        this.e = e.b.a;
    }

    public final boolean a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (b(r2) == true) goto L6;
        m();
    L6:
        return i();
    }

    public final boolean b(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return d.a.l(r3, this.a);
    }

    public final boolean c() {
        return this.c;
    }

    public final int d() {
        return this.a;
    }

    @Nullable
    public final Class<?> e(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "factory");
        return this.d.get(r2.a());
    }

    public final int f() {
        return this.b.get();
    }

    public final boolean g() {
        if (this.b.get() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean h() {
        return Intrinsics.c(this.e, e.a.a);
    }

    public final boolean i() {
        return Intrinsics.c(this.e, e.b.a);
    }

    public final boolean j() {
        return Intrinsics.c(this.e, e.c.a);
    }

    public final void k(@NotNull c r2, @NotNull Class<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "factory");
        Intrinsics.checkNotNullParameter(r3, "clazz");
        this.d.put(r2.a(), r3);
    }

    public final void l() {
        if (Intrinsics.c(this.e, e.a.a) == true) goto L6;
        this.e = e.b.a;
        return;
    }

    public final void m() {
        this.e = e.a.a;
    }

    public final void n(boolean r1) {
        this.c = r1;
    }

    public final void o() {
        if (Intrinsics.c(this.e, e.b.a) == false) goto L7;
        this.b.getAndIncrement();
        this.e = e.c.a;
        return;
    L7:
        throw new RuntimeException("setGameRunning error");
    }
}
