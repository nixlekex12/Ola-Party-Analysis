package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class CropView extends YYFrameLayout {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int f;
    private int g;
    private int h;
    private float i;

    @NotNull
    private final Paint j;

    @NotNull
    private final Path k;

    @NotNull
    private final RectF l;

    @NotNull
    private PointF m;
    private boolean n;

    @Nullable
    private s o;

    public CropView(@Nullable Context r2) {
        this(r2, null);
    }

    public CropView(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CropView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = -1358954496;
        this.b = -1;
        this.c = w0.d(2.0f);
        this.d = com.yy.base.utils.i.e("#80FFFFFF");
        this.f = w0.d(1.0f);
        this.i = 1.0f;
        this.j = new Paint();
        this.k = new Path();
        this.l = new RectF();
        this.m = new PointF();
        setBackgroundColor(0);
    }

    private final void gc(Canvas r4) {
        this.k.addRect(this.l, Path.Direction.CCW);
        r4.save();
        r4.clipRect(0, 0, getWidth(), getHeight());
        r4.clipPath(this.k, Region.Op.DIFFERENCE);
        r4.drawColor(this.a);
        r4.restore();
    }

    private final void hc() {
        if (this.n == true) goto L5;
        return;
    L5:
        this.m = new PointF(getWidth() / 2.0f, getHeight() / 2.0f);
        if (getWidth() != 0) goto L8;
    L14:
        RectF r0 = this.l;
        PointF r1 = this.m;
        float r2 = r1.x;
        int r3 = this.g;
        r0.left = r2 - (r3 / 2);
        r0.right = r2 + (r3 / 2);
        float r4 = r1.y;
        int r5 = this.h;
        r0.top = r4 - (r5 / 2);
        r0.bottom = r4 + (r5 / 2);
        s r6 = this.o;
        if (r6 == null) goto L17;
        r6.setCroppedRect(r0);
    L17:
        invalidate();
        return;
    L8:
        if (getHeight() == 0) goto L14;
        int r7 = w0.d(40.0f);
        if (getWidth() >= (this.i * getHeight())) goto L12;
        int r8 = getWidth() - r7;
        int r9 = (int) ((r8 * 1.0f) / this.i);
    L13:
        this.g = r8;
        this.h = r9;
        goto L14
    L12:
        r9 = getHeight() - r7;
        r8 = (int) (r9 * this.i);
        goto L13
    }

    public final float getCropRatio() {
        return this.i;
    }

    @NotNull
    public final RectF getCropRect() {
        return this.l;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r11) {
        Intrinsics.checkNotNullParameter(r11, "canvas");
        super.onDraw(r11);
        gc(r11);
        this.j.setColor(this.b);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(this.c);
        this.j.setAntiAlias(true);
        r11.drawPath(this.k, this.j);
        this.k.reset();
        this.j.setColor(this.d);
        this.j.setStrokeWidth(this.f);
        int r0 = this.g;
        RectF r2 = this.l;
        float r3 = r2.left;
        r11.drawLine((r0 / 3) + r3, r2.top, (r0 / 3) + r3, r2.bottom, this.j);
        int r1 = this.g;
        RectF r4 = this.l;
        float r5 = r4.left;
        r11.drawLine(((r1 / 3) * 2) + r5, r4.top, ((r1 / 3) * 2) + r5, r4.bottom, this.j);
        RectF r6 = this.l;
        float r7 = r6.left;
        int r8 = this.h;
        float r9 = r6.top;
        r11.drawLine(r7, (r8 / 3) + r9, r6.right, (r8 / 3) + r9, this.j);
        RectF r10 = this.l;
        float r12 = r10.left;
        int r13 = this.h;
        float r14 = r10.top;
        r11.drawLine(r12, ((r13 / 3) * 2) + r14, r10.right, ((r13 / 3) * 2) + r14, this.j);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.n = true;
        hc();
    }

    public final void setCropRatio(float r1) {
        this.i = r1;
        hc();
    }

    public final void setSetCroppedRectListener(@Nullable s r1) {
        this.o = r1;
    }
}
