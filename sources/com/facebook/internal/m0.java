package com.facebook.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class m0<T> {

    @Nullable
    private T a;

    @Nullable
    private CountDownLatch b;

    public m0(@NotNull final Callable<T> r4) {
        Intrinsics.checkNotNullParameter(r4, "callable");
        this.b = new CountDownLatch(1);
        com.facebook.w.u().execute(new FutureTask(new l0(this, r4)));
    }

    public static /* synthetic */ Void a(m0 r0, Callable r1) {
        return b(r0, r1);
    }

    private static final Void b(m0 r1, Callable r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callable");
        r1.a = (T) r2.call();     // Catch: Throwable -> L10
        CountDownLatch r3 = r1.b;
        if (r3 == null) goto L18;
        r3.countDown();
        return null;
    L18:
        return null;
    L10:
        th = move-exception;
        CountDownLatch r4 = r1.b;
        if (r4 == null) goto L15;
        r4.countDown();
    L15:
        throw th;
    }

    private final void d() {
        CountDownLatch r0 = this.b;
        if (r0 != null) goto L8;
        return;
    L8:
        r0.await();     // Catch: InterruptedException -> L7
        return;
    }

    @Nullable
    public final T c() {
        d();
        return this.a;
    }
}
