package com.yy.base.utils;

import android.view.View;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class z {
    public static /* synthetic */ void a(AbstractWindow r0, View r1) {
        c(r0, r1);
    }

    public static final void b(@NotNull final AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.getBaseLayer().setOnClickListener(new y(r2));
    }

    private static final void c(AbstractWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_hideImeOnTouch");
        a0.b(r0.getContext(), r0);
    }
}
