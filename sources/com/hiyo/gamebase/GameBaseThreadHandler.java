package com.hiyo.gamebase;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class GameBaseThreadHandler {

    @NotNull
    public static final GameBaseThreadHandler a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    static {
        a = new GameBaseThreadHandler();
        b = k.b(GameBaseThreadHandler$mUiHandler$2.INSTANCE);
        c = k.b(GameBaseThreadHandler$mQueueHandler$2.INSTANCE);
    }

    private GameBaseThreadHandler() {
    }

    private final Handler a() {
        return (Handler) c.getValue();
    }

    private final Handler b() {
        return (Handler) b.getValue();
    }

    public final void c(@NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r3, "task");
        if (Intrinsics.c(Looper.getMainLooper().getThread(), Thread.currentThread()) == false) goto L5;
        r3.run();
        return;
    L5:
        b().post(r3);
    }

    public final void d(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "task");
        a().post(r2);
    }

    public final void e(@NotNull Runnable r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "task");
        if (r5 > 0) goto L5;
        d(r4);
        return;
    L5:
        a().postDelayed(r4, r5);
    }
}
