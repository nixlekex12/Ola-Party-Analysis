package com.yy.hiyo.channel.module.recommend.v6.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CarouselImageView extends YYImageView {

    @Nullable
    private Bitmap d;

    @NotNull
    private final j f;

    @NotNull
    private final RectF g;

    @Nullable
    private BitmapShader h;

    @NotNull
    private final Matrix i;
    private int j;
    private float k;
    private float l;

    public CarouselImageView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public CarouselImageView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.f = k.b(CarouselImageView$mPaint$2.INSTANCE);
        this.g = new RectF();
        this.i = new Matrix();
        this.l = 1.0f;
        getMPaint().setAntiAlias(true);
        j();
    }

    private final Paint getMPaint() {
        return (Paint) this.f.getValue();
    }

    private final Bitmap h(Drawable r6) {
        if ((r6 instanceof BitmapDrawable) == false) goto L10;
        BitmapDrawable r0 = (BitmapDrawable) r6;
        if (r0.getBitmap() == null) goto L10;
        if (r0.getBitmap().isRecycled() == true) goto L10;
        return r0.getBitmap();
    L10:
        boolean r1 = r6 instanceof NinePatchDrawable;
        if (r1 == false) goto L13;
        int r2 = getWidth();
    L14:
        if (r1 == false) goto L16;
        int r3 = getHeight();
    L17:
        if (r2 > 0) goto L19;
        r2 = getMeasuredWidth();
    L19:
        if (r3 > 0) goto L21;
        r3 = getMeasuredHeight();
    L21:
        if (r2 <= 0) goto L26;
        if (r3 <= 0) goto L28;
        Bitmap r4 = b.a(r2, r3, Bitmap.Config.ARGB_8888);
        Canvas r5 = new Canvas(r4);
        r6.setBounds(0, 0, r2, r3);
        r6.draw(r5);
        return r4;
    L28:
        return null;
    L26:
        return null;
    L16:
        r3 = r6.getIntrinsicHeight();
        goto L17
    L13:
        r2 = r6.getIntrinsicWidth();
        goto L14
    }

    private final void i() {
        int r0 = getHeight() / 2;
        Bitmap r1 = this.d;
        if (r1 == null) goto L5;
        this.l = getWidth() / r1.getWidth();
        int r2 = (getWidth() * r1.getHeight()) / r1.getWidth();
    L6:
        int r3 = r2 / 2;
        int r4 = r0 - r3;
        this.j = r4;
        this.g.set(0.0f, r4, getWidth(), r0 + r3);
        Matrix r5 = this.i;
        float r6 = this.l;
        r5.setScale(r6, r6);
        this.i.postTranslate(this.k, this.j);
        BitmapShader r7 = this.h;
        if (r7 == null) goto L10;
        r7.setLocalMatrix(this.i);
        return;
    L10:
        return;
    L5:
        r2 = getHeight();
        goto L6
    }

    private final void j() {
        Drawable r0 = getDrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        Bitmap r1 = h(r0);
        this.d = r1;
        if (r1 == null) goto L9;
        Shader.TileMode r2 = Shader.TileMode.REPEAT;
        this.h = new BitmapShader(r1, r2, r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        getMPaint().setShader(this.h);
        r3.drawRect(this.g, getMPaint());
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        i();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap r1) {
        super.setImageBitmap(r1);
        j();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r1) {
        super.setImageDrawable(r1);
        j();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        j();
    }

    public final void setOffset(float r3) {
        this.k = r3 % 1.0f;
        Matrix r4 = this.i;
        float r0 = this.l;
        r4.setScale(r0, r0);
        Matrix r5 = this.i;
        float r1 = this.k;
        Bitmap r2 = this.d;
        if (r2 == null) goto L5;
        int r6 = r2.getWidth();
    L6:
        r5.postTranslate(r1 * r6, this.j);
        BitmapShader r7 = this.h;
        if (r7 == null) goto L9;
        r7.setLocalMatrix(this.i);
    L9:
        invalidate();
        return;
    L5:
        r6 = 0;
        goto L6
    }
}
