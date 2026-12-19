package com.yy.hiyo.channel.component.youtubeshare;

import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@NotNull Window r2) {
            Intrinsics.checkNotNullParameter(r2, "window");
            int r0 = ((((r2.getDecorView().getSystemUiVisibility() | 1) | 4) | 2) | 2048) | 4096;
            r2.getDecorView().setSystemUiVisibility(r0);
        }

        public final void b(@NotNull Window r2) {
            Intrinsics.checkNotNullParameter(r2, "window");
            View r3 = r2.getDecorView();
            Intrinsics.checkNotNullExpressionValue(r3, "window.decorView");
            r3.setSystemUiVisibility(((((r3.getSystemUiVisibility() & (-2)) & (-5)) & (-3)) & (-2049)) & (-4097));
        }
    }

    static {
        a = new a(null);
    }
}
