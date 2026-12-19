package com.yy.appbase.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class StarBarView extends YYView {
    private int f;
    private int g;
    private int h;
    private float i;

    @Nullable
    private Bitmap j;

    @Nullable
    private Drawable k;
    private Paint l;

    @Nullable
    private a m;
    private boolean n;

    public interface a {
        void a(float r1);
    }

    public StarBarView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.n = true;
        d(r2, r3);
    }

    public StarBarView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.n = true;
        d(r2, r3);
    }

    private final void b(MotionEvent r4) {
        int r0 = (int) r4.getX();
        if (r0 >= 0) goto L6;
        r0 = 0;
    L6:
        if (r0 <= getMeasuredWidth()) goto L8;
        r0 = getMeasuredWidth();
    L8:
        int r5 = r4.getAction();
        if (r5 != 0) goto L11;
        setStarMark((r0 * 1.0f) / ((getMeasuredWidth() * 1.0f) / this.g));
        a r6 = this.m;
        if (r6 == null) goto L19;
    L18:
        r6.a(this.i);
    L19:
        invalidate();
        return;
    L11:
        if (r5 != 2) goto L19;
        setStarMark((r0 * 1.0f) / ((getMeasuredWidth() * 1.0f) / this.g));
        r6 = this.m;
        if (r6 == null) goto L19;
        goto L19
    }

    private final Bitmap c(Drawable r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        int r0 = this.h;
        Bitmap r1 = com.yy.base.memoryrecycle.b.a(r0, r0, Bitmap.Config.ARGB_8888);
        Canvas r2 = new Canvas(r1);
        int r3 = this.h;
        r5.setBounds(0, 0, r3, r3);
        r5.draw(r2);
        return r1;
    }

    private final void d(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.starDarkDrawable, R.attr.starDistance, R.attr.starLightDrawable, R.attr.starTotal, R.attr.starWidth});
        Intrinsics.checkNotNullExpressionValue(r5, "context.obtainStyledAttr… R.styleable.StarBarView)");
        this.f = (int) r5.getDimension(1, 4.0f);
        this.h = (int) r5.getDimension(4, 14.0f);
        this.g = r5.getInteger(3, 0);
        this.k = r5.getDrawable(0);
        this.j = c(r5.getDrawable(2));
        r5.recycle();
        Paint r6 = new Paint();
        this.l = r6;
        r6.setAntiAlias(true);
        Bitmap r7 = this.j;
        if (r7 == null) goto L9;
        Paint r8 = this.l;
        if (r8 != null) goto L7;
        Intrinsics.x("mPaint");
        r8 = null;
    L7:
        Shader.TileMode r1 = Shader.TileMode.CLAMP;
        r8.setShader(new BitmapShader(r7, r1, r1));
        return;
    }

    private final void setStarMark(float r3) {
        if (this.n == false) goto L5;
        float r4 = (float) Math.ceil(r3);
    L6:
        this.i = r4;
        invalidate();
        return;
    L5:
        float r0 = 10;
        r4 = (kotlin.math.a.b(r3 * r0) * 1.0f) / r0;
        goto L6
    }

    public final void e(int r1, float r2) {
        this.g = r1;
        setStarMark(r2);
    }

    public final void f(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "starDarkDrawable");
        this.k = r2;
    }

    public final void g(@NotNull Bitmap r2) {
        Intrinsics.checkNotNullParameter(r2, "starLightBitmap");
        this.j = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r14) {
        Intrinsics.checkNotNullParameter(r14, "canvas");
        super.onDraw(r14);
        if (this.j != null) goto L5;
        return;
    L5:
        if (this.k == null) goto L55;
        int r0 = this.g;
        boolean r1 = false;
        int r2 = 0;
    L8:
        if (r2 >= r0) goto L10;
        Drawable r3 = this.k;
        Intrinsics.e(r3);
        int r4 = this.f;
        int r5 = this.h;
        r3.setBounds((r4 + r5) * r2, 0, ((r4 + r5) * r2) + r5, r5);
        Drawable r6 = this.k;
        Intrinsics.e(r6);
        r6.draw(r14);
        r2 = r2 + 1;
        goto L8
    L10:
        float r7 = this.i;
        if (r7 <= 1.0f) goto L40;
        int r8 = this.h;
        float r9 = r8;
        float r10 = r8;
        Paint r11 = this.l;
        if (r11 != null) goto L15;
        Intrinsics.x("mPaint");
        Paint r12 = null;
    L16:
        r14.drawRect(0.0f, 0.0f, r9, r10, r12);
        float r13 = this.i;
        int r15 = 1;
        if ((r13 - ((int) r13)) != 0.0f) goto L19;
        r1 = true;
    L19:
        if (r1 == true) goto L21;
        int r16 = 1;
    L29:
        if (r16 >= (this.i - 1)) goto L35;
        r14.translate(this.f + this.h, 0.0f);
        int r17 = this.h;
        float r18 = r17;
        float r19 = r17;
        Paint r20 = this.l;
        if (r20 != null) goto L33;
        Intrinsics.x("mPaint");
        Paint r110 = null;
    L34:
        r14.drawRect(0.0f, 0.0f, r18, r19, r110);
        r16 = r16 + 1;
        goto L29
    L33:
        r110 = r20;
        goto L34
    L35:
        r14.translate(this.f + this.h, 0.0f);
        float r21 = this.h;
        float r22 = this.i;
        float r23 = 10;
        float r24 = r21 * ((kotlin.math.a.b((r22 - ((int) r22)) * r23) * 1.0f) / r23);
        float r111 = this.h;
        Paint r25 = this.l;
        if (r25 != null) goto L38;
        Intrinsics.x("mPaint");
        Paint r112 = null;
    L39:
        r14.drawRect(0.0f, 0.0f, r24, r111, r112);
        return;
    L38:
        r112 = r25;
    L21:
        if (r15 >= this.i) goto L56;
        r14.translate(this.f + this.h, 0.0f);
        int r26 = this.h;
        float r113 = r26;
        float r114 = r26;
        Paint r27 = this.l;
        if (r27 != null) goto L25;
        Intrinsics.x("mPaint");
        Paint r115 = null;
    L26:
        r14.drawRect(0.0f, 0.0f, r113, r114, r115);
        r15 = r15 + 1;
        goto L21
    L25:
        r115 = r27;
        goto L26
    L56:
        return;
    L15:
        r12 = r11;
        goto L16
    L40:
        int r28 = this.h;
        float r29 = r28 * r7;
        float r30 = r28;
        Paint r31 = this.l;
        if (r31 != null) goto L43;
        Intrinsics.x("mPaint");
        Paint r32 = null;
    L44:
        r14.drawRect(0.0f, 0.0f, r29, r30, r32);
        return;
    L43:
        r32 = r31;
        goto L44
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        int r4 = this.g;
        if (r4 <= 0) goto L5;
        int r5 = (this.h * r4) + (this.f * (r4 - 1));
    L6:
        setMeasuredDimension(r5, this.h);
        return;
    L5:
        r5 = 0;
        goto L6
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r2) {
        if (this.m == null) goto L7;
        if (r2 == null) goto L7;
        b(r2);
    L7:
        return super.onTouchEvent(r2);
    }
}
