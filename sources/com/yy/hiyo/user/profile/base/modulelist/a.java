package com.yy.hiyo.user.profile.base.modulelist;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    public a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "imgUrl");
        Intrinsics.checkNotNullParameter(r3, "jumpUrl");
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
