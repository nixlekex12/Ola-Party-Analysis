package com.yy.hiyo.bbs.base;

import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x {

    @NotNull
    private final ShareData a;

    @NotNull
    private final com.yy.hiyo.share.base.g b;

    public x(@NotNull ShareData r2, @NotNull com.yy.hiyo.share.base.g r3) {
        Intrinsics.checkNotNullParameter(r2, "shareData");
        Intrinsics.checkNotNullParameter(r3, "shareResultCallback");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final ShareData a() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.share.base.g b() {
        return this.b;
    }
}
