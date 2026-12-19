package com.yy.appbase.image;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class e implements com.hiyo.hgimage.glide.m {
    public e() {
    }

    @Override // com.hiyo.hgimage.glide.m
    public void a(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "runnable");
        u.r(r4, r2);
    }

    @Override // com.hiyo.hgimage.glide.m
    public void b(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "runnable");
        u.X(r4, r2);
    }
}
