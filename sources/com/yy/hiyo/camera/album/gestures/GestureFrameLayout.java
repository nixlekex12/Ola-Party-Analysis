package com.yy.hiyo.camera.album.gestures;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GestureFrameLayout extends YYFrameLayout {

    @NotNull
    public static final b g = null;

    @NotNull
    private final c a;

    @NotNull
    private final Matrix b;

    @NotNull
    private final Matrix c;

    @NotNull
    private final float[] d;

    @Nullable
    private MotionEvent f;

    public static final class a implements c.e {
        final /* synthetic */ GestureFrameLayout a;

        a(GestureFrameLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.album.gestures.c.e
        public void a(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "state");
            GestureFrameLayout.gc(this.a, r2);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(b r0, int r1, int r2, int r3) {
            return r0.b(r1, r2, r3);
        }

        private final int b(int r2, int r3, int r4) {
            if (r4 != (-2)) goto L6;
            return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r2), 0);
        L6:
            return ViewGroup.getChildMeasureSpec(r2, r3, r4);
        }
    }

    static {
        g = new b(null);
    }

    @JvmOverloads
    public GestureFrameLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GestureFrameLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        c r5 = new c(this);
        this.a = r5;
        this.b = new Matrix();
        this.c = new Matrix();
        this.d = new float[2];
        r5.B(new a(this));
    }

    public /* synthetic */ GestureFrameLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void gc(GestureFrameLayout r0, j r1) {
        r0.jc(r1);
    }

    private final MotionEvent hc(MotionEvent r5, Matrix r6) {
        this.d[0] = r5.getX();
        this.d[1] = r5.getY();
        r6.mapPoints(this.d);
        MotionEvent r7 = MotionEvent.obtain(r5);
        float[] r8 = this.d;
        r7.setLocation(r8[0], r8[1]);
        Intrinsics.checkNotNullExpressionValue(r7, "copy");
        return r7;
    }

    private final void jc(j r2) {
        r2.b(this.b);
        this.b.invert(this.c);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public void addView(@NotNull View r2, int r3, @NotNull ViewGroup.LayoutParams r4) {
        Intrinsics.checkNotNullParameter(r2, "child");
        Intrinsics.checkNotNullParameter(r4, "params");
        if (getChildCount() != 0) goto L7;
        super.addView(r2, r3, r4);
        return;
    L7:
        throw new IllegalArgumentException("GestureFrameLayout can contain only one child");
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        r2.save();
        r2.concat(this.b);
        super.dispatchDraw(r2);
        r2.restore();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.f = r2;
        MotionEvent r3 = hc(r2, this.c);
        boolean r0 = super.dispatchTouchEvent(r3);     // Catch: Throwable -> L6
        r3.recycle();
        return r0;
    L6:
        th = move-exception;
        r3.recycle();
        throw th;
    }

    @NotNull
    public final c getController() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(@NotNull View r4, int r5, int r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r4, "child");
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        int r2 = (((getPaddingLeft() + getPaddingRight()) + r1.leftMargin) + r1.rightMargin) + r6;
        int r9 = (((getPaddingTop() + getPaddingBottom()) + r1.topMargin) + r1.bottomMargin) + r8;
        b r10 = g;
        r4.measure(b.a(r10, r5, r2, r1.width), b.a(r10, r7, r9, r1.height));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "ev");
        MotionEvent r3 = this.f;
        if (r3 == null) goto L5;
        c r0 = this.a;
        Intrinsics.e(r3);
        return r0.Q(this, r3);
    L5:
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        if (getChildCount() != 0) goto L5;
        View r4 = null;
    L6:
        if (r4 == null) goto L9;
        this.a.F().m(r4.getMeasuredWidth(), r4.getMeasuredHeight());
        this.a.l0();
        return;
    L9:
        return;
    L5:
        r4 = getChildAt(0);
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.a.F().n((r1 - getPaddingLeft()) - getPaddingRight(), (r2 - getPaddingTop()) - getPaddingBottom());
        this.a.l0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        MotionEvent r3 = this.f;
        if (r3 == null) goto L5;
        c r0 = this.a;
        Intrinsics.e(r3);
        return r0.onTouch(this, r3);
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r3) {
        super.requestDisallowInterceptTouchEvent(r3);
        if (r3 == false) goto L6;
        MotionEvent r4 = MotionEvent.obtain(this.f);
        r4.setAction(3);
        c r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r4, "cancel");
        r0.Q(this, r4);
        r4.recycle();
        return;
    }
}
