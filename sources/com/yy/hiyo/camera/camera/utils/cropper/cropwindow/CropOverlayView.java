package com.yy.hiyo.camera.camera.utils.cropper.cropwindow;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge.Edge;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.handle.Handle;
import com.yy.hiyo.camera.camera.utils.cropper.util.a;
import com.yy.hiyo.camera.camera.utils.cropper.util.b;
import com.yy.hiyo.camera.camera.utils.cropper.util.d;

/* JADX INFO: loaded from: classes6.dex */
public class CropOverlayView extends YYView {
    private static final float A = 0.0f;
    private static final float x = 0.0f;
    private static final float y = 0.0f;
    private static final float z = 0.0f;
    private Paint f;
    private Paint g;
    private Paint h;
    private Paint i;
    private Rect j;
    private float k;
    private float l;
    private Pair<Float, Float> m;
    private Handle n;
    private boolean o;
    private int p;
    private int q;
    private float r;
    private int s;
    private boolean t;
    private float u;
    private float v;
    private float w;

    static {
        float r0 = d.a();
        x = r0;
        float r1 = d.b();
        y = r1;
        float r3 = (r0 / 2.0f) - (r1 / 2.0f);
        z = r3;
        A = (r0 / 2.0f) + r3;
    }

    public CropOverlayView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.p = 1;
        this.q = 1;
        this.r = 1 / 1;
        e(r2);
    }

    private void b(Canvas r14, Rect r15) {
        float r4 = Edge.LEFT.getCoordinate();
        float r0 = Edge.TOP.getCoordinate();
        float r11 = Edge.RIGHT.getCoordinate();
        float r12 = Edge.BOTTOM.getCoordinate();
        r14.drawRect(r15.left, r15.top, r15.right, r0, this.i);
        r14.drawRect(r15.left, r12, r15.right, r15.bottom, this.i);
        r14.drawRect(r15.left, r0, r4, r12, this.i);
        r14.drawRect(r11, r0, r15.right, r12, this.i);
    }

    private void c(Canvas r18) {
        float r1 = Edge.LEFT.getCoordinate();
        float r8 = Edge.TOP.getCoordinate();
        float r15 = Edge.RIGHT.getCoordinate();
        float r16 = Edge.BOTTOM.getCoordinate();
        float r2 = this.v;
        r18.drawLine(r1 - r2, r8 - this.u, r1 - r2, r8 + this.w, this.h);
        float r3 = this.v;
        r18.drawLine(r1, r8 - r3, r1 + this.w, r8 - r3, this.h);
        float r4 = this.v;
        r18.drawLine(r15 + r4, r8 - this.u, r15 + r4, r8 + this.w, this.h);
        float r5 = this.v;
        r18.drawLine(r15, r8 - r5, r15 - this.w, r8 - r5, this.h);
        float r6 = this.v;
        r18.drawLine(r1 - r6, r16 + this.u, r1 - r6, r16 - this.w, this.h);
        float r7 = this.v;
        r18.drawLine(r1, r16 + r7, r1 + this.w, r16 + r7, this.h);
        float r9 = this.v;
        r18.drawLine(r15 + r9, r16 + this.u, r15 + r9, r16 - this.w, this.h);
        float r10 = this.v;
        r18.drawLine(r15, r16 + r10, r15 - this.w, r16 + r10, this.h);
    }

    private void d(Canvas r13) {
        float r0 = Edge.LEFT.getCoordinate();
        float r1 = Edge.TOP.getCoordinate();
        float r8 = Edge.RIGHT.getCoordinate();
        float r9 = Edge.BOTTOM.getCoordinate();
        float r11 = Edge.getWidth() / 3.0f;
        float r5 = r0 + r11;
        r13.drawLine(r5, r1, r5, r9, this.g);
        float r6 = r8 - r11;
        r13.drawLine(r6, r1, r6, r9, this.g);
        float r7 = Edge.getHeight() / 3.0f;
        float r10 = r1 + r7;
        r13.drawLine(r0, r10, r8, r10, this.g);
        float r12 = r9 - r7;
        r13.drawLine(r0, r12, r8, r12, this.g);
    }

    private void e(Context r4) {
        DisplayMetrics r0 = r4.getResources().getDisplayMetrics();
        this.k = b.d(r4);
        this.l = TypedValue.applyDimension(1, 6.0f, r0);
        this.f = d.d(r4);
        this.g = d.f();
        this.i = d.c(r4);
        this.h = d.e(r4);
        this.v = TypedValue.applyDimension(1, z, r0);
        this.u = TypedValue.applyDimension(1, A, r0);
        this.w = TypedValue.applyDimension(1, 20.0f, r0);
        this.s = 1;
    }

    private void f(Rect r8) {
        if (this.t == true) goto L6;
        this.t = true;
    L6:
        if (this.o == true) goto L8;
        float r0 = r8.width() * 0.1f;
        float r2 = r8.height() * 0.1f;
        Edge.LEFT.setCoordinate(r8.left + r0);
        Edge.TOP.setCoordinate(r8.top + r2);
        Edge.RIGHT.setCoordinate(r8.right - r0);
        Edge r1 = Edge.BOTTOM;
        float r9 = r8.bottom - r2;
    L19:
        r1.setCoordinate(r9);
        return;
    L8:
        if (a.b(r8) <= this.r) goto L13;
        Edge r3 = Edge.TOP;
        r3.setCoordinate(r8.top);
        Edge r4 = Edge.BOTTOM;
        r4.setCoordinate(r8.bottom);
        float r10 = getWidth() / 2.0f;
        float r5 = Math.max(40.0f, a.h(r3.getCoordinate(), r4.getCoordinate(), this.r));
        if (r5 != 40.0f) goto L12;
        this.r = 40.0f / (r4.getCoordinate() - r3.getCoordinate());
    L12:
        float r6 = r5 / 2.0f;
        Edge.LEFT.setCoordinate(r10 - r6);
        r1 = Edge.RIGHT;
    L17:
        r9 = r10 + r6;
        goto L19
    L13:
        Edge r7 = Edge.LEFT;
        r7.setCoordinate(r8.left);
        Edge r11 = Edge.RIGHT;
        r11.setCoordinate(r8.right);
        r10 = getHeight() / 2.0f;
        float r12 = Math.max(40.0f, a.d(r7.getCoordinate(), r11.getCoordinate(), this.r));
        if (r12 != 40.0f) goto L16;
        this.r = (r11.getCoordinate() - r7.getCoordinate()) / 40.0f;
    L16:
        r6 = r12 / 2.0f;
        Edge.TOP.setCoordinate(r10 - r6);
        r1 = Edge.BOTTOM;
        goto L17
    }

    private void g(float r12, float r13) {
        float r0 = Edge.LEFT.getCoordinate();
        float r8 = Edge.TOP.getCoordinate();
        float r9 = Edge.RIGHT.getCoordinate();
        float r10 = Edge.BOTTOM.getCoordinate();
        Handle r1 = b.c(r12, r13, r0, r8, r9, r10, this.k);
        this.n = r1;
        if (r1 != null) goto L5;
        return;
    L5:
        this.m = b.b(r1, r12, r13, r0, r8, r9, r10);
        invalidate();
    }

    private void h(float r8, float r9) {
        if (this.n != null) goto L5;
        return;
    L5:
        float r2 = r8 + ((Float) this.m.first).floatValue();
        float r3 = r9 + ((Float) this.m.second).floatValue();
        if (this.o == false) goto L8;
        this.n.updateCropWindow(r2, r3, this.r, this.j, this.l);
    L9:
        invalidate();
        return;
    L8:
        this.n.updateCropWindow(r2, r3, this.j, this.l);
        goto L9
    }

    private void i() {
        if (this.n != null) goto L5;
        return;
    L5:
        this.n = null;
        invalidate();
    }

    public static boolean l() {
        if (Math.abs(Edge.LEFT.getCoordinate() - Edge.RIGHT.getCoordinate()) >= 100.0f) goto L5;
    L7:
        return false;
    L5:
        if (Math.abs(Edge.TOP.getCoordinate() - Edge.BOTTOM.getCoordinate()) < 100.0f) goto L7;
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void j() {
        if (this.t == false) goto L6;
        f(this.j);
        invalidate();
        return;
    }

    public void k(int r2, boolean r3, int r4, int r5) {
        if (r2 < 0) goto L16;
        if (r2 > 2) goto L16;
        this.s = r2;
        this.o = r3;
        if (r4 <= 0) goto L14;
        this.p = r4;
        this.r = r4 / this.q;
        if (r5 <= 0) goto L12;
        this.q = r5;
        this.r = r4 / r5;
        return;
    L12:
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    L14:
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    L16:
        throw new IllegalArgumentException("Guideline value must be set between 0 and 2. See documentation.");
    }

    @Override // android.view.View
    protected void onDraw(Canvas r8) {
        super.onDraw(r8);
        b(r8, this.j);
        if (l() == false) goto L12;
        int r0 = this.s;
        if (r0 != 2) goto L8;
    L6:
        d(r8);
        goto L12
    L8:
        if (r0 != 1) goto L12;
        if (this.n != null) goto L6;
    L12:
        r8.drawRect(Edge.LEFT.getCoordinate(), Edge.TOP.getCoordinate(), Edge.RIGHT.getCoordinate(), Edge.BOTTOM.getCoordinate(), this.f);
        c(r8);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        f(this.j);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        if (isEnabled() == true) goto L5;
        return false;
    L5:
        int r0 = r5.getAction();
        if (r0 == 0) goto L17;
        if (r0 != 1) goto L9;
    L15:
        getParent().requestDisallowInterceptTouchEvent(false);
        i();
        return true;
    L9:
        if (r0 != 2) goto L11;
        h(r5.getX(), r5.getY());
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    L11:
        if (r0 == 3) goto L15;
        return false;
    L17:
        g(r5.getX(), r5.getY());
        return true;
    }

    public void setAspectRatioX(int r2) {
        if (r2 <= 0) goto L8;
        this.p = r2;
        this.r = r2 / this.q;
        if (this.t == false) goto L9;
        f(this.j);
        invalidate();
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setAspectRatioY(int r2) {
        if (r2 <= 0) goto L8;
        this.q = r2;
        this.r = this.p / r2;
        if (this.t == false) goto L9;
        f(this.j);
        invalidate();
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setBitmapRect(Rect r1) {
        this.j = r1;
        f(r1);
    }

    public void setFixedAspectRatio(boolean r1) {
        this.o = r1;
        if (this.t == false) goto L6;
        f(this.j);
        invalidate();
        return;
    }

    public void setGuidelines(int r2) {
        if (r2 < 0) goto L10;
        if (r2 > 2) goto L10;
        this.s = r2;
        if (this.t == false) goto L11;
        f(this.j);
        invalidate();
        return;
    L11:
        return;
    L10:
        throw new IllegalArgumentException("Guideline value must be set between 0 and 2. See documentation.");
    }
}
