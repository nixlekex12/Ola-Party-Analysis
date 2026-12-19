package com.yy.hiyo.bbs.bussiness.tag.event;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends u {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    public e(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "city");
        Intrinsics.checkNotNullParameter(r3, "token");
        super(null);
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
