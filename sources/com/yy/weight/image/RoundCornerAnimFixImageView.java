package com.yy.weight.image;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RoundCornerAnimFixImageView extends RoundConerImageView {

    @NotNull
    private final RectF D;

    public RoundCornerAnimFixImageView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.D = new RectF();
    }

    public RoundCornerAnimFixImageView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.D = new RectF();
    }

    @Override // com.yy.weight.image.RoundConerImageView
    @NotNull
    protected Paint.Style getBorderPaintStyle() {
        return Paint.Style.FILL;
    }

    @Override // com.yy.weight.image.RoundConerImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.weight.image.RoundConerImageView, com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(@NotNull Canvas r8) {
        Intrinsics.checkNotNullParameter(r8, "canvas");
    L11:
        th = move-exception;
        m.e(this, th);
        return;
    L4:
        if (getDrawable() != null) goto L6;
        return;
    L6:
        this.A.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());     // Catch: Throwable -> L11
        if (this.s == 0) goto L9;
        RectF r0 = this.A;     // Catch: Throwable -> L11
        int r1 = this.x;     // Catch: Throwable -> L11
        r8.drawRoundRect(r0, r1, r1, this.q);     // Catch: Throwable -> L11
    L9:
        RectF r2 = this.D;     // Catch: Throwable -> L11
        RectF r3 = this.A;     // Catch: Throwable -> L11
        float r4 = r3.left;     // Catch: Throwable -> L11
        int r5 = this.s;     // Catch: Throwable -> L11
        r2.set(r4 + r5, r3.top + r5, r3.right - r5, r3.bottom - r5);     // Catch: Throwable -> L11
        RectF r6 = this.D;     // Catch: Throwable -> L11
        int r7 = this.x;     // Catch: Throwable -> L11
        r8.drawRoundRect(r6, r7, r7, this.p);     // Catch: Throwable -> L11
    }
}
