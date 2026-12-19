package com.inmobi.media;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class w4 extends ImageView implements u4.a {

    @Nullable
    public u4 a;
    public float b;
    public boolean c;

    @NotNull
    public String d;

    public w4(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.b = 1.0f;
        this.c = true;
        this.d = "unspecified";
        c();
    }

    private final int getDensity() {
        DisplayMetrics r0 = new DisplayMetrics();
        if ((getContext() instanceof Activity) == false) goto L9;
        Context r1 = getContext();
        if (r1 == null) goto L8;
        ((Activity) r1).getWindowManager().getDefaultDisplay().getMetrics(r0);
        return r0.densityDpi;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
    L9:
        return 240;
    }

    private static /* synthetic */ void getMContentMode$annotations() {
    }

    private final float getScale() {
        float r0 = getContext().getResources().getDisplayMetrics().densityDpi / getDensity();
        this.b = r0;
        if (r0 >= 0.1f) goto L6;
        this.b = 0.1f;
    L6:
        if (this.b <= 5.0f) goto L9;
        this.b = 5.0f;
    L9:
        return this.b;
    }

    @Override // com.inmobi.media.u4.a
    public void a() {
        invalidate();
    }

    public final void a(Canvas r9) {
        r9.save();
        float r0 = this.b;
        r9.scale(r0, r0);
        float r1 = getWidth();
        float r2 = getHeight();
        u4 r3 = this.a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        float r6 = r5 * this.b;
        u4 r7 = this.a;
        if (r7 == null) goto L10;
        r4 = r7.a();
    L10:
        float r8 = r4 * this.b;
        String r10 = this.d;
        float r11 = 0.0f;
        if (Intrinsics.c(r10, "aspectFill") == false) goto L15;
        float r12 = Math.max(r2 / r8, r1 / r6);
    L13:
        float r13 = r1 - (r6 * r12);
        float r14 = 2;
        float r15 = this.b * r12;
        r11 = (r13 / r14) / r15;
        float r16 = ((r2 - (r8 * r12)) / r14) / r15;
        r9.scale(r12, r12);
    L18:
        u4 r17 = this.a;
        if (r17 == null) goto L22;
        r17.a(r9, r11, r16);
    L22:
        r9.restore();
        return;
    L15:
        if (Intrinsics.c(r10, "aspectFit") == false) goto L17;
        r12 = Math.min(r2 / r8, r1 / r6);
        goto L13
    L17:
        r9.scale(r1 / r6, r2 / r8);
        r16 = 0.0f;
        goto L18
    L5:
        r5 = r3.d();
        goto L6
    }

    public final void b() {
        if (this.c == false) goto L6;
        postInvalidateOnAnimation();
        return;
    }

    @SuppressLint({"NewApi"})
    public final void c() {
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        u4 r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.c() == false) goto L8;
        r0.b();
        a(r3);
        b();
        return;
    L8:
        a(r3);
    }

    @Override // android.view.View
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (getVisibility() != 0) goto L5;
        boolean r6 = true;
    L6:
        this.c = r6;
        return;
    L5:
        r6 = false;
        goto L6
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int r7, int r8) {
        this.b = getScale();
        Drawable r0 = getDrawable();
        u4 r1 = this.a;
        int r2 = 0;
        if (r0 == null) goto L10;
        int r3 = r0.getIntrinsicWidth();
        r2 = r0.getIntrinsicHeight();
        if (r3 > 0) goto L7;
        r3 = 1;
    L7:
        int r4 = r3;
        if (r2 > 0) goto L17;
    L9:
        r2 = 1;
    L17:
        int r5 = getPaddingLeft();
        int r6 = getPaddingRight();
        int r9 = r2 + (getPaddingTop() + getPaddingBottom());
        int r10 = Math.max(r4 + (r5 + r6), getSuggestedMinimumWidth());
        int r11 = Math.max(r9, getSuggestedMinimumHeight());
        setMeasuredDimension(View.resolveSize(r10, r7), View.resolveSize(r11, r8));
        return;
    L10:
        if (r1 == null) goto L16;
        r4 = r1.d();
        r2 = r1.a();
        if (r4 > 0) goto L14;
        r4 = 1;
    L14:
        if (r2 > 0) goto L17;
    L16:
        r4 = 0;
        goto L17
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int r2) {
        super.onScreenStateChanged(r2);
        boolean r0 = true;
        if (r2 == 1) goto L6;
        r0 = false;
    L6:
        this.c = r0;
        b();
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "changedView");
        super.onVisibilityChanged(r2, r3);
        if (r3 != 0) goto L5;
        boolean r4 = true;
    L6:
        this.c = r4;
        b();
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int r1) {
        super.onWindowVisibilityChanged(r1);
        if (r1 != 0) goto L5;
        boolean r2 = true;
    L6:
        this.c = r2;
        b();
        return;
    L5:
        r2 = false;
        goto L6
    }

    public final void setContentMode(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "contentMode");
        this.d = r2;
    }

    public final void setGifImpl(@Nullable u4 r1) {
        this.a = r1;
        if (r1 == null) goto L6;
        r1.a(this);
        r1.start();
    L6:
        requestLayout();
    }

    public final void setPaused(boolean r2) {
        u4 r0 = this.a;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }
}
