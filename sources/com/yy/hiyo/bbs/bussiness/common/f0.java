package com.yy.hiyo.bbs.bussiness.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 {

    @NotNull
    private String a;

    @NotNull
    private String b;

    public f0(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        Intrinsics.checkNotNullParameter(r3, "tagId");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }
}
