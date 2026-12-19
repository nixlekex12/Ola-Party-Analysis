package com.yy.framework.extension;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.g;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {
    public static final void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    L18:
        return;
    }
}
