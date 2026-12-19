package com.yy.appbase.common.helper;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    public final boolean a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Object r0 = r3.getParent();
        if ((r0 instanceof View) == false) goto L5;
        View r1 = (View) r0;
    L6:
        if (r1 != null) goto L8;
    L11:
        return true;
    L8:
        if (c(r3, r1) > 0) goto L11;
        return false;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        return r2.getGlobalVisibleRect(new Rect());
    }

    public final int c(@NotNull View r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "outer");
        Rect r0 = new Rect();
        r4.getGlobalVisibleRect(r0);
        Rect r5 = new Rect();
        r3.getGlobalVisibleRect(r5);
        int r6 = kotlin.ranges.l.c(r5.top, r0.top);
        int r7 = kotlin.ranges.l.f(r5.bottom, r0.bottom);
        if (r7 > r6) goto L7;
        return 0;
    L7:
        return r7 - r6;
    }

    public final float d(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Rect r0 = new Rect();
        r3.getGlobalVisibleRect(r0);
        if (r3.getWidth() > 0) goto L5;
        return 0.0f;
    L5:
        if (r3.getHeight() > 0) goto L7;
        return 0.0f;
    L7:
        return (r0.width() * r0.height()) / (r3.getWidth() * r3.getHeight());
    }
}
