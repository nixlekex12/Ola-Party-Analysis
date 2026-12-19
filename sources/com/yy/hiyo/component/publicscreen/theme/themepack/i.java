package com.yy.hiyo.component.publicscreen.theme.themepack;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends h {
    public i(int r2, @NotNull com.yy.hiyo.component.publicscreen.theme.c r3) {
        Intrinsics.checkNotNullParameter(r3, "delegate");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.themepack.h, com.yy.hiyo.component.publicscreen.r0, com.yy.hiyo.component.publicscreen.q0, com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r3) {
        if (Intrinsics.c(r3, "msg_background") == false) goto L6;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, null, 2, null);
    L6:
        return super.d(r3);
    }
}
