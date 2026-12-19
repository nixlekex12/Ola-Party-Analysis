package com.yy.hiyo.bbs.bussiness.family;

import com.yy.hiyo.channel.base.service.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class w {

    @NotNull
    private final d1.e a;

    @NotNull
    private final ReqToken b;

    public w(@NotNull d1.e r2, @NotNull ReqToken r3) {
        Intrinsics.checkNotNullParameter(r2, "cb");
        Intrinsics.checkNotNullParameter(r3, "token");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final d1.e a() {
        return this.a;
    }

    @NotNull
    public final ReqToken b() {
        return this.b;
    }
}
