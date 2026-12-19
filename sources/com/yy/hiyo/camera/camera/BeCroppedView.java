package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BeCroppedView extends YYFrameLayout implements s {

    @NotNull
    public static final a u = null;
    private int a;
    private int b;
    private RectF c;
    private final float d;

    @NotNull
    private Matrix f;

    @NotNull
    private final Matrix g;

    @NotNull
    private final PointF h;

    @NotNull
    private final PointF i;

    @NotNull
    private final PointF j;

    @NotNull
    private PointF k;
    private int l;
    private float m;
    private float n;
    private boolean o;
    private boolean p;

    @NotNull
    private String q;
    private int r;
    private int s;

    @Nullable
    private t t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        u = new a(null);
    }

    public BeCroppedView(@Nullable Context r2) {
        this(r2, null);
    }

    public BeCroppedView(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BeCroppedView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = 4.0f;
        this.f = new Matrix();
        this.g = new Matrix();
        this.h = new PointF();
        this.i = new PointF();
        this.j = new PointF();
        this.k = new PointF();
        this.m = 1.0f;
        this.n = 4.0f;
        this.q = "";
        setBackgroundColor(0);
    }

    private final void gc() {
        float[] r0 = new float[9];
        this.f.getValues(r0);
        float r1 = Math.abs(r0[0]) + Math.abs(r0[1]);
        float r2 = jc(this.r, this.s, this.a, this.b, true);
        float r3 = this.d * r2;
        this.n = r3;
        if (r1 >= r2) goto L6;
        float r4 = r2 / r1;
        this.f.postScale(r4, r4);
        return;
    L6:
        if (r1 <= r3) goto L10;
        float r5 = r3 / r1;
        this.f.postScale(r5, r5);
        return;
    }

    private final RectF getImageMatrixRect() {
        RectF r0 = new RectF();
        r0.set(0.0f, 0.0f, this.r, this.s);
        this.f.mapRect(r0);
        return r0;
    }

    private final void hc() {
        float r3 = 0.0f;
        RectF r0 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f.mapRect(r0);
        float[] r1 = new float[9];
        this.f.getValues(r1);
        float r6 = 2;
        float r2 = (r0.left + (r0.width() / r6)) - ((this.r / 2) * r1[0]);
        float r4 = r0.top + (r0.height() / r6);
        int r5 = this.s;
        float r7 = r1[4];
        float r8 = r4 - ((r5 / 2) * r7);
        float r9 = (this.r * r1[0]) + r2;
        float r10 = (r5 * r7) + r8;
        RectF r11 = this.c;
        RectF r12 = null;
        if (r11 != null) goto L6;
        Intrinsics.x("mFocusRect");
        r11 = null;
    L6:
        if (r2 <= r11.left) goto L12;
        float r13 = -r2;
        RectF r14 = this.c;
        if (r14 != null) goto L10;
        Intrinsics.x("mFocusRect");
        r14 = null;
    L10:
        float r15 = r14.left;
    L11:
        float r16 = r13 + r15;
    L22:
        RectF r17 = this.c;
        if (r17 != null) goto L26;
        Intrinsics.x("mFocusRect");
        r17 = null;
    L26:
        if (r8 <= r17.top) goto L33;
        float r18 = -r8;
        RectF r19 = this.c;
        if (r19 != null) goto L30;
        Intrinsics.x("mFocusRect");
    L31:
        float r20 = r12.top;
    L32:
        r3 = r18 + r20;
    L43:
        this.f.postTranslate(r16, r3);
        return;
    L30:
        r12 = r19;
        goto L31
    L33:
        RectF r21 = this.c;
        if (r21 != null) goto L37;
        Intrinsics.x("mFocusRect");
        r21 = null;
    L37:
        if (r10 >= r21.bottom) goto L43;
        r18 = -r10;
        RectF r22 = this.c;
        if (r22 != null) goto L41;
        Intrinsics.x("mFocusRect");
    L42:
        r20 = r12.bottom;
        goto L32
    L41:
        r12 = r22;
        goto L42
    L12:
        RectF r23 = this.c;
        if (r23 != null) goto L16;
        Intrinsics.x("mFocusRect");
        r23 = null;
    L16:
        if (r9 >= r23.right) goto L21;
        r13 = -r9;
        RectF r24 = this.c;
        if (r24 != null) goto L20;
        Intrinsics.x("mFocusRect");
        r24 = null;
    L20:
        r15 = r24.right;
        goto L11
    L21:
        r16 = 0.0f;
        goto L22
    }

    private final float jc(int r1, int r2, int r3, int r4, boolean r5) {
        float r6 = r3 / r1;
        float r7 = r4 / r2;
        if (r5 == false) goto L8;
        if (r6 <= r7) goto L11;
        return r6;
    L11:
        return r7;
    L8:
        if (r6 >= r7) goto L11;
        return r6;
    }

    private final void mc() {
        if (this.o == true) goto L5;
        return;
    L5:
        if (this.c == null) goto L23;
        this.l = 0;
        this.k = new PointF(getWidth() / 2.0f, getHeight() / 2.0f);
        RectF r1 = this.c;
        RectF r3 = null;
        if (r1 != null) goto L10;
        Intrinsics.x("mFocusRect");
        r1 = null;
    L10:
        this.a = (int) r1.width();
        RectF r2 = this.c;
        if (r2 != null) goto L13;
        Intrinsics.x("mFocusRect");
        r2 = null;
    L13:
        int r9 = (int) r2.height();
        this.b = r9;
        float r4 = jc(this.r, this.s, this.a, r9, true);
        this.n = this.d * r4;
        float r5 = jc(this.r, this.s, getWidth(), getHeight(), false);
        if (r5 <= r4) goto L16;
        r4 = r5;
    L16:
        this.f.setScale(r4, r4, getWidth() / 2.0f, getHeight() / 2.0f);
        float[] r6 = new float[9];
        this.f.getValues(r6);
        float r7 = 2;
        this.f.postTranslate(this.k.x - (r6[2] + ((getWidth() * r6[0]) / r7)), this.k.y - (r6[5] + ((getHeight() * r6[4]) / r7)));
        StringBuilder r8 = new StringBuilder();
        r8.append("initViewContent, mFocusRect:");
        RectF r10 = this.c;
        if (r10 != null) goto L19;
        Intrinsics.x("mFocusRect");
    L20:
        r8.append(r3);
        r8.append(", mMatrix:");
        r8.append(this.f);
        com.yy.base.logger.m.l("BeCroppedView", r8.toString(), new Object[0]);
        invalidate();
        return;
    L19:
        r3 = r10;
        goto L20
    }

    private final float pc() {
        float[] r0 = new float[9];
        this.f.getValues(r0);
        float r1 = Math.abs(r0[0]) + Math.abs(r0[1]);
        return this.n / r1;
    }

    private final float qc(float r1, float r2, float r3, float r4) {
        float r5 = r1 - r3;
        double r6 = r5 * r5;
        double r7 = r2 - r4;
        return (float) Math.sqrt(r6 + (r7 * r7));
    }

    private final float uc(PointF r3, PointF r4) {
        return qc(r3.x, r3.y, r4.x, r4.y);
    }

    @NotNull
    public final RectF getVideoRealRect() {
        RectF r0 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f.mapRect(r0);
        float[] r1 = new float[9];
        this.f.getValues(r1);
        float r5 = 2;
        float r2 = (r0.left + (r0.width() / r5)) - ((this.r / 2) * r1[0]);
        float r3 = r0.top + (r0.height() / r5);
        int r4 = this.s;
        float r6 = r1[4];
        float r7 = r3 - ((r4 / 2) * r6);
        return new RectF(r2, r7, (this.r * r1[0]) + r2, (r4 * r6) + r7);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(int r1, int r2) {
        this.r = r1;
        this.s = r2;
        mc();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        super.onDraw(r3);
        setLayerType(2, null);
        r3.concat(this.f);
        setLayerType(0, null);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.o = true;
        mc();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        if (this.p == true) goto L5;
        int r0 = r8.getAction() & 255;
        if (r0 == 0) goto L60;
        if (r0 != 1) goto L10;
    L59:
        this.l = 0;
    L61:
        postInvalidate();
        return true;
    L10:
        if (r0 != 2) goto L12;
        int r1 = this.l;
        if (r1 != 1) goto L27;
        com.yy.base.logger.m.l("BeCroppedView", "onTouchEvent,ACTION_MOVE,event.x=" + r8.getX() + ",event.y=" + r8.getY() + ",pA.x=" + this.h.x + ",pA.y=" + this.h.y, new Object[0]);
        this.f.set(this.g);
        this.f.postTranslate(r8.getX() - this.h.x, r8.getY() - this.h.y);
        StringBuilder r9 = new StringBuilder();
        r9.append("onTouchEvent,ACTION_MOVE,mMatrix=");
        r9.append(this.f);
        com.yy.base.logger.m.l("BeCroppedView", r9.toString(), new Object[0]);
    L26:
        hc();
        goto L61
    L27:
        if (r1 != 2) goto L61;
        if (r8.getPointerCount() < 2) goto L61;
        float r10 = qc(r8.getX(0), r8.getY(0), r8.getX(1), r8.getY(1));
        if (r10 <= 10.0f) goto L61;
        this.f.set(this.g);
        float r11 = Math.min(r10 / this.m, pc());
        RectF r2 = null;
        if (r11 >= 1.0f) goto L35;
        RectF r3 = new RectF(0.0f, 0.0f, this.r, this.s);
        this.f.mapRect(r3);
    L36:
        if (r3 == null) goto L61;
        float r4 = r3.left;
        RectF r5 = this.c;
        if (r5 != null) goto L41;
        Intrinsics.x("mFocusRect");
        r5 = null;
    L41:
        if (r4 < r5.left) goto L47;
        float r6 = r3.right;
        RectF r7 = this.c;
        if (r7 != null) goto L46;
        Intrinsics.x("mFocusRect");
        r7 = null;
    L46:
        if (r6 <= r7.right) goto L61;
    L47:
        float r12 = r3.top;
        RectF r13 = this.c;
        if (r13 != null) goto L51;
        Intrinsics.x("mFocusRect");
        r13 = null;
    L51:
        if (r12 >= r13.top) goto L61;
        float r14 = r3.bottom;
        RectF r15 = this.c;
        if (r15 != null) goto L55;
        Intrinsics.x("mFocusRect");
    L57:
        if (r14 <= r2.bottom) goto L61;
        Matrix r16 = this.f;
        PointF r17 = this.j;
        r16.postScale(r11, r11, r17.x, r17.y);
        gc();
        goto L26
    L55:
        r2 = r15;
        goto L57
    L35:
        Matrix r18 = this.f;
        PointF r19 = this.j;
        r18.postScale(r11, r11, r19.x, r19.y);
        gc();
        hc();
        r3 = null;
        goto L36
    L12:
        if (r0 == 5) goto L17;
        if (r0 == 6) goto L59;
    L17:
        if (r8.getActionIndex() > 1) goto L61;
        if (r8.getPointerCount() < 2) goto L61;
        this.h.set(r8.getX(0), r8.getY(0));
        this.i.set(r8.getX(1), r8.getY(1));
        PointF r20 = this.j;
        PointF r21 = this.h;
        float r22 = r21.x;
        PointF r23 = this.i;
        float r24 = 2;
        r20.set((r22 + r23.x) / r24, (r21.y + r23.y) / r24);
        this.m = uc(this.h, this.i);
        this.g.set(this.f);
        if (this.m <= 10.0f) goto L61;
        this.l = 2;
        goto L61
    L60:
        this.g.set(this.f);
        this.h.set(r8.getX(), r8.getY());
        this.i.set(r8.getX(), r8.getY());
        this.l = 1;
        com.yy.base.logger.m.l("BeCroppedView", "onTouchEvent,ACTION_DOWN,event.x=" + r8.getX() + ",event.y=" + r8.getY(), new Object[0]);
        goto L61
    L5:
        return super.onTouchEvent(r8);
    }

    @Override // com.yy.hiyo.camera.camera.s
    public void setCroppedRect(@NotNull RectF r2) {
        Intrinsics.checkNotNullParameter(r2, "rectF");
        this.c = r2;
        mc();
    }

    public final void setOnMediaSaveCompleteListener(@Nullable t r1) {
        this.t = r1;
    }
}
