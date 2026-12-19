package com.yy.appbase.service;

import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 {
    public static final void a(@NotNull EmptyWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.getDialogLinkManager().g();
    }

    public static final void b(@NotNull n0 r1, @NotNull AbstractWindow r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "window");
        r1.getEnv().k2().r(r2, r3);
    }

    public static /* synthetic */ void c(n0 r0, AbstractWindow r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        b(r0, r1, r2);
    }

    public static final void d(@NotNull EmptyWindow r1, @NotNull com.yy.appbase.ui.dialog.m0 r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "dialog");
        r1.getDialogLinkManager().x(r2);
    }

    public static /* synthetic */ void e(EmptyWindow r0, com.yy.appbase.ui.dialog.m0 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = new com.yy.appbase.ui.dialog.m0();
    L5:
        d(r0, r1);
    }
}
