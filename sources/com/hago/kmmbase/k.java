package com.hago.kmmbase;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class k {

    @NotNull
    private final ReentrantLock a;

    public k() {
        this.a = new ReentrantLock();
    }

    public static /* synthetic */ void b(k r0, Object r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.a(r1);
    }

    public static /* synthetic */ void d(k r0, Object r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.c(r1);
    }

    public final void a(@Nullable Object r1) {
        this.a.lock();
    }

    public final void c(@Nullable Object r1) {
        this.a.unlock();
    }
}
