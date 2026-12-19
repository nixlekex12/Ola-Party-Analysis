package com.hago.kmmbase;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class j implements d {

    @NotNull
    private final Handler a;

    public j() {
        this.a = new Handler(Looper.getMainLooper());
    }

    @Override // com.hago.kmmbase.d
    public void a(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "runnable");
        this.a.postDelayed(r4, r2);
    }

    public void b(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        this.a.removeCallbacks(r2);
    }
}
