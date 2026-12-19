package com.yy.appbase.ui.widget.banner;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {
    public static final <T extends View> void a(@NotNull b<T> r6, @NotNull Context r7, @NotNull List<? extends ViewGroup> r8) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "containerList");
        int r0 = r6.d();
        if (r0 > 1) goto L5;
        return;
    L5:
        if (r8.size() <= 2) goto L48;
        View r1 = r6.b(r7, r0 - 1);
        Intrinsics.checkNotNullExpressionValue(r1, "first");
        if (r1.getParent() != null) goto L10;
    L18:
        ViewGroup r5 = (ViewGroup) r.k0(r8, 0);
        if (r5 == null) goto L21;
        r5.removeAllViews();
    L21:
        ViewGroup r9 = (ViewGroup) r.k0(r8, 0);
        if (r9 == null) goto L24;
        r9.addView(r1);
    L24:
        View r10 = r6.b(r7, 0);
        Intrinsics.checkNotNullExpressionValue(r10, "last");
        if (r10.getParent() != null) goto L27;
    L35:
        ViewGroup r11 = (ViewGroup) r.k0(r8, r8.size() - 1);
        if (r11 == null) goto L38;
        r11.removeAllViews();
    L38:
        ViewGroup r12 = (ViewGroup) r.k0(r8, r8.size() - 1);
        if (r12 == null) goto L47;
        r12.addView(r10);
        return;
    L47:
        return;
    L27:
        if ((r10.getParent() instanceof ViewGroup) == false) goto L35;
        ViewParent r13 = r10.getParent();     // Catch: Exception -> L30
        Intrinsics.f(r13, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L30
        ((ViewGroup) r13).removeView(r10);     // Catch: Exception -> L30
    L30:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L35;
        throw e;
    L10:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    }
}
