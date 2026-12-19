package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.VersionUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImageViewTouchBase extends YYImageView {
    public static final String F = null;
    protected static boolean G;
    protected RectF A;
    protected RectF B;
    private Animator C;
    private e D;
    private f E;
    protected Matrix d;
    protected Matrix f;
    protected Matrix g;
    protected Runnable h;
    protected boolean i;
    protected float j;
    protected float k;
    protected boolean l;
    protected boolean m;
    protected final Matrix n;
    protected final float[] o;
    protected DisplayType p;
    protected boolean q;
    protected boolean r;
    protected int s;
    protected int t;
    protected int u;
    protected PointF v;
    protected RectF w;
    protected RectF x;
    protected RectF y;
    protected PointF z;

    public static final enum DisplayType extends Enum<DisplayType> {
        private static final /* synthetic */ DisplayType[] $VALUES = null;
        public static final DisplayType FIT_IF_BIGGER = null;
        public static final DisplayType FIT_TO_SCREEN = null;
        public static final DisplayType NONE = null;

        static {
            DisplayType r0 = new DisplayType("NONE", 0);
            NONE = r0;
            DisplayType r1 = new DisplayType("FIT_TO_SCREEN", 1);
            FIT_TO_SCREEN = r1;
            DisplayType r3 = new DisplayType("FIT_IF_BIGGER", 2);
            FIT_IF_BIGGER = r3;
            $VALUES = new DisplayType[]{r0, r1, r3};
        }

        private DisplayType(String r1, int r2) {
            super(r1, r2);
        }

        public static DisplayType valueOf(String r1) {
            return (DisplayType) Enum.valueOf(DisplayType.class, r1);
        }

        public static DisplayType[] values() {
            return (DisplayType[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ Drawable a;
        final /* synthetic */ Matrix b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ ImageViewTouchBase f;

        a(ImageViewTouchBase r1, Drawable r2, Matrix r3, float r4, float r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f.H(this.a, this.b, this.c, this.d);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        float a;
        float b;
        final /* synthetic */ ValueAnimator c;
        final /* synthetic */ ValueAnimator d;
        final /* synthetic */ ImageViewTouchBase f;

        b(ImageViewTouchBase r1, ValueAnimator r2, ValueAnimator r3) {
            this.f = r1;
            this.c = r2;
            this.d = r3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r7) {
            float r8 = ((Float) this.c.getAnimatedValue()).floatValue();
            float r0 = ((Float) this.d.getAnimatedValue()).floatValue();
            this.f.z(r8 - this.a, r0 - this.b);
            this.a = r8;
            this.b = r0;
            this.f.postInvalidateOnAnimation();
        }
    }

    class c implements Animator.AnimatorListener {
        final /* synthetic */ ImageViewTouchBase a;

        c(ImageViewTouchBase r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r4) {
            ImageViewTouchBase r5 = this.a;
            RectF r6 = r5.n(r5.f, true, true);
            float r0 = r6.left;
            if (r0 == 0.0f) goto L5;
        L6:
            this.a.E(r0, r6.top);
            return;
        L5:
            if (r6.top != 0.0f) goto L6;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ float a;
        final /* synthetic */ float b;
        final /* synthetic */ ImageViewTouchBase c;

        d(ImageViewTouchBase r1, float r2, float r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            float r5 = ((Float) r4.getAnimatedValue()).floatValue();
            this.c.N(r5, this.a, this.b);
            this.c.postInvalidateOnAnimation();
        }
    }

    public interface e {
        void a(Drawable r1);
    }

    public interface f {
        void a(boolean r1, int r2, int r3, int r4, int r5);
    }

    static {
        F = VersionUtils.g();
        G = false;
    }

    public ImageViewTouchBase(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ImageViewTouchBase(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.d = new Matrix();
        this.f = new Matrix();
        this.h = null;
        this.i = false;
        this.j = -1.0f;
        this.k = -1.0f;
        this.n = new Matrix();
        this.o = new float[9];
        this.p = DisplayType.FIT_IF_BIGGER;
        this.v = new PointF();
        this.w = new RectF();
        this.x = new RectF();
        this.y = new RectF();
        this.z = new PointF();
        this.A = new RectF();
        this.B = new RectF();
        t(r2, r3, r4);
    }

    protected void A(float r2, float r3, float r4) {
        this.f.postScale(r2, r2, r3, r4);
        setImageMatrix(getImageViewMatrix());
    }

    protected void B(float r3, float r4) {
        if (r3 == 0.0f) goto L5;
    L6:
        this.f.postTranslate(r3, r4);
        setImageMatrix(getImageViewMatrix());
        return;
    L5:
        if (r4 != 0.0f) goto L6;
    }

    public void C(Matrix r2) {
        s(r2, 0);
        s(r2, 4);
        s(r2, 2);
        s(r2, 5);
    }

    public void D() {
        if (G == false) goto L5;
        Log.i("ImageViewTouchBase", "resetMatrix");
    L5:
        this.f = new Matrix();
        float r0 = o(getDisplayType());
        setImageMatrix(getImageViewMatrix());
        if (r0 == getScale()) goto L8;
        M(r0);
    L8:
        postInvalidate();
    }

    public void E(float r3, float r4) {
        z(r3, r4);
    }

    protected void F(float r7, float r8, long r9) {
        ValueAnimator r10 = h.ofFloat(new float[]{0.0f, r7}).setDuration(r9);
        ValueAnimator r11 = h.ofFloat(new float[]{0.0f, r8}).setDuration(r9);
        com.yy.base.ani.a.c(r10, this, "ImageViewTouchBase");
        com.yy.base.ani.a.c(r11, this, "ImageViewTouchBase");
        J();
        AnimatorSet r3 = com.yy.base.ani.f.a();
        this.C = r3;
        com.yy.base.ani.a.c(r3, this, "");
        ((AnimatorSet) this.C).playTogether(new Animator[]{r10, r11});
        this.C.setDuration(r9);
        this.C.setInterpolator(new DecelerateInterpolator());
        this.C.start();
        com.yy.base.ani.a.c(this.C, this, "ImageViewTouchBase");
        r11.addUpdateListener(new b(this, r10, r11));
        this.C.addListener(new c(this));
    }

    public void G(Bitmap r2, Matrix r3, float r4, float r5) {
        if (r2 == null) goto L4;
        H(new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch.graphics.a(r2), r3, r4, r5);
        return;
    L4:
        H(null, r3, r4, r5);
    }

    public void H(Drawable r8, Matrix r9, float r10, float r11) {
        if (getWidth() > 0) goto L6;
        this.h = new a(this, r8, r9, r10, r11);
        return;
    L6:
        I(r8, r9, r10, r11);
    }

    protected void I(Drawable r5, Matrix r6, float r7, float r8) {
        this.d.reset();
        super.setImageDrawable(r5);
        if (r7 != (-1.0f)) goto L5;
    L16:
        this.k = -1.0f;
        this.j = -1.0f;
        this.m = false;
        this.l = false;
    L17:
        if (r6 == null) goto L19;
        this.g = new Matrix(r6);
    L19:
        this.r = true;
        K(r5);
        requestLayout();
        return;
    L5:
        if (r8 == (-1.0f)) goto L16;
        float r9 = Math.min(r7, r8);
        float r10 = Math.max(r9, r8);
        this.k = r9;
        this.j = r10;
        this.m = true;
        this.l = true;
        if (getDisplayType() == DisplayType.FIT_TO_SCREEN) goto L11;
        if (getDisplayType() != DisplayType.FIT_IF_BIGGER) goto L17;
    L11:
        if (this.k < 1.0f) goto L14;
        this.m = false;
        this.k = -1.0f;
    L14:
        if (this.j > 1.0f) goto L17;
        this.l = true;
        this.j = -1.0f;
        goto L17
    }

    protected void J() {
        Animator r0 = this.C;
        if (r0 == null) goto L6;
        r0.cancel();
        this.C = null;
        return;
    }

    protected void K(Drawable r4) {
        if (r4 == null) goto L4;
        this.w.set(0.0f, 0.0f, r4.getIntrinsicWidth(), r4.getIntrinsicHeight());
        return;
    L4:
        this.w.setEmpty();
    }

    protected void L(RectF r1, PointF r2) {
    }

    protected void M(float r3) {
        if (G == false) goto L6;
        Log.i("ImageViewTouchBase", "zoomTo: " + r3);
    L6:
        if (r3 <= getMaxScale()) goto L9;
        r3 = getMaxScale();
    L9:
        if (r3 >= getMinScale()) goto L11;
        r3 = getMinScale();
    L11:
        PointF r0 = getCenter();
        N(r3, r0.x, r0.y);
    }

    protected void N(float r2, float r3, float r4) {
        if (r2 <= getMaxScale()) goto L5;
        r2 = getMaxScale();
    L5:
        A(r2 / getScale(), r3, r4);
        y(getScale());
        h(true, true);
    }

    protected void O(float r5, float r6, float r7, long r8) {
        if (r5 <= getMaxScale()) goto L5;
        r5 = getMaxScale();
    L5:
        float r0 = getScale();
        Matrix r1 = new Matrix(this.f);
        r1.postScale(r5, r5, r6, r7);
        RectF r2 = n(r1, true, true);
        float r9 = r6 + (r2.left * r5);
        float r10 = r7 + (r2.top * r5);
        J();
        ValueAnimator r11 = h.ofFloat(new float[]{r0, r5});
        r11.setDuration(r8);
        r11.setInterpolator(new DecelerateInterpolator(1.0f));
        r11.addUpdateListener(new d(this, r9, r10));
        com.yy.base.ani.a.c(r11, this, "ImageViewTouchBase");
        r11.start();
    }

    public void P(float r8, long r9) {
        PointF r0 = getCenter();
        O(r8, r0.x, r0.y, r9);
    }

    public float getBaseScale() {
        return r(this.d);
    }

    public boolean getBitmapChanged() {
        return this.r;
    }

    public RectF getBitmapRect() {
        return m(this.f);
    }

    protected PointF getCenter() {
        return this.v;
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.f);
    }

    public DisplayType getDisplayType() {
        return this.p;
    }

    public Matrix getImageViewMatrix() {
        return p(this.f);
    }

    public float getMaxScale() {
        if (this.j != (-1.0f)) goto L6;
        this.j = i();
    L6:
        return this.j;
    }

    public float getMinScale() {
        if (G == false) goto L6;
        Log.i("ImageViewTouchBase", "getMinScale, mMinZoom: " + this.k);
    L6:
        if (this.k != (-1.0f)) goto L9;
        this.k = j();
    L9:
        return this.k;
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return r(this.f);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void h(boolean r3, boolean r4) {
        if (getDrawable() != null) goto L5;
        return;
    L5:
        RectF r5 = n(this.f, r3, r4);
        float r6 = r5.left;
        if (r6 == 0.0f) goto L8;
    L9:
        B(r6, r5.top);
        return;
    L8:
        if (r5.top != 0.0f) goto L9;
    }

    protected float i() {
        if (getDrawable() != null) goto L6;
        return 1.0f;
    L6:
        float r0 = Math.max(this.w.width() / this.A.width(), this.w.height() / this.A.height()) * 4.0f;
        if (G == false) goto L9;
        Log.i("ImageViewTouchBase", "computeMaxZoom: " + r0);
    L9:
        return r0;
    }

    protected float j() {
        if (G == false) goto L6;
        Log.i("ImageViewTouchBase", "computeMinZoom");
    L6:
        if (getDrawable() != null) goto L8;
        return 1.0f;
    L8:
        float r0 = Math.min(1.0f, 1.0f / r(this.d));
        if (G == false) goto L11;
        Log.i("ImageViewTouchBase", "computeMinZoom: " + r0);
    L11:
        return r0;
    }

    protected void k(Drawable r2) {
        e r0 = this.D;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    protected void l(int r7, int r8, int r9, int r10) {
        f r0 = this.E;
        if (r0 == null) goto L6;
        r0.a(true, r7, r8, r9, r10);
        return;
    }

    protected RectF m(Matrix r3) {
        p(r3).mapRect(this.x, this.w);
        return this.x;
    }

    protected RectF n(Matrix r7, boolean r8, boolean r9) {
        if (getDrawable() == null) goto L5;
        this.y.set(0.0f, 0.0f, 0.0f, 0.0f);
        RectF r10 = m(r7);
        float r0 = r10.height();
        float r2 = r10.width();
        if (r9 == true) goto L9;
    L17:
        float r11 = 0.0f;
    L18:
        if (r8 == true) goto L20;
    L29:
        float r12 = 0.0f;
    L30:
        this.y.set(r12, r11, 0.0f, 0.0f);
        return this.y;
    L20:
        if (r2 >= this.A.width()) goto L23;
        float r13 = (this.A.width() - r2) / 2.0f;
        float r14 = r10.left - this.A.left;
    L22:
        r12 = r13 - r14;
        goto L30
    L23:
        float r15 = r10.left;
        RectF r1 = this.A;
        float r3 = r1.left;
        if (r15 <= r3) goto L26;
        r12 = -(r15 - r3);
        goto L30
    L26:
        r14 = r10.right;
        r13 = r1.right;
        if (r14 >= r13) goto L29;
    L9:
        if (r0 >= this.A.height()) goto L11;
        r11 = ((this.A.height() - r0) / 2.0f) - (r10.top - this.A.top);
        goto L18
    L11:
        float r16 = r10.top;
        RectF r4 = this.A;
        float r5 = r4.top;
        if (r16 <= r5) goto L14;
        r11 = -(r16 - r5);
        goto L18
    L14:
        float r17 = r10.bottom;
        float r6 = r4.bottom;
        if (r17 >= r6) goto L17;
        r11 = r6 - r17;
        goto L18
    L5:
        return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    protected float o(DisplayType r3) {
        if (r3 != DisplayType.FIT_TO_SCREEN) goto L6;
        return 1.0f;
    L6:
        if (r3 != DisplayType.FIT_IF_BIGGER) goto L10;
        return Math.min(1.0f, 1.0f / r(this.d));
    L10:
        return 1.0f / r(this.d);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        if (G == false) goto L6;
        Log.i("ImageViewTouchBase", "onConfigurationChanged. scale: " + getScale() + ", minScale: " + getMinScale() + ", mUserScaled: " + this.i);
    L6:
        if (this.i == true) goto L8;
        return;
    L8:
        if (Math.abs(getScale() - getMinScale()) <= 0.1f) goto L10;
        boolean r3 = true;
    L11:
        this.i = r3;
        return;
    L10:
        r3 = false;
        goto L11
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        if (getScaleType() != ImageView.ScaleType.FIT_XY) goto L7;
        Drawable r0 = getDrawable();
        if (r0 == null) goto L9;
        r0.draw(r3);
        return;
    L9:
        return;
    L7:
        super.onDraw(r3);
    }

    @Override // android.view.View
    protected void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        float r5 = 0.0f;
        if (r17 == false) goto L5;
        this.B.set(this.A);
        x(r18, r19, r20, r21);
        r5 = this.A.width() - this.B.width();
        float r6 = this.A.height() - this.B.height();
    L6:
        super.onLayout(r17, r18, r19, r20, r21);
        Runnable r7 = this.h;
        if (r7 == null) goto L9;
        this.h = null;
        r7.run();
    L9:
        Drawable r8 = getDrawable();
        if (r8 == null) goto L73;
        if (r17 == true) goto L17;
        if (this.q == true) goto L17;
        if (this.r == true) goto L17;
        return;
    L17:
        if (this.r == false) goto L24;
        this.i = false;
        this.d.reset();
        if (this.m == true) goto L22;
        this.k = -1.0f;
    L22:
        if (this.l == true) goto L24;
        this.j = -1.0f;
    L24:
        o(getDisplayType());
        float r10 = r(this.d);
        float r12 = getScale();
        float r14 = Math.min(1.0f, 1.0f / r10);
        q(r8, this.d, this.A);
        float r13 = r(this.d);
        if (this.r == false) goto L27;
    L45:
        Matrix r9 = this.g;
        if (r9 == null) goto L48;
        this.f.set(r9);
        this.g = null;
        float r11 = getScale();
    L49:
        float r15 = r11;
        setImageMatrix(getImageViewMatrix());
        if (r15 == getScale()) goto L53;
    L43:
        M(r15);
    L53:
        if (r15 <= getMaxScale()) goto L55;
    L56:
        M(r15);
    L57:
        h(true, true);
        if (this.r == false) goto L60;
        u(r8);
    L60:
        if (r17 == false) goto L62;
    L65:
        w(r18, r19, r20, r21);
    L67:
        if (this.q == false) goto L70;
        this.q = false;
    L70:
        if (this.r == false) goto L89;
        this.r = false;
        return;
    L89:
        return;
    L62:
        if (this.r == true) goto L65;
        if (this.q == false) goto L67;
    L55:
        if (r15 >= getMinScale()) goto L57;
    L48:
        this.f.reset();
        r11 = o(getDisplayType());
        goto L49
    L27:
        if (this.q == true) goto L45;
        if (r17 == true) goto L31;
        r15 = 1.0f;
        goto L53
    L31:
        if (this.m == true) goto L34;
        this.k = -1.0f;
    L34:
        if (this.l == true) goto L36;
        this.j = -1.0f;
    L36:
        setImageMatrix(getImageViewMatrix());
        B(-r5, -r6);
        if (this.i == true) goto L40;
        float r16 = o(getDisplayType());
        M(r16);
        r15 = r16;
        goto L53
    L40:
        if (Math.abs(r12 - r14) <= 0.1f) goto L42;
        r15 = (r10 / r13) * r12;
        goto L43
    L42:
        r15 = 1.0f;
        goto L43
    L73:
        if (this.r == false) goto L75;
        u(r8);
    L75:
        if (r17 == false) goto L77;
    L80:
        w(r18, r19, r20, r21);
    L82:
        if (this.r == false) goto L85;
        this.r = false;
    L85:
        if (this.q == false) goto L91;
        this.q = false;
        return;
    L91:
        return;
    L77:
        if (this.r == true) goto L80;
        if (this.q == false) goto L82;
    L5:
        r6 = 0.0f;
        goto L6
    }

    public Matrix p(Matrix r3) {
        this.n.set(this.d);
        this.n.postConcat(r3);
        return this.n;
    }

    protected void q(Drawable r5, Matrix r6, RectF r7) {
        float r8 = this.w.width();
        float r0 = this.w.height();
        r6.reset();
        float r1 = Math.min(r7.width() / r8, r7.height() / r0);
        r6.postScale(r1, r1);
        r6.postTranslate(r7.left, r7.top);
        r6.postTranslate((r7.width() - (r8 * r1)) / 2.0f, (r7.height() - (r0 * r1)) / 2.0f);
        C(r6);
    }

    protected float r(Matrix r2) {
        return s(r2, 0);
    }

    protected float s(Matrix r2, int r3) {
        r2.getValues(this.o);
        return this.o[r3];
    }

    public void setDisplayType(DisplayType r3) {
        if (r3 != this.p) goto L5;
        return;
    L5:
        if (G == false) goto L7;
        Log.i("ImageViewTouchBase", "setDisplayType: " + r3);
    L7:
        this.i = false;
        this.p = r3;
        this.q = true;
        requestLayout();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        G(r3, null, -1.0f, -1.0f);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r3) {
        H(r3, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix r3) {
        Matrix r0 = getImageMatrix();
        if (r3 == null) goto L5;
    L6:
        if (r3 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        super.setImageMatrix(r3);
        if (r1 == false) goto L15;
        v();
        return;
    L15:
        return;
    L8:
        if (r0.equals(r3) == true) goto L10;
    L9:
        r1 = true;
        goto L11
    L5:
        if (r0.isIdentity() == false) goto L9;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r2) {
        setImageDrawable(getContext().getResources().getDrawable(r2));
    }

    protected void setMaxScale(float r1) {
        this.j = r1;
    }

    protected void setMinScale(float r1) {
        this.k = r1;
    }

    public void setOnDrawableChangedListener(e r1) {
        this.D = r1;
    }

    public void setOnLayoutChangeListener(f r1) {
        this.E = r1;
    }

    protected void t(Context r1, AttributeSet r2, int r3) {
        ViewConfiguration r4 = ViewConfiguration.get(r1);
        this.t = r4.getScaledMinimumFlingVelocity();
        this.u = r4.getScaledMaximumFlingVelocity();
        this.s = getResources().getInteger(R.integer.config_shortAnimTime);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected void u(Drawable r3) {
        if (G == false) goto L5;
        Log.i("ImageViewTouchBase", "onDrawableChanged");
    L5:
        k(r3);
    }

    protected void v() {
    }

    protected void w(int r3, int r4, int r5, int r6) {
        if (G == false) goto L5;
        Log.i("ImageViewTouchBase", "onLayoutChanged");
    L5:
        l(r3, r4, r5, r6);
    }

    protected void x(float r2, float r3, float r4, float r5) {
        this.A.set(r2, r3, r4, r5);
        PointF r6 = this.v;
        r6.x = this.A.centerX();
        PointF r7 = this.v;
        r7.y = this.A.centerY();
    }

    protected void y(float r1) {
    }

    protected void z(double r3, double r5) {
        RectF r0 = getBitmapRect();
        this.z.set((float) r3, (float) r5);
        L(r0, this.z);
        PointF r4 = this.z;
        float r6 = r4.x;
        if (r6 == 0.0f) goto L5;
    L6:
        B(r6, r4.y);
        h(true, true);
        return;
    L5:
        if (r4.y != 0.0f) goto L6;
    }
}
