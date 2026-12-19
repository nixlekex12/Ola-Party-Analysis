package com.hiyo.hgimage.glide;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultImageExecutor implements m {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final Handler b;

    public DefaultImageExecutor() {
        this.a = kotlin.k.b(DefaultImageExecutor$defaultWordThread$2.INSTANCE);
        this.b = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ void c(DefaultImageExecutor r0, Runnable r1) {
        d(r0, r1);
    }

    private static final void d(DefaultImageExecutor r1, Runnable r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$runnable");
        r1.e().execute(r2);
    }

    private final ExecutorService e() {
        return (ExecutorService) this.a.getValue();
    }

    @Override // com.hiyo.hgimage.glide.m
    public void a(long r4, @NotNull final Runnable r6) {
        Intrinsics.checkNotNullParameter(r6, "runnable");
        if (r4 <= 0) goto L5;
        this.b.postDelayed(new d(this, r6), r4);
        return;
    L5:
        e().execute(r6);
    }

    @Override // com.hiyo.hgimage.glide.m
    public void b(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "runnable");
        this.b.postDelayed(r4, r2);
    }
}
