package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class u7 implements Executor {

    @NotNull
    public final Handler a;

    public u7() {
        this.a = new Handler(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        this.a.post(r2);
    }
}
