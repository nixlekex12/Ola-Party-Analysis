package com.yy.hiyo.channel.utils;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @NotNull
    public final Drawable a(@NonNull @NotNull Drawable r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "drawable");
        Drawable r4 = androidx.core.graphics.drawable.a.r(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "wrap(drawable)");
        androidx.core.graphics.drawable.a.n(r4, r3);
        return r4;
    }
}
