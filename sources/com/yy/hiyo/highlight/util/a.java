package com.yy.hiyo.highlight.util;

import android.content.res.Resources;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.highlight.parameter.b;
import com.yy.hiyo.highlight.shape.HighlightShape;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static final void a(@NotNull b r5, @NotNull ViewGroup r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "rootView");
        RectF r0 = d(r5.b());
        int[] r1 = new int[2];
        r6.getLocationOnScreen(r1);
        float r2 = r0.left;
        int r3 = r1[0];
        float r4 = r2 - r3;
        r0.left = r4;
        r0.right -= r3;
        float r7 = r0.top;
        int r8 = r1[1];
        r0.top = r7 - r8;
        r0.bottom -= r8;
        r0.left = r4 - r6.getPaddingLeft();
        r0.right -= r6.getPaddingLeft();
        r0.top -= r6.getPaddingTop();
        r0.bottom -= r6.getPaddingTop();
        r5.s(r0);
        RectF r9 = r5.i();
        r9.left -= r5.f();
        r9.top -= r5.m();
        r9.right += r5.f();
        r9.bottom += r5.m();
        HighlightShape r10 = r5.d();
        if (r10 == null) goto L6;
        r10.f(r9);
        return;
    }

    public static final float b(float r2) {
        return TypedValue.applyDimension(1, r2, Resources.getSystem().getDisplayMetrics());
    }

    public static final int c(int r2) {
        return (int) TypedValue.applyDimension(1, r2, Resources.getSystem().getDisplayMetrics());
    }

    @NotNull
    public static final RectF d(@Nullable View r5) {
        if (r5 == null) goto L4;
        int[] r0 = {0, 0};
        r5.getLocationOnScreen(r0);
        RectF r1 = new RectF();
        int r2 = r0[0];
        r1.left = r2;
        r1.top = r0[1];
        r1.right = r2 + r5.getWidth();
        r1.bottom = r0[1] + r5.getHeight();
        return r1;
    L4:
        return new RectF();
    }

    public static final boolean e(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1.isAttachedToWindow();
    }
}
