package com.hago.kmmbase;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class IODispatcher implements d {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlinx.atomicfu.c b;

    @NotNull
    private final kotlin.j c;

    public IODispatcher() {
        this.a = kotlin.k.b(IODispatcher$mDelayTaskMap$2.INSTANCE);
        this.b = kotlinx.atomicfu.b.c(1);
        this.c = kotlin.k.b(new IODispatcher$mExecutorService$2(this));
    }

    public static /* synthetic */ void b(IODispatcher r0, Runnable r1) {
        d(r0, r1);
    }

    public static final /* synthetic */ kotlinx.atomicfu.c c(IODispatcher r0) {
        return r0.b;
    }

    private static final void d(IODispatcher r1, Runnable r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$runnable");
        r1.f().remove(r2);
        r1.g().execute(r2);
    }

    private final ConcurrentHashMap<Runnable, Runnable> f() {
        return (ConcurrentHashMap) this.a.getValue();
    }

    private final ThreadPoolExecutor g() {
        return (ThreadPoolExecutor) this.c.getValue();
    }

    @Override // com.hago.kmmbase.d
    public void a(long r4, @NotNull final Runnable r6) {
        Intrinsics.checkNotNullParameter(r6, "runnable");
        if (r4 <= 0) goto L5;
        Runnable r0 = new e(this, r6);
        f().put(r6, r0);
        GlobalDispatcher.a.c().a(r4, r0);
        return;
    L5:
        g().execute(r6);
    }

    public void e(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        Runnable r3 = f().remove(r2);
        if (r3 == null) goto L6;
        GlobalDispatcher.a.c().b(r3);
        return;
    }
}
