package com.hiyo.grace;

import com.hago.kmmbase.GlobalDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class s implements c0 {
    public s() {
    }

    @Override // com.hiyo.grace.c0
    public void cancel(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "task");
        GlobalDispatcher.a.c().b(r2);
    }

    @Override // com.hiyo.grace.c0
    public void execute(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "task");
        GlobalDispatcher.a.c().a(r2, r4);
    }

    @Override // com.hiyo.grace.c0
    public void execute(@NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "task");
        GlobalDispatcher.a.c().a(0, r4);
    }
}
