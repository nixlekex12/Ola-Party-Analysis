package com.yy.weight;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ClipLayout extends FrameLayout {
    private boolean a;

    @NotNull
    private final a b;

    @NotNull
    private Paint c;

    @Nullable
    private int[] d;

    @Nullable
    private Bitmap f;
    private boolean g;

    @Nullable
    private Bitmap h;
    private int i;

    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ ClipLayout a;

        a(ClipLayout r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ClipLayout r0 = this.a;
            ClipLayout.b(r0, !ClipLayout.a(r0));
            if (ClipLayout.a(this.a) == true) goto L5;
            return true;
        L5:
            this.a.invalidate();
            return true;
        }
    }

    @JvmOverloads
    public ClipLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ClipLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        a r5 = new a(this);
        this.b = r5;
        getViewTreeObserver().addOnPreDrawListener(r5);
        Paint r6 = new Paint();
        r6.setAntiAlias(true);
        r6.setStyle(Paint.Style.FILL);
        this.c = r6;
        this.i = -1;
    }

    public /* synthetic */ ClipLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ boolean a(ClipLayout r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(ClipLayout r0, boolean r1) {
        r0.a = r1;
    }

    private final void c(Bitmap r4, Canvas r5) {
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        r5.drawBitmap(r4, 0.0f, 0.0f, this.c);
        this.c.setXfermode(null);
    }

    private final Bitmap d(View r10) {
        Bitmap r0 = (Bitmap) r10.getTag();
        if (r0 != null) goto L5;
    L13:
        r0 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ALPHA_8);
        r10.setTag(r0);
    L14:
        Intrinsics.e(r0);
        return r0;
    L5:
        if (r0.getWidth() != getWidth()) goto L13;
        if (r0.getHeight() != getHeight()) goto L13;
        if (this.d != null) goto L12;
        this.d = new int[getWidth() * getHeight()];
    L12:
        int[] r2 = this.d;
        Intrinsics.e(r2);
        r0.setPixels(r2, 0, getWidth(), 0, 0, getWidth(), getHeight());
        goto L14
    }

    private final void e(int r3, int r4) {
        Bitmap r0 = this.f;
        if (r0 == null) goto L14;
        Intrinsics.e(r0);
        if (r0.getWidth() != r3) goto L14;
        Bitmap r1 = this.f;
        Intrinsics.e(r1);
        if (r1.getHeight() != r4) goto L14;
        int[] r2 = this.d;
        if (r2 == null) goto L13;
        Intrinsics.e(r2);
        if (r2.length != (r3 * r4)) goto L13;
        return;
    L13:
        this.d = new int[r3 * r4];
        return;
    L14:
        this.f = Bitmap.createBitmap(r3, r4, Bitmap.Config.ALPHA_8);
        if (this.d == null) goto L20;
        this.d = new int[r3 * r4];
        return;
    }

    private final void f(Bitmap r4, Canvas r5) {
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        r5.drawBitmap(r4, 0.0f, 0.0f, this.c);
        this.c.setXfermode(null);
    }

    private final int g(int r3) {
        int r0 = this.i;
        if (r0 > 0) goto L5;
        return r3;
    L5:
        return (r3 + (r0 - 1)) % r0;
    }

    private final int h(Canvas r9) {
        return r9.saveLayer(0.0f, 0.0f, r9.getWidth(), r9.getHeight(), this.c, 31);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        h(r3);
        super.dispatchDraw(r3);
        Bitmap r0 = this.f;
        if (r0 != null) goto L5;
    L8:
        this.h = null;
        return;
    L5:
        if (this.g == false) goto L7;
        f(r0, r3);
        goto L8
    L7:
        c(r0, r3);
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r9) {
        Intrinsics.checkNotNullParameter(r9, "event");
        if (r9.getAction() != 0) goto L5;
        this.i = -1;
        int r1 = getChildCount();
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L32;
        View r4 = getChildAt(r3);
        if ((r4 instanceof ClipMask) == false) goto L30;
        Object r5 = r4.getTag();
        if (r5 == null) goto L30;
        if ((r5 instanceof Bitmap) == false) goto L30;
        Bitmap r6 = (Bitmap) r5;
        int r7 = r6.getWidth();
        int r8 = (int) r9.getX();
        boolean r10 = true;
        if (r8 < 0) goto L18;
        if (r8 >= r7) goto L18;
        boolean r11 = true;
    L19:
        if (r11 == false) goto L30;
        int r12 = r6.getHeight();
        int r13 = (int) r9.getY();
        if (r13 < 0) goto L24;
        if (r13 >= r12) goto L24;
    L25:
        if (r10 == false) goto L30;
        if (r6.getPixel((int) r9.getX(), (int) r9.getY()) != 0) goto L30;
        this.i = r3;
    L24:
        r10 = false;
    L18:
        r11 = false;
    L30:
        if (this.i != (-1)) goto L32;
        r3 = r3 + 1;
    L32:
        boolean r14 = super.dispatchTouchEvent(r9);
        this.i = -1;
        return r14;
    L5:
        return super.dispatchTouchEvent(r9);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(@NotNull Canvas r11, @NotNull View r12, long r13) {
        Intrinsics.checkNotNullParameter(r11, "canvas");
        Intrinsics.checkNotNullParameter(r12, "child");
        if ((r12 instanceof ClipMask) == false) goto L22;
        e(r11.getWidth(), r11.getHeight());
        Bitmap r0 = this.f;
        if (r0 == null) goto L10;
        int[] r3 = this.d;
        if (r3 == null) goto L9;
        Intrinsics.e(r3);
        r0.setPixels(r3, 0, r0.getWidth(), 0, 0, r0.getWidth(), r0.getHeight());
    L9:
        super.drawChild(new Canvas(r0), r12, r13);
    L10:
        Bitmap r14 = this.h;
        if (r14 != null) goto L13;
    L16:
        Bitmap r15 = d(r12);
        Canvas r16 = new Canvas(r15);
        Bitmap r17 = this.f;
        Intrinsics.e(r17);
        r16.drawBitmap(r17, 0.0f, 0.0f, null);
        if (this.g == false) goto L19;
        c(r15, r11);
    L20:
        h(r11);
        this.h = r15;
        return false;
    L19:
        f(r15, r11);
        goto L20
    L13:
        if (this.g == false) goto L15;
        Bitmap r1 = this.f;
        Intrinsics.e(r1);
        f(r14, new Canvas(r1));
        f(r14, r11);
        goto L16
    L15:
        Bitmap r2 = this.f;
        Intrinsics.e(r2);
        c(r14, new Canvas(r2));
        c(r14, r11);
        goto L16
    L22:
        return super.drawChild(r11, r12, r13);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r1, int r2) {
        return g(super.getChildDrawingOrder(r1, r2));
    }

    @Override // android.view.ViewGroup
    protected boolean isChildrenDrawingOrderEnabled() {
        if (this.i == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.b);
        super.onDetachedFromWindow();
        int r0 = getChildCount();
    L3:
        r0 = r0 - 1;
        if ((-1) >= r0) goto L14;
        View r2 = getChildAt(r0);
        if ((r2 instanceof ClipMask) == false) goto L3;
        Object r3 = r2.getTag();
        if (r3 != null) goto L10;
    L12:
        r2.setTag(null);
        goto L3
    L10:
        if ((r3 instanceof Bitmap) == false) goto L12;
        ((Bitmap) r3).recycle();
        goto L12
    L14:
        Bitmap r1 = this.f;
        if (r1 == null) goto L17;
        r1.recycle();
    L17:
        this.f = null;
    }

    public final void setReversal(boolean r1) {
        this.g = r1;
    }
}
