package com.yy.hiyo.channel.module.recommend.v4;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class l0 {

    @NotNull
    private final com.yy.appbase.recommend.bean.j a;

    @NotNull
    private final kotlin.j<View> b;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(@NotNull com.yy.appbase.recommend.bean.j r2, @NotNull kotlin.j<? extends View> r3) {
        Intrinsics.checkNotNullParameter(r2, "groupChatTab");
        Intrinsics.checkNotNullParameter(r3, "viewHolder");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.j a() {
        return this.a;
    }

    @NotNull
    public final kotlin.j<View> b() {
        return this.b;
    }
}
