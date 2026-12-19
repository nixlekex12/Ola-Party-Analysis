package com.inmobi.media;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q5 implements ThreadFactory {
    public final boolean a;

    @NotNull
    public final String b;

    public q5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this(r2, false);
    }

    public q5(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.a = r3;
        this.b = Intrinsics.o("TIM-", r2);
    }

    public /* synthetic */ q5(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    public final boolean a() {
        return this.a;
    }

    @Override // java.util.concurrent.ThreadFactory
    @Nullable
    public Thread newThread(@NotNull Runnable r5) {
        Intrinsics.checkNotNullParameter(r5, "r");
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r5, this.b, "\u200bcom.inmobi.media.q5", "com.inmobi.media.q5#newThread");     // Catch: InternalError -> L5
        r0.setDaemon(this.a);     // Catch: InternalError -> L5
        return r0;
    L5:
        e = move-exception;
        Intrinsics.o("Error occurred initialising thread for thread pool - ", e);
        return null;
    }
}
