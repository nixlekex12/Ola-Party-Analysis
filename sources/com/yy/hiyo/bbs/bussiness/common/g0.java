package com.yy.hiyo.bbs.bussiness.common;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends c0 {

    @NotNull
    private String a;

    /* JADX WARN: Multi-variable type inference failed */
    public g0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public g0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        super(null);
        this.a = r2;
    }

    public /* synthetic */ g0(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
