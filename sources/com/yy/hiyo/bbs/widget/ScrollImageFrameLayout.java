package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import com.live.party.R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ScrollImageFrameLayout extends FrameLayout {

    @NotNull
    public static final a m = null;
    private float a;
    private float b;
    private int c;
    private boolean d;
    private int f;

    @Nullable
    private final Drawable g;

    @Nullable
    private final Drawable h;

    @Nullable
    private Bitmap i;

    @NotNull
    private final Paint j;

    @NotNull
    private final Matrix k;
    private final int l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    @JvmOverloads
    public ScrollImageFrameLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ScrollImageFrameLayout(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(r4, new int[]{R.attr.mask, R.attr.scroll, R.attr.scrollOrientation, R.attr.scrollTime, R.attr.speed, R.attr.src}, r5, 0);
        Intrinsics.checkNotNullExpressionValue(r6, "context.theme.obtainStyl…,\n            0\n        )");
        int r7 = r6.getInteger(4, 5);
        this.f = r6.getInteger(2, 0);
        this.b = r7;
        this.h = r6.getDrawable(5);
        this.d = r6.getBoolean(1, true);
        this.g = r6.getDrawable(0);
        this.l = r6.getInt(3, -1);
        r6.recycle();
        setWillNotDraw(false);
        this.j = new Paint();
        this.k = new Matrix();
    }

    public /* synthetic */ ScrollImageFrameLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void a() {
        if (f() == false) goto L5;
        int r0 = getMeasuredHeight();
        Bitmap r1 = this.i;
        Intrinsics.e(r1);
        int r2 = r1.getHeight();
    L6:
        this.c = (r0 / r2) + 1;
        return;
    L5:
        r0 = getMeasuredWidth();
        Bitmap r3 = this.i;
        Intrinsics.e(r3);
        r2 = r3.getWidth();
        goto L6
    }

    private final void b() {
        if (this.l > 0) goto L5;
        return;
    L5:
        if (f() == false) goto L7;
        Bitmap r0 = this.i;
        Intrinsics.e(r0);
        float r1 = r0.getHeight();
        float r2 = (this.l * 1000.0f) / 16.66f;
    L8:
        this.b = r1 / r2;
        return;
    L7:
        Bitmap r3 = this.i;
        Intrinsics.e(r3);
        r1 = r3.getWidth();
        r2 = this.l * 60.02401f;
        goto L8
    }

    private final Bitmap c(@androidx.annotation.Nullable Drawable r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof BitmapDrawable) == false) goto L12;
        BitmapDrawable r0 = (BitmapDrawable) r6;
        if (r0.getBitmap() == null) goto L12;
        return r0.getBitmap();
    L12:
        if (r6.getIntrinsicWidth() > 0) goto L14;
    L19:
        int r1 = getMeasuredWidth();
        int r3 = getMeasuredHeight();
        if (r6.getOpacity() == (-1)) goto L22;
    L21:
        Bitmap.Config r2 = Bitmap.Config.ARGB_8888;
    L23:
        Bitmap r4 = com.yy.base.memoryrecycle.b.a(r1, r3, r2);
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            YYBitmapFa…5\n            )\n        }");
        Canvas r5 = new Canvas(r4);
        r6.setBounds(0, 0, r5.getWidth(), r5.getHeight());
        r6.draw(r5);
        return r4;
    L22:
        r2 = Bitmap.Config.RGB_565;
        goto L23
    L14:
        if (r6.getIntrinsicHeight() <= 0) goto L19;
        r1 = r6.getIntrinsicWidth();
        r3 = r6.getIntrinsicHeight();
        if (r6.getOpacity() == (-1)) goto L22;
        goto L22
    }

    private final void d(Bitmap r2) {
        if (r2.isRecycled() == true) goto L6;
        r2.recycle();
        System.gc();
        Log.i("SrcScrollFrameLayout", "trigger recycleBitmap");
        return;
    }

    private final Bitmap e(Bitmap r4) {
        int r0 = r4.getWidth();
        int r1 = r4.getHeight();
        if (f() == false) goto L5;
        int r2 = getMeasuredWidth();
        int r3 = (r1 * r2) / r0;
    L6:
        Bitmap r5 = com.yy.base.memoryrecycle.b.f(r4, r2, r3, true);
        Intrinsics.checkNotNullExpressionValue(r5, "createScaledBitmap(origi…ewWidth, newHeight, true)");
        return r5;
    L5:
        int r6 = getMeasuredHeight();
        int r7 = (r0 * r6) / r1;
        r3 = r6;
        r2 = r7;
        goto L6
    }

    private final boolean f() {
        if (this.f == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private final void i() {
        Integer r1 = null;
        if (f() == false) goto L7;
        Bitmap r0 = this.i;
        if (r0 == null) goto L11;
        int r2 = r0.getHeight();
    L10:
        r1 = Integer.valueOf(r2);
    L11:
        if (r1 != null) goto L13;
    L15:
        this.a -= this.b;
        return;
    L13:
        if ((r1.intValue() + this.a) > 0.0f) goto L15;
        this.a = 0.0f;
        goto L15
    L7:
        Bitmap r3 = this.i;
        if (r3 == null) goto L11;
        r2 = r3.getWidth();
        goto L10
    }

    public final void g() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        invalidate();
    }

    public final void h() {
        if (this.d == true) goto L5;
        return;
    L5:
        this.d = false;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r7) {
        Intrinsics.checkNotNullParameter(r7, "canvas");
        super.onDraw(r7);
        if (this.i != null) goto L5;
        return;
    L5:
        i();
        int r0 = 0;
        int r1 = this.c;
    L7:
        if (r0 >= r1) goto L13;
        this.k.reset();
        if (f() == false) goto L11;
        Matrix r3 = this.k;
        Bitmap r4 = this.i;
        Intrinsics.e(r4);
        r3.postTranslate(0.0f, (r4.getHeight() * r0) + this.a);
    L12:
        Bitmap r2 = this.i;
        Intrinsics.e(r2);
        r7.drawBitmap(r2, this.k, this.j);
        r0 = r0 + 1;
        goto L7
    L11:
        Matrix r5 = this.k;
        Bitmap r6 = this.i;
        Intrinsics.e(r6);
        r5.postTranslate((r6.getWidth() * r0) + this.a, 0.0f);
        goto L12
    L13:
        this.k.reset();
        if (f() == false) goto L18;
        Bitmap r8 = this.i;
        Intrinsics.e(r8);
        if (((r8.getHeight() * this.c) - getMeasuredHeight()) >= Math.abs(this.a)) goto L22;
        Matrix r9 = this.k;
        int r10 = this.c;
        Bitmap r11 = this.i;
        Intrinsics.e(r11);
        r9.postTranslate(0.0f, (r10 * r11.getHeight()) + this.a);
    L21:
        Bitmap r12 = this.i;
        Intrinsics.e(r12);
        r7.drawBitmap(r12, this.k, this.j);
    L22:
        Drawable r13 = this.g;
        if (r13 == null) goto L28;
        Bitmap r14 = c(r13);
        if (r14 == null) goto L28;
        r7.drawBitmap(r14, 0.0f, 0.0f, this.j);
    L28:
        if (this.d == false) goto L34;
        invalidate();
        return;
    L34:
        return;
    L18:
        Bitmap r15 = this.i;
        Intrinsics.e(r15);
        if (((r15.getWidth() * this.c) - getMeasuredWidth()) >= Math.abs(this.a)) goto L22;
        Matrix r16 = this.k;
        int r17 = this.c;
        Bitmap r18 = this.i;
        Intrinsics.e(r18);
        r16.postTranslate((r17 * r18.getWidth()) + this.a, 0.0f);
        goto L21
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        Drawable r5 = this.h;
        if (r5 != null) goto L5;
        return;
    L5:
        if ((r5 instanceof BitmapDrawable) == true) goto L8;
        return;
    L8:
        if (getVisibility() != 8) goto L10;
        return;
    L10:
        if (r1 == 0) goto L18;
        if (r2 != 0) goto L14;
        return;
    L14:
        if (this.i != null) goto L19;
        Bitmap r6 = ((BitmapDrawable) this.h).getBitmap().copy(Bitmap.Config.RGB_565, true);
        Intrinsics.checkNotNullExpressionValue(r6, "compressBitmap");
        this.i = e(r6);
        b();
        a();
        d(r6);
        return;
    L19:
        return;
    }

    public final void setSrcBitmap(@NotNull Bitmap r4) {
        Intrinsics.checkNotNullParameter(r4, "srcBitmap");
        boolean r0 = this.d;
        if (r0 == false) goto L6;
        h();
    L6:
        if (r4.getConfig() != Bitmap.Config.RGB_565) goto L8;
    L11:
        Bitmap r1 = r4;
    L12:
        this.i = e(r1);
        b();
        a();
        d(r4);
        d(r1);
        if (r0 == false) goto L16;
        g();
        return;
    L16:
        return;
    L8:
        if (r4.isMutable() == false) goto L10;
        r4.setConfig(Bitmap.Config.RGB_565);
        goto L11
    L10:
        r1 = r4.copy(Bitmap.Config.RGB_565, true);
        Intrinsics.checkNotNullExpressionValue(r1, "srcBitmap.copy(Bitmap.Config.RGB_565, true)");
        goto L12
    }
}
