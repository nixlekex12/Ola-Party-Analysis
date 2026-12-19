package com.yy.appbase.cevent;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    private final ArrayList<a> a;

    public c() {
        this.a = new ArrayList();
    }

    @NotNull
    public final ArrayList<a> a(int r5) {
        ArrayList<a> r0 = new ArrayList();
        monitor-enter(this);
        int r1 = 0;
    L15:
    L12:
        th = move-exception;
        throw th;
    L6:
        if (this.a.iterator().hasNext() == false) goto L9;
        a r2 = this.a.iterator().next();     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r2, "mQueue.iterator().next()");     // Catch: Throwable -> L12
        a r3 = r2;     // Catch: Throwable -> L12
        r0.add(r3);     // Catch: Throwable -> L12
        this.a.remove(r3);     // Catch: Throwable -> L12
        r1 = r1 + 1;     // Catch: Throwable -> L12
        if (r1 < r5) goto L15;
    L9:
        Unit r6 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r0;
    }

    public final void b(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        monitor-enter(this);
        this.a.add(r2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean c() {
        return !this.a.isEmpty();
    }

    public final int d() {
        return this.a.size();
    }
}
