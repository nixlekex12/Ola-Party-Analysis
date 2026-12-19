package com.yy.hiyo.camera.album.extensions;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 {
    @NotNull
    public static final Drawable a(@NotNull Resources r1, int r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Drawable r5 = r1.getDrawable(r2);
        Drawable r6 = r5.mutate();
        Intrinsics.checkNotNullExpressionValue(r6, "drawable.mutate()");
        u.a(r6, r3);
        r5.mutate().setAlpha(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "drawable");
        return r5;
    }

    public static /* synthetic */ Drawable b(Resources r0, int r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = 255;
    L6:
        return a(r0, r1, r2, r3);
    }
}
