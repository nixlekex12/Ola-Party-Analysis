package com.yy.hiyo.emotion.base.gif;

import com.yy.hiyo.emotion.base.gif.provider.GifProviderManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @NotNull
    public final a a(@Nullable GifEventHandler r4, @Nullable d r5) {
        return new a.C1809a().c(GifProviderManager.a.a(1)).d(r5).b(r4).a();
    }
}
