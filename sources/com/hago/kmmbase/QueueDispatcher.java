package com.hago.kmmbase;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class QueueDispatcher implements d {

    @NotNull
    private final kotlin.j a;

    public QueueDispatcher(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "queueName");
        this.a = kotlin.k.b(new QueueDispatcher$mExecutor$2(r2));
    }

    private final Handler c() {
        return (Handler) this.a.getValue();
    }

    @Override // com.hago.kmmbase.d
    public void a(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "runnable");
        c().postDelayed(r4, r2);
    }

    public void b(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        c().removeCallbacks(r2);
    }
}
