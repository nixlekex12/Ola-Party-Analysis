package com.hiyo.hgimage.glide;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.appcompat.widget.j0;
import androidx.core.view.d4;
import androidx.core.view.x3;
import com.applovin.impl.s90;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context r4, @NotNull Point r5) {
            Intrinsics.checkNotNullParameter(r4, "context");
            Intrinsics.checkNotNullParameter(r5, "point");
            if (Build.VERSION.SDK_INT < 30) goto L5;
            WindowMetrics r6 = e.a((WindowManager) j0.a(r4, WindowManager.class));
            Intrinsics.checkNotNullExpressionValue(r6, "context.getSystemService…ava).currentWindowMetrics");
            Insets r0 = g.a(f.a(r6), x3.a() | d4.a());
            Intrinsics.checkNotNullExpressionValue(r0, "metrics.windowInsets.get…utout()\n                )");
            int r1 = r0.right + r0.left;
            int r2 = r0.top + r0.bottom;
            r5.x = s90.a(r6).width() - r1;
            r5.y = s90.a(r6).height() - r2;
            return;
        L5:
            Object r7 = r4.getSystemService("window");
            Intrinsics.f(r7, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) r7).getDefaultDisplay().getSize(r5);
        }
    }

    static {
        a = new a(null);
    }

    @JvmStatic
    public static final void a(@NotNull Context r1, @NotNull Point r2) {
        a.a(r1, r2);
    }
}
