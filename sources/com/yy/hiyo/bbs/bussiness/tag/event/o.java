package com.yy.hiyo.bbs.bussiness.tag.event;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends u {

    @NotNull
    private final String a;
    private final boolean b;

    public o(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "city");
        super(null);
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }
}
