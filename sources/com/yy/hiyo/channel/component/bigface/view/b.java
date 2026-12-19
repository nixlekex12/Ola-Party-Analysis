package com.yy.hiyo.channel.component.bigface.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends ImageSpan {
    public b(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "drawable");
        super(r2);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(@NotNull Canvas r1, @NotNull CharSequence r2, int r3, int r4, float r5, int r6, int r7, int r8, @NotNull Paint r9) {
        Intrinsics.checkNotNullParameter(r1, "canvas");
        Intrinsics.checkNotNullParameter(r2, "text");
        Intrinsics.checkNotNullParameter(r9, "paint");
        Drawable r10 = getDrawable();
        r1.save();
        r1.translate(r5, (((r8 - r6) - r10.getBounds().bottom) / 2) + r6);
        r10.draw(r1);
        r1.restore();
    }
}
