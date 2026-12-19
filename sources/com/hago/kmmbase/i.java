package com.hago.kmmbase;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class i {

    @NotNull
    private final Object a;

    public i() {
        this.a = new Object();
    }

    public final void a() {
        Object r0 = this.a;
        monitor-enter(r0);
        this.a.notifyAll();     // Catch: Throwable -> L7
        Unit r1 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void b() throws Throwable {
        Object r0 = this.a;
        monitor-enter(r0);
        this.a.wait();     // Catch: Throwable -> L7
        Unit r1 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
