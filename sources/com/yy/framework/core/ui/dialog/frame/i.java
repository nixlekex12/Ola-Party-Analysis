package com.yy.framework.core.ui.dialog.frame;

import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    @NotNull
    private static String a = "ENV_SKIP_DIALOG";

    static {
    }

    public static final boolean a(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        if (SystemUtils.w() == true) goto L5;
    L31:
        return false;
    L5:
        if (b() == false) goto L31;
        if (r2.getId() != g.y) goto L9;
    L30:
        return true;
    L9:
        if (r2.getId() == g.x) goto L30;
        if (r2.getId() == g.K) goto L30;
        if (r2.getId() == g.n) goto L30;
        if (r2.getId() == g.r0) goto L30;
        if (r2.getId() == g.N) goto L30;
        if (r2.getId() == g.e0) goto L30;
        if (r2.getId() == g.u0) goto L30;
        if (r2.getId() == g.E0) goto L30;
        if (r2.getId() == g.F0) goto L30;
        if (r2.getId() == g.B0) goto L30;
        if (r2.getId() != g.A0) goto L31;
        goto L30
    }

    public static final boolean b() {
        return d1.g(a, false);
    }
}
