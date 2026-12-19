package com.hiyo.netquality.monitor;

import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class d<T> {
    private final int a;

    @NotNull
    private final Stack<T> b;

    public d(int r1) {
        this.a = r1;
        this.b = new Stack();
    }

    public final synchronized T a() {
        monitor-enter(this);
        T r0 = (T) r.h0(this.b);
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean b() {
        monitor-enter(this);
        boolean r0 = this.b.empty();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized T c() {
        monitor-enter(this);
        T r0 = (T) r.t0(this.b);
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized T d() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.b.empty() == true) goto L6;
        T r0 = this.b.pop();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L6:
        monitor-exit(this);
        return null;
    }

    public final synchronized boolean e(T r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() != this.a) goto L6;
        d();     // Catch: Throwable -> L10
    L6:
        this.b.push(r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return true;
    }

    public final synchronized int f() {
        monitor-enter(this);
        int r0 = this.b.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
