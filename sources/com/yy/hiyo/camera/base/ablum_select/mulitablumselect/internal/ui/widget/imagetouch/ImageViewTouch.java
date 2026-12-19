package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import com.huawei.hms.api.ConnectionResult;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
public class ImageViewTouch extends ImageViewTouchBase {
    private float H;
    protected ScaleGestureDetector I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected GestureDetector f922J;
    protected int K;
    protected int L;
    protected GestureDetector.OnGestureListener M;
    protected ScaleGestureDetector.OnScaleGestureListener N;
    protected boolean O;
    protected boolean P;
    protected boolean Q;
    private b R;
    private c S;
    long T;

    public class a extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ ImageViewTouch a;

        public a(ImageViewTouch r1) {
            this.a = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent r9) {
            if (ImageViewTouchBase.G == false) goto L5;
            Log.i("ImageViewTouchBase", "onDoubleTap. double tap enabled? " + this.a.O);
        L5:
            ImageViewTouch r0 = this.a;
            if (r0.O == false) goto L12;
            if (r0.I.isQuickScaleEnabled() == false) goto L10;
            return true;
        L10:
            ImageViewTouch r1 = this.a;
            r1.i = true;
            float r2 = r1.getScale();
            ImageViewTouch r3 = this.a;
            this.a.O(Math.min(this.a.getMaxScale(), Math.max(r3.T(r2, r3.getMaxScale(), this.a.getMinScale()), this.a.getMinScale())), r9.getX(), r9.getY(), this.a.s);
        L12:
            if (ImageViewTouch.R(this.a) == null) goto L15;
            ImageViewTouch.R(this.a).onDoubleTap();
        L15:
            return super.onDoubleTap(r9);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent r3) {
            if (ImageViewTouchBase.G == false) goto L5;
            Log.i("ImageViewTouchBase", "onDown");
        L5:
            this.a.J();
            return this.a.U(r3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent r8, MotionEvent r9, float r10, float r11) {
            if (this.a.Q == true) goto L5;
            return false;
        L5:
            if (r8 == null) goto L20;
            if (r9 == null) goto L20;
            if (r8.getPointerCount() > 1) goto L20;
            if (r9.getPointerCount() > 1) goto L20;
            if (this.a.I.isInProgress() == false) goto L16;
            return false;
        L16:
            long r2 = SystemClock.uptimeMillis();
            ImageViewTouch r0 = this.a;
            if ((r2 - r0.T) <= 150) goto L20;
            return r0.V(r8, r9, r10, r11);
        L20:
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent r2) {
            if (this.a.isLongClickable() == true) goto L5;
            return;
        L5:
            if (this.a.I.isInProgress() == true) goto L9;
            this.a.setPressed(true);
            this.a.performLongClick();
            return;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent r4, MotionEvent r5, float r6, float r7) {
            if (this.a.Q == true) goto L5;
            return false;
        L5:
            if (r4 == null) goto L18;
            if (r5 == null) goto L18;
            if (r4.getPointerCount() > 1) goto L18;
            if (r5.getPointerCount() > 1) goto L18;
            if (this.a.I.isInProgress() == false) goto L17;
            return false;
        L17:
            return this.a.W(r4, r5, r6, r7);
        L18:
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent r2) {
            if (ImageViewTouch.Q(this.a) == null) goto L6;
            ImageViewTouch.Q(this.a).a();
        L6:
            return this.a.X(r2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent r2) {
            return this.a.Y(r2);
        }
    }

    public interface b {
        void onDoubleTap();
    }

    public interface c {
        void a();
    }

    public class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        protected boolean a;
        final /* synthetic */ ImageViewTouch b;

        public d(ImageViewTouch r1) {
            this.b = r1;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector r7) {
            float r0 = r7.getCurrentSpan() - r7.getPreviousSpan();
            float r1 = this.b.getScale() * r7.getScaleFactor();
            ImageViewTouch r2 = this.b;
            if (r2.P == false) goto L12;
            boolean r3 = this.a;
            if (r3 == true) goto L7;
        L10:
            if (r3 == true) goto L12;
            this.a = true;
            goto L12
        L7:
            if (r0 == 0.0f) goto L10;
            r2.i = true;
            float r4 = Math.min(r2.getMaxScale(), Math.max(r1, this.b.getMinScale() - 0.1f));
            this.b.N(r4, r7.getFocusX(), r7.getFocusY());
            ImageViewTouch r8 = this.b;
            r8.L = 1;
            r8.invalidate();
            return true;
        L12:
            return true;
        }
    }

    public ImageViewTouch(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.O = true;
        this.P = true;
        this.Q = true;
    }

    public ImageViewTouch(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.O = true;
        this.P = true;
        this.Q = true;
    }

    static /* synthetic */ c Q(ImageViewTouch r0) {
        return r0.S;
    }

    static /* synthetic */ b R(ImageViewTouch r0) {
        return r0.R;
    }

    public boolean S() {
        if (getScale() <= 1.0f) goto L6;
        return true;
    L6:
        return !this.A.contains(getBitmapRect());
    }

    protected float T(float r3, float r4, float r5) {
        float r0 = this.H;
        if ((r3 + r0) <= r4) goto L5;
        return r5;
    L5:
        return r3 + r0;
    }

    public boolean U(MotionEvent r1) {
        if (getBitmapChanged() == false) goto L6;
        return false;
    L6:
        return true;
    }

    public boolean V(MotionEvent r7, MotionEvent r8, float r9, float r10) {
        if (S() == true) goto L6;
        return false;
    L6:
        if (ImageViewTouchBase.G == false) goto L9;
        Log.i("ImageViewTouchBase", "onFling");
    L9:
        if (Math.abs(r9) <= (this.t * 4)) goto L11;
    L14:
        float r11 = Math.min(Math.max(2.0f, getScale() / 2.0f), 3.0f);
        float r12 = (r9 / this.u) * (getWidth() * r11);
        float r13 = (r10 / this.u) * (getHeight() * r11);
        this.i = true;
        F(r12, r13, (long) Math.min(Math.max(300.0d, Math.sqrt(Math.pow(r12, 2.0d) + Math.pow(r13, 2.0d)) / 5.0d), 800.0d));
        postInvalidate();
        return true;
    L11:
        if (Math.abs(r10) > (this.t * 4)) goto L14;
        return false;
    }

    public boolean W(MotionEvent r1, MotionEvent r2, float r3, float r4) {
        if (S() == true) goto L6;
        return false;
    L6:
        this.i = true;
        E(-r3, -r4);
        invalidate();
        return true;
    }

    public boolean X(MotionEvent r1) {
        return true;
    }

    public boolean Y(MotionEvent r1) {
        if (getBitmapChanged() == false) goto L6;
        return false;
    L6:
        return true;
    }

    public boolean Z(MotionEvent r3) {
        if (getBitmapChanged() == false) goto L7;
        return false;
    L7:
        if (getScale() >= getMinScale()) goto L11;
        P(getMinScale(), 50);
        return true;
    L11:
        return true;
    }

    public boolean getDoubleTapEnabled() {
        return this.O;
    }

    protected GestureDetector.OnGestureListener getGestureListener() {
        return new a(this);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public boolean getQuickScaleEnabled() {
        return this.I.isQuickScaleEnabled();
    }

    public float getScaleFactor() {
        return this.H;
    }

    protected ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new d(this);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch.ImageViewTouchBase, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        if (getBitmapChanged() == false) goto L6;
        return false;
    L6:
        int r0 = r4.getActionMasked();
        if (r0 != 6) goto L9;
        this.T = r4.getEventTime();
    L9:
        this.I.onTouchEvent(r4);
        if (this.I.isInProgress() == true) goto L13;
        this.f922J.onTouchEvent(r4);
    L13:
        if (r0 == 1) goto L16;
        return true;
    L16:
        return Z(r4);
    }

    public void setDoubleTapEnabled(boolean r1) {
        this.O = r1;
    }

    public void setDoubleTapListener(b r1) {
        this.R = r1;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public void setQuickScaleEnabled(boolean r2) {
        this.I.setQuickScaleEnabled(r2);
    }

    public void setScaleEnabled(boolean r1) {
        this.P = r1;
    }

    public void setScrollEnabled(boolean r1) {
        this.Q = r1;
    }

    public void setSingleTapListener(c r1) {
        this.S = r1;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch.ImageViewTouchBase
    protected void t(Context r3, AttributeSet r4, int r5) {
        super.t(r3, r4, r5);
        this.K = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.M = getGestureListener();
        this.N = getScaleListener();
        this.I = new ScaleGestureDetector(getContext(), this.N);
        this.f922J = new GestureDetector(getContext(), this.M, null, true);
        this.L = 1;
        setQuickScaleEnabled(false);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch.ImageViewTouchBase
    protected void w(int r1, int r2, int r3, int r4) {
        super.w(r1, r2, r3, r4);
        this.H = ((getMaxScale() - getMinScale()) / 2.0f) + 0.5f;
    }
}
