package com.yy.hiyo.channel.module.recommend.v3.ui;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends Drawable {

    @NotNull
    private final Paint a;

    @NotNull
    private final Path b;
    private float c;
    private float d;
    private float e;

    @Nullable
    private View f;
    private ValueAnimator g;

    public s() {
        Paint r0 = new Paint();
        this.a = r0;
        this.b = new Path();
        ValueAnimator r1 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 180.0f});
        r1.setDuration(200);
        r1.setInterpolator(new OvershootInterpolator());
        r1.addUpdateListener(new r(this));
        this.g = r1;
        r0.setColor(-7829368);
        r0.setAntiAlias(true);
        r0.setStyle(Paint.Style.FILL);
    }

    public static /* synthetic */ void a(s r0, ValueAnimator r1) {
        b(r0, r1);
    }

    private static final void b(s r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.e = ((Float) r3).floatValue();
        r1.invalidateSelf();
    }

    public final void c() {
        this.g.cancel();
        this.g.setFloatValues(new float[]{this.e, 0.0f});
        com.yy.base.ani.a.c(this.g, this.f, "TabIndicatorDrawable_recommend");
        this.g.start();
    }

    public final void d() {
        this.g.cancel();
        this.g.setFloatValues(new float[]{this.e, 180.0f});
        com.yy.base.ani.a.c(this.g, this.f, "TabIndicatorDrawable_recommend");
        this.g.start();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas r5) {
        Intrinsics.checkNotNullParameter(r5, "canvas");
        float r2 = 2;
        r5.rotate(this.e, this.c / r2, this.d / r2);
        r5.drawPath(this.b, this.a);
    }

    public final void e(int r2) {
        this.a.setColor(r2);
        invalidateSelf();
    }

    public final void f(@Nullable View r1) {
        this.f = r1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(@NotNull Rect r3) {
        Intrinsics.checkNotNullParameter(r3, "bounds");
        super.onBoundsChange(r3);
        this.b.reset();
        this.c = r3.width();
        this.d = r3.height();
        this.b.moveTo(0.0f, 0.0f);
        this.b.lineTo(this.c, 0.0f);
        this.b.lineTo(this.c / 2.0f, this.d);
        this.b.close();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.a.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r2) {
        this.a.setColorFilter(r2);
    }
}
