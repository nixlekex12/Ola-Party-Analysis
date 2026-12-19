package com.yy.hiyo.camera.album.extensions;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u {
    public static final void a(@NotNull Drawable r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.mutate().setColorFilter(r2, PorterDuff.Mode.SRC_IN);
    }

    @NotNull
    public static final Bitmap b(@NotNull Drawable r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if (r5.getIntrinsicWidth() > 0) goto L5;
    L8:
        Bitmap r0 = com.yy.base.memoryrecycle.b.a(1, 1, Bitmap.Config.ARGB_8888);
    L10:
        if ((r5 instanceof BitmapDrawable) == false) goto L15;
        BitmapDrawable r1 = (BitmapDrawable) r5;
        if (r1.getBitmap() == null) goto L15;
        Bitmap r6 = r1.getBitmap();
        Intrinsics.checkNotNullExpressionValue(r6, "this.bitmap");
        return r6;
    L15:
        Intrinsics.e(r0);
        Canvas r2 = new Canvas(r0);
        r5.setBounds(0, 0, r2.getWidth(), r2.getHeight());
        r5.draw(r2);
        return r0;
    L5:
        if (r5.getIntrinsicHeight() <= 0) goto L8;
        r0 = com.yy.base.memoryrecycle.b.a(r5.getIntrinsicWidth(), r5.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        goto L10
    }
}
