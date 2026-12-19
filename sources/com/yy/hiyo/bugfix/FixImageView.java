package com.yy.hiyo.bugfix;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.yy.base.logger.m;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FixImageView extends AppCompatImageView {
    @JvmOverloads
    public FixImageView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(@NotNull Canvas r4) {
        Intrinsics.checkNotNullParameter(r4, "canvas");
        Drawable r0 = getDrawable();
        if ((r0 instanceof BitmapDrawable) == false) goto L5;
        BitmapDrawable r1 = (BitmapDrawable) r0;
    L6:
        boolean r2 = true;
        if (r1 == null) goto L13;
        Bitmap r3 = r1.getBitmap();
        if (r3 == null) goto L13;
        if (r3.isRecycled() != true) goto L13;
    L14:
        if (r2 == false) goto L17;
        m.d("FixImageView", "bitmap is recycled", new Object[0]);
        return;
    L17:
        super.onDraw(r4);
        return;
    L13:
        r2 = false;
        goto L14
    L5:
        r1 = null;
        goto L6
    }
}
