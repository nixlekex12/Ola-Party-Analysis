package com.inmobi.media;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class o2 {

    @NotNull
    public static final o2 a = null;

    @NotNull
    public static final ib b = null;

    static {
        a = new o2();
        ib.a r0 = ib.a;
        q5 r8 = new q5("ClickManagerExecutor", true);
        Intrinsics.checkNotNullParameter(r8, "threadFactory");
        b = new ib(1, 1, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), r8);
    }

    public o2() {
    }

    public final void a(@Nullable Runnable r4, @Nullable hb r5) {
        ib r0 = b;     // Catch: RejectedExecutionException -> L4
        r0.getClass();     // Catch: RejectedExecutionException -> L4
        Intrinsics.e(r5);     // Catch: RejectedExecutionException -> L4
        r0.execute(new s2(r4, null, r5));     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        Intrinsics.o("SDK encountered unexpected error in pinging click; ", e.getMessage());
    }
}
