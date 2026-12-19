package com.yy.hiyo.camera.photo;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes6.dex */
public class ZoomImageView extends RecycleImageView implements View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener {
    private int A;
    private int B;
    private int C;
    private c D;
    private int E;
    private boolean F;
    private ImageView.ScaleType G;
    private Bitmap H;
    private float m;
    private float n;
    private float o;
    private boolean p;
    private d q;
    private final Matrix r;
    private final Matrix s;
    private final Matrix t;
    private final RectF u;
    private final float[] v;
    private e w;
    private f x;
    private View.OnLongClickListener y;
    private int z;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImageView.ScaleType.values().length];
            a = r0;
            r0[ImageView.ScaleType.FIT_START.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[ImageView.ScaleType.FIT_END.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private class b implements Runnable {
        private final float a;
        private final float b;
        private final float c;
        private final float d;
        final /* synthetic */ ZoomImageView f;

        b(ZoomImageView r1, float r2, float r3, float r4, float r5) {
            this.f = r1;
            this.c = r3;
            this.a = r4;
            this.b = r5;
            if (r2 >= r3) goto L5;
            float r6 = 1.07f;
        L6:
            this.d = r6;
            return;
        L5:
            r6 = 0.93f;
            goto L6
        }

        @Override // java.lang.Runnable
        public void run() {
            Matrix r0 = ZoomImageView.n(this.f);
            float r1 = this.d;
            r0.postScale(r1, r1, this.a, this.b);
            ZoomImageView.o(this.f);
            float r2 = this.f.getScale();
            float r3 = this.d;
            if (r3 <= 1.0f) goto L7;
            if (r2 >= this.c) goto L7;
        L10:
            ZoomImageView r4 = this.f;
            ZoomImageView.r(r4, r4, this);
            return;
        L7:
            if (r3 < 1.0f) goto L9;
        L11:
            float r5 = this.c / r2;
            ZoomImageView.n(this.f).postScale(r5, r5, this.a, this.b);
            ZoomImageView.o(this.f);
            return;
        L9:
            if (this.c >= r2) goto L11;
            goto L10
        }
    }

    private class c implements Runnable {
        private final g a;
        private int b;
        private int c;
        final /* synthetic */ ZoomImageView d;

        c(ZoomImageView r1, Context r2) {
            this.d = r1;
            this.a = new g(r2);
        }

        public void a() {
            this.a.c(true);
        }

        public void b(int r15, int r16, int r17, int r18) {
            RectF r1 = this.d.getDisplayRect();
            if (r1 != null) goto L5;
            return;
        L5:
            int r4 = Math.round(-r1.left);
            float r2 = r15;
            if (r2 >= r1.width()) goto L8;
            int r9 = Math.round(r1.width() - r2);
            int r8 = 0;
        L9:
            int r3 = Math.round(-r1.top);
            float r5 = r16;
            if (r5 >= r1.height()) goto L12;
            int r11 = Math.round(r1.height() - r5);
            int r10 = 0;
        L13:
            this.b = r4;
            this.c = r3;
            if (r4 != r9) goto L16;
            if (r3 != r11) goto L16;
            return;
        L16:
            this.a.b(r4, r3, r17, r18, r8, r9, r10, r11, 0, 0);
            return;
        L12:
            r10 = r3;
            r11 = r10;
            goto L13
        L8:
            r8 = r4;
            r9 = r8;
            goto L9
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.a() == false) goto L6;
            int r0 = this.a.d();
            int r1 = this.a.e();
            ZoomImageView.n(this.d).postTranslate(this.b - r0, this.c - r1);
            ZoomImageView r2 = this.d;
            r2.setImageMatrix(r2.getDisplayMatrix());
            this.b = r0;
            this.c = r1;
            ZoomImageView r3 = this.d;
            ZoomImageView.r(r3, r3, this);
            return;
        }
    }

    private class d extends GestureDetector.SimpleOnGestureListener implements ScaleGestureDetector.OnScaleGestureListener {
        private final ScaleGestureDetector a;
        private final GestureDetector b;
        private VelocityTracker c;
        private boolean d;
        private float f;
        private float g;
        private float h;
        private final float i;
        private final float j;
        final /* synthetic */ ZoomImageView k;

        d(ZoomImageView r1, Context r2) {
            this.k = r1;
            this.a = new ScaleGestureDetector(r2, this);
            GestureDetector r3 = new GestureDetector(r2, this);
            this.b = r3;
            r3.setOnDoubleTapListener(this);
            ViewConfiguration r4 = ViewConfiguration.get(r2);
            this.j = r4.getScaledMinimumFlingVelocity();
            this.i = r4.getScaledTouchSlop();
        }

        public boolean a() {
            return this.a.isInProgress();
        }

        public boolean b(MotionEvent r13) {
            if (this.b.onTouchEvent(r13) == false) goto L5;
            return true;
        L5:
            this.a.onTouchEvent(r13);
            int r0 = r13.getPointerCount();
            int r4 = 0;
            float r5 = 0.0f;
            float r6 = 0.0f;
        L6:
            if (r4 >= r0) goto L8;
            r5 = r5 + r13.getX(r4);
            r6 = r6 + r13.getY(r4);
            r4 = r4 + 1;
            goto L6
        L8:
            float r1 = r0;
            float r7 = r5 / r1;
            float r8 = r6 / r1;
            if (r1 == this.h) goto L14;
            this.d = false;
            VelocityTracker r9 = this.c;
            if (r9 == null) goto L13;
            r9.clear();
        L13:
            this.f = r7;
            this.g = r8;
        L14:
            this.h = r1;
            int r2 = r13.getAction();
            if (r2 == 0) goto L63;
            if (r2 == 1) goto L55;
            if (r2 != 2) goto L20;
            float r3 = r7 - this.f;
            float r10 = r8 - this.g;
            if (this.d == true) goto L33;
            if (Math.sqrt((r3 * r3) + (r10 * r10)) < this.i) goto L30;
            boolean r11 = true;
        L31:
            this.d = r11;
            goto L33
        L30:
            r11 = false;
        L33:
            if (this.d == false) goto L68;
            ZoomImageView.n(this.k).postTranslate(r3, r10);
            ZoomImageView.o(this.k);
            if (ZoomImageView.s(this.k) == true) goto L37;
        L51:
            this.f = r7;
            this.g = r8;
            VelocityTracker r12 = this.c;
            if (r12 == null) goto L68;
            r12.addMovement(r13);
            goto L68
        L37:
            if (ZoomImageView.t(this.k).a() == true) goto L51;
            if (ZoomImageView.u(this.k) == 2) goto L49;
            if (ZoomImageView.u(this.k) != 0) goto L45;
            if (r3 >= 1.0f) goto L49;
        L45:
            if (ZoomImageView.u(this.k) != 1) goto L51;
            if (r3 > (-1.0f)) goto L51;
        L49:
            if (this.k.getParent() == null) goto L51;
            this.k.getParent().requestDisallowInterceptTouchEvent(false);
        L68:
            return true;
        L20:
            if (r2 != 3) goto L68;
            this.h = 0.0f;
            VelocityTracker r14 = this.c;
            if (r14 == null) goto L68;
            r14.recycle();
            this.c = null;
            goto L68
        L55:
            if (this.d == false) goto L68;
            this.f = r7;
            this.g = r8;
            VelocityTracker r15 = this.c;
            if (r15 == null) goto L68;
            r15.addMovement(r13);
            this.c.computeCurrentVelocity(1000);
            float r16 = this.c.getXVelocity();
            float r17 = this.c.getYVelocity();
            if (Math.max(Math.abs(r16), Math.abs(r17)) < this.j) goto L68;
            if (this.k.getDrawable() == null) goto L68;
            ZoomImageView r18 = this.k;
            ZoomImageView.w(r18, new c(r18, r18.getContext()));
            ZoomImageView.v(this.k).b(this.k.getWidth(), this.k.getHeight(), (int) (-r16), (int) (-r17));
            ZoomImageView r19 = this.k;
            r19.post(ZoomImageView.v(r19));
            goto L68
        L63:
            VelocityTracker r20 = this.c;
            if (r20 != null) goto L66;
            this.c = VelocityTracker.obtain();
        L67:
            this.c.addMovement(r13);
            this.f = r7;
            this.g = r8;
            this.d = false;
            goto L68
        L66:
            r20.clear();
            goto L67
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent r8) {
            float r3 = this.k.getScale();     // Catch: Exception -> L15
            float r5 = r8.getX();     // Catch: Exception -> L15
            float r6 = r8.getY();     // Catch: Exception -> L15
            if (r3 >= ZoomImageView.y(this.k)) goto L7;
            ZoomImageView r9 = this.k;     // Catch: Exception -> L15
            b r0 = new b(r9, r3, ZoomImageView.y(r9), r5, r6);     // Catch: Exception -> L15
        L5:
            r9.post(r0);     // Catch: Exception -> L15
            return true;
        L7:
            if (r3 >= ZoomImageView.y(this.k)) goto L9;
        L11:
            r9 = this.k;     // Catch: Exception -> L15
            r0 = new b(r9, r3, ZoomImageView.z(r9), r5, r6);     // Catch: Exception -> L15
            goto L5
        L9:
            if (r3 >= ZoomImageView.x(this.k)) goto L11;
            r9 = this.k;     // Catch: Exception -> L15
            r0 = new b(r9, r3, ZoomImageView.z(r9), r5, r6);     // Catch: Exception -> L15
        L18:
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent r1) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent r2) {
            if (ZoomImageView.q(this.k) == null) goto L6;
            ZoomImageView.q(this.k).onLongClick(this.k);
            return;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector r9) {
            float r0 = this.k.getScale();
            float r1 = r9.getScaleFactor();
            if (this.k.getDrawable() != null) goto L5;
            return true;
        L5:
            if (r0 < ZoomImageView.x(this.k)) goto L9;
            if (r1 <= 1.0f) goto L9;
            return true;
        L9:
            if (r0 <= 0.75d) goto L11;
        L12:
            ZoomImageView.n(this.k).postScale(r1, r1, r9.getFocusX(), r9.getFocusY());
            ZoomImageView.o(this.k);
            return true;
        L11:
            if (r1 >= 1.0f) goto L12;
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector r1) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector r1) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent r4) {
            if (ZoomImageView.A(this.k) == null) goto L13;
            RectF r0 = this.k.getDisplayRect();
            if (r0 == null) goto L13;
            float r1 = r4.getX();
            float r5 = r4.getY();
            if (r0.contains(r1, r5) == false) goto L9;
            float r2 = (r1 - r0.left) / r0.width();
            float r6 = (r5 - r0.top) / r0.height();
            ZoomImageView.A(this.k).b(this.k, r2, r6);
            return true;
        L9:
            ZoomImageView.A(this.k).a(this.k);
            return true;
        L13:
            if (ZoomImageView.p(this.k) == null) goto L18;
            ZoomImageView.p(this.k).a(this.k, r4.getX(), r4.getY());
            return false;
        L18:
            return false;
        }
    }

    public interface e {
        void a(View r1);

        void b(View r1, float r2, float r3);
    }

    public interface f {
        void a(View r1, float r2, float r3);
    }

    @TargetApi(9)
    private static class g {
        private boolean a;
        private Object b;

        g(Context r2) {
            this.a = false;
            this.b = new OverScroller(r2);
        }

        public boolean a() {
            if (this.a == false) goto L6;
            return ((Scroller) this.b).computeScrollOffset();
        L6:
            return ((OverScroller) this.b).computeScrollOffset();
        }

        public void b(int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23) {
            if (this.a == false) goto L5;
            ((Scroller) this.b).fling(r14, r15, r16, r17, r18, r19, r20, r21);
            return;
        L5:
            ((OverScroller) this.b).fling(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
        }

        public void c(boolean r2) {
            if (this.a == false) goto L5;
            ((Scroller) this.b).forceFinished(r2);
            return;
        L5:
            ((OverScroller) this.b).forceFinished(r2);
        }

        public int d() {
            if (this.a == false) goto L6;
            return ((Scroller) this.b).getCurrX();
        L6:
            return ((OverScroller) this.b).getCurrX();
        }

        public int e() {
            if (this.a == false) goto L6;
            return ((Scroller) this.b).getCurrY();
        L6:
            return ((OverScroller) this.b).getCurrY();
        }
    }

    public ZoomImageView(Context r2) {
        this(r2, null);
    }

    public ZoomImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ZoomImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = 1.0f;
        this.n = 1.75f;
        this.o = 3.0f;
        this.p = true;
        this.r = new Matrix();
        this.s = new Matrix();
        this.t = new Matrix();
        this.u = new RectF();
        this.v = new float[9];
        this.E = 2;
        this.G = ImageView.ScaleType.FIT_CENTER;
        super.setScaleType(ImageView.ScaleType.MATRIX);
        setOnTouchListener(this);
        this.q = new d(this, r1);
        setIsZoomEnabled(true);
    }

    static /* synthetic */ e A(ZoomImageView r0) {
        return r0.w;
    }

    private void B() {
        C();
        setImageMatrix(getDisplayMatrix());
    }

    private void C() {
        RectF r0 = E(getDisplayMatrix());
        if (r0 != null) goto L5;
        return;
    L5:
        float r1 = r0.height();
        float r2 = r0.width();
        float r3 = getHeight();
        float r7 = 0.0f;
        if (r1 > r3) goto L15;
        int r8 = a.a[this.G.ordinal()];
        if (r8 == 1) goto L14;
        r3 = r3 - r1;
        if (r8 == 2) goto L12;
        r3 = r3 / 2.0f;
    L12:
        float r4 = r0.top;
    L13:
        float r5 = r3 - r4;
    L22:
        float r6 = getWidth();
        if (r2 > r6) goto L32;
        int r9 = a.a[this.G.ordinal()];
        if (r9 == 1) goto L30;
        float r10 = r6 - r2;
        if (r9 == 2) goto L29;
        r10 = r10 / 2.0f;
    L29:
        r7 = r10 - r0.left;
    L31:
        this.E = 2;
    L39:
        this.t.postTranslate(r7, r5);
        return;
    L30:
        r7 = -r0.left;
        goto L31
    L32:
        float r11 = r0.left;
        if (r11 <= 0.0f) goto L35;
        this.E = 0;
        r7 = -r11;
        goto L39
    L35:
        float r12 = r0.right;
        if (r12 >= r6) goto L38;
        r7 = r6 - r12;
        this.E = 1;
        goto L39
    L38:
        this.E = -1;
        goto L39
    L14:
        float r13 = r0.top;
    L17:
        r5 = -r13;
        goto L22
    L15:
        r13 = r0.top;
        if (r13 > 0.0f) goto L17;
        r4 = r0.bottom;
        if (r4 < r3) goto L13;
        r5 = 0.0f;
        goto L22
    }

    private void D(float r1, float r2, float r3) {
        if (r1 >= r2) goto L10;
        if (r2 >= r3) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("MidZoom should be less than MaxZoom");
    L10:
        throw new IllegalArgumentException("MinZoom should be less than MidZoom");
    }

    private RectF E(Matrix r5) {
        Drawable r0 = getDrawable();
        if (r0 == null) goto L6;
        this.u.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        r5.mapRect(this.u);
        return this.u;
    L6:
        return null;
    }

    @TargetApi(16)
    private void F(View r1, Runnable r2) {
        r1.postOnAnimation(r2);
    }

    private void H() {
        if (this.F == false) goto L5;
        super.setScaleType(ImageView.ScaleType.MATRIX);
        I(getDrawable());
        return;
    L5:
        G();
    }

    private void I(Drawable r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        float r0 = getWidth();
        float r1 = getHeight();
        int r2 = r9.getIntrinsicWidth();
        int r10 = r9.getIntrinsicHeight();
        this.r.reset();
        float r3 = r2;
        float r4 = r0 / r3;
        float r11 = r10;
        float r5 = r1 / r11;
        ImageView.ScaleType r6 = this.G;
        if (r6 != ImageView.ScaleType.CENTER) goto L8;
        this.r.postTranslate((r0 - r3) / 2.0f, (r1 - r11) / 2.0f);
    L28:
        G();
        return;
    L8:
        if (r6 != ImageView.ScaleType.CENTER_CROP) goto L12;
        float r7 = Math.max(r4, r5);
    L10:
        this.r.postScale(r7, r7);
        this.r.postTranslate((r0 - (r3 * r7)) / 2.0f, (r1 - (r11 * r7)) / 2.0f);
        goto L28
    L12:
        if (r6 != ImageView.ScaleType.CENTER_INSIDE) goto L14;
        r7 = Math.min(1.0f, Math.min(r4, r5));
        goto L10
    L14:
        RectF r8 = new RectF(0.0f, 0.0f, r3, r11);
        RectF r12 = new RectF(0.0f, 0.0f, r0, r1);
        int r13 = a.a[this.G.ordinal()];
        if (r13 != 1) goto L17;
        Matrix r14 = this.r;
        Matrix.ScaleToFit r15 = Matrix.ScaleToFit.START;
    L27:
        r14.setRectToRect(r8, r12, r15);
        goto L28
    L17:
        if (r13 != 2) goto L19;
        r14 = this.r;
        r15 = Matrix.ScaleToFit.END;
        goto L27
    L19:
        if (r13 != 3) goto L21;
        r14 = this.r;
        r15 = Matrix.ScaleToFit.CENTER;
        goto L27
    L21:
        if (r13 != 4) goto L28;
        r14 = this.r;
        r15 = Matrix.ScaleToFit.FILL;
        goto L27
    }

    static /* synthetic */ Matrix n(ZoomImageView r0) {
        return r0.t;
    }

    static /* synthetic */ void o(ZoomImageView r0) {
        r0.B();
    }

    static /* synthetic */ f p(ZoomImageView r0) {
        return r0.x;
    }

    static /* synthetic */ View.OnLongClickListener q(ZoomImageView r0) {
        return r0.y;
    }

    static /* synthetic */ void r(ZoomImageView r0, View r1, Runnable r2) {
        r0.F(r1, r2);
    }

    static /* synthetic */ boolean s(ZoomImageView r0) {
        return r0.p;
    }

    static /* synthetic */ d t(ZoomImageView r0) {
        return r0.q;
    }

    static /* synthetic */ int u(ZoomImageView r0) {
        return r0.E;
    }

    static /* synthetic */ c v(ZoomImageView r0) {
        return r0.D;
    }

    static /* synthetic */ c w(ZoomImageView r0, c r1) {
        r0.D = r1;
        return r1;
    }

    static /* synthetic */ float x(ZoomImageView r0) {
        return r0.o;
    }

    static /* synthetic */ float y(ZoomImageView r0) {
        return r0.n;
    }

    static /* synthetic */ float z(ZoomImageView r0) {
        return r0.m;
    }

    public void G() {
        Matrix r0 = this.t;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reset();
        setImageMatrix(getDisplayMatrix());
        C();
    }

    protected Matrix getDisplayMatrix() {
        this.s.set(this.r);
        this.s.postConcat(this.t);
        return this.s;
    }

    public final RectF getDisplayRect() {
        C();
        return E(getDisplayMatrix());
    }

    public float getMaxScale() {
        return this.o;
    }

    public float getMidScale() {
        return this.n;
    }

    public float getMinScale() {
        return this.m;
    }

    public final float getScale() {
        this.t.getValues(this.v);
        return this.v[0];
    }

    @Override // android.widget.ImageView
    public final ImageView.ScaleType getScaleType() {
        return this.G;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.F == false) goto L14;
        int r0 = getTop();
        int r1 = getRight();
        int r2 = getBottom();
        int r3 = getLeft();
        if (r0 == this.z) goto L7;
    L12:
        I(getDrawable());
        this.z = r0;
        this.A = r1;
        this.B = r2;
        this.C = r3;
        return;
    L7:
        if (r2 != this.B) goto L12;
        if (r3 != this.C) goto L12;
        if (r1 != this.A) goto L12;
        return;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r10, MotionEvent r11) {
        boolean r2 = false;
        if (this.F == false) goto L27;
        int r0 = r11.getAction();
        if (r0 == 0) goto L16;
        if (r0 == 1) goto L11;
        if (r0 == 3) goto L11;
    L21:
        d r12 = this.q;
        if (r12 == null) goto L29;
        if (r12.b(r11) == false) goto L29;
        return true;
    L29:
        return r2;
    L11:
        if (getScale() >= this.m) goto L21;
        RectF r1 = getDisplayRect();
        if (r1 == null) goto L21;
        r10.post(new b(this, getScale(), this.m, r1.centerX(), r1.centerY()));
        r2 = true;
        goto L21
    L16:
        if (r10.getParent() == null) goto L18;
        r10.getParent().requestDisallowInterceptTouchEvent(true);
    L18:
        c r13 = this.D;
        if (r13 == null) goto L21;
        r13.a();
        this.D = null;
        goto L21
    L27:
        return false;
    }

    public void setAllowParentInterceptOnEdge(boolean r1) {
        this.p = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        this.H = r1;
        H();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r1) {
        super.setImageDrawable(r1);
        H();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        H();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r1) {
        super.setImageURI(r1);
        H();
    }

    public final void setIsZoomEnabled(boolean r1) {
        this.F = r1;
        H();
    }

    public void setMaxScale(float r3) {
        D(this.m, this.n, r3);
        this.o = r3;
    }

    public void setMidScale(float r3) {
        D(this.m, r3, this.o);
        this.n = r3;
    }

    public void setMinScale(float r3) {
        D(r3, this.n, this.o);
        this.m = r3;
    }

    @Override // android.view.View
    public final void setOnLongClickListener(View.OnLongClickListener r1) {
        this.y = r1;
    }

    public final void setOnPhotoTapListener(e r1) {
        this.w = r1;
    }

    public final void setOnViewTapListener(f r1) {
        this.x = r1;
    }

    @Override // android.widget.ImageView
    public final void setScaleType(ImageView.ScaleType r3) {
        if (r3 == ImageView.ScaleType.MATRIX) goto L9;
        if (r3 == this.G) goto L10;
        this.G = r3;
        H();
        return;
    L10:
        return;
    L9:
        throw new IllegalArgumentException(r3.name() + " is not supported in ZoomImageView");
    }
}
