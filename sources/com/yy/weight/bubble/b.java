package com.yy.weight.bubble;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
class b extends Drawable {
    private BubbleStyle.ArrowDirection a;
    private BubbleStyle.ArrowPosPolicy b;
    private C2723b c;
    private C2723b d;
    private C2723b e;
    private Paint f;
    private Path g;
    private Paint h;
    private Path i;
    private float j;
    private int k;
    private int l;
    private boolean m;
    private PointF n;
    private PointF o;
    private boolean p;
    private float q;
    private int r;
    private RectF s;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[BubbleStyle.ArrowPosPolicy.values().length];
            b = r0;
            r0[BubbleStyle.ArrowPosPolicy.TargetCenter.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L24:
            b[BubbleStyle.ArrowPosPolicy.SelfCenter.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L30:
            b[BubbleStyle.ArrowPosPolicy.SelfBegin.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
        L38:
            b[BubbleStyle.ArrowPosPolicy.SelfEnd.ordinal()] = 4;     // Catch: NoSuchFieldError -> L19
        L10:
            int[] r4 = new int[BubbleStyle.ArrowDirection.values().length];
            a = r4;
            r4[BubbleStyle.ArrowDirection.Left.ordinal()] = 1;     // Catch: NoSuchFieldError -> L20
        L26:
            a[BubbleStyle.ArrowDirection.Right.ordinal()] = 2;     // Catch: NoSuchFieldError -> L21
        L28:
            a[BubbleStyle.ArrowDirection.Up.ordinal()] = 3;     // Catch: NoSuchFieldError -> L22
        L34:
            a[BubbleStyle.ArrowDirection.Down.ordinal()] = 4;     // Catch: NoSuchFieldError -> L23
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.weight.bubble.b$b, reason: collision with other inner class name */
    private class C2723b {
        RectF a;
        float b;
        float c;
        float d;
        float e;
        float f;
        float g;
        float h;
        float i;
        float j;
        float k;
        final /* synthetic */ b l;

        private C2723b(b r1) {
            this.l = r1;
            this.a = new RectF();
            this.b = 0.0f;
            this.c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
        }

        /* synthetic */ C2723b(b r1, c r2) {
            this(r1);
        }

        void a(C2723b r3) {
            this.a.set(r3.a);
            this.b = r3.b;
            this.c = r3.c;
            this.d = r3.d;
            this.e = r3.e;
            this.f = r3.f;
            this.g = r3.g;
            this.h = r3.h;
            this.i = r3.i;
            this.j = r3.j;
            this.k = r3.k;
        }
    }

    b() {
        this.a = BubbleStyle.ArrowDirection.None;
        this.b = BubbleStyle.ArrowPosPolicy.TargetCenter;
        c r1 = null;
        this.c = new C2723b(this, r1);
        this.d = new C2723b(this, r1);
        this.e = new C2723b(this, r1);
        this.f = new Paint(1);
        this.g = new Path();
        this.h = new Paint(1);
        this.i = new Path();
        this.j = 0.0f;
        this.k = -872415232;
        this.l = -1;
        this.m = false;
        this.n = new PointF(0.0f, 0.0f);
        this.o = new PointF(0.0f, 0.0f);
        this.p = false;
        this.q = -1.0f;
        this.r = 1720223880;
        this.s = new RectF();
    }

    private void C(BubbleStyle.ArrowDirection r4, BubbleStyle.ArrowPosPolicy r5, PointF r6, C2723b r7) {
        int r8 = a.a[r4.ordinal()];
        if (r8 != 1) goto L5;
        RectF r9 = r7.a;
        r7.f = r9.left - r7.c;
        float r10 = ((r9.top + r7.h) + (r7.d / 2.0f)) + (r7.b / 2.0f);
        float r11 = k(r5, r6, r7);
        float r12 = r7.a.bottom;
        float r0 = r7.j;
    L15:
        float r13 = m.a(r10, r11, ((r12 - r0) - (r7.d / 2.0f)) - (r7.b / 2.0f));
    L16:
        r7.g = r13;
        return;
    L5:
        if (r8 != 2) goto L7;
        RectF r14 = r7.a;
        r7.f = r14.right + r7.c;
        r10 = ((r14.top + r7.i) + (r7.d / 2.0f)) + (r7.b / 2.0f);
        r11 = k(r5, r6, r7);
        r12 = r7.a.bottom;
        r0 = r7.k;
        goto L15
    L7:
        if (r8 != 3) goto L9;
        r7.f = m.a(((r7.a.left + r7.h) + (r7.d / 2.0f)) + (r7.b / 2.0f), l(r5, r6, r7), ((r7.a.right - r7.i) - (r7.d / 2.0f)) - (r7.b / 2.0f));
        r13 = r7.a.top - r7.c;
        goto L16
    L9:
        if (r8 != 4) goto L18;
        r7.f = m.a(((r7.a.left + r7.j) + (r7.d / 2.0f)) + (r7.b / 2.0f), l(r5, r6, r7), ((r7.a.right - r7.k) - (r7.d / 2.0f)) - (r7.b / 2.0f));
        r13 = r7.a.bottom + r7.c;
        goto L16
    }

    private void D() {
        this.d.a(this.c);
        RectF r0 = this.d.a;
        C2723b r1 = this.c;
        float r2 = r1.a.left + (r1.b / 2.0f);
        float r4 = 0.0f;
        if (this.a.isLeft() == false) goto L5;
        float r3 = this.c.c;
    L6:
        float r5 = r2 + r3;
        C2723b r6 = this.c;
        float r7 = r6.a.top + (r6.b / 2.0f);
        if (this.a.isUp() == false) goto L9;
        float r8 = this.c.c;
    L10:
        float r9 = r7 + r8;
        C2723b r10 = this.c;
        float r11 = r10.a.right - (r10.b / 2.0f);
        if (this.a.isRight() == false) goto L13;
        float r12 = this.c.c;
    L14:
        float r13 = r11 - r12;
        C2723b r14 = this.c;
        float r15 = r14.a.bottom - (r14.b / 2.0f);
        if (this.a.isDown() == false) goto L17;
        r4 = this.c.c;
    L17:
        r0.set(r5, r9, r13, r15 - r4);
        BubbleStyle.ArrowDirection r16 = this.a;
        BubbleStyle.ArrowPosPolicy r17 = this.b;
        if (this.p == false) goto L20;
        PointF r18 = this.o;
    L21:
        C(r16, r17, r18, this.d);
        G(this.d, this.g);
        return;
    L20:
        r18 = this.n;
        goto L21
    L13:
        r12 = 0.0f;
        goto L14
    L9:
        r8 = 0.0f;
        goto L10
    L5:
        r3 = 0.0f;
        goto L6
    }

    private static void E(BubbleStyle.ArrowDirection r1, C2723b r2, C2723b r3) {
        int r4 = a.a[r1.ordinal()];
        if (r4 != 1) goto L5;
        float r5 = r3.a.left - r3.c;
    L15:
        r3.f = r5;
        float r6 = r2.g;
    L16:
        r3.g = r6;
        return;
    L5:
        if (r4 != 2) goto L7;
        r5 = r3.a.right + r3.c;
        goto L15
    L7:
        if (r4 != 3) goto L9;
        r3.f = r2.f;
        r6 = r3.a.top - r3.c;
        goto L16
    L9:
        if (r4 != 4) goto L18;
        r3.f = r2.f;
        r6 = r3.a.bottom + r3.c;
        goto L16
    }

    private void F() {
        this.e.a(this.d);
        C2723b r0 = this.e;
        r0.b = 0.0f;
        RectF r1 = r0.a;
        C2723b r2 = this.c;
        float r3 = (r2.a.left + r2.b) + this.j;
        if (this.a.isLeft() == false) goto L5;
        float r4 = this.c.c;
    L6:
        float r5 = r3 + r4;
        C2723b r6 = this.c;
        float r7 = (r6.a.top + r6.b) + this.j;
        if (this.a.isUp() == false) goto L9;
        float r8 = this.c.c;
    L10:
        float r9 = r7 + r8;
        C2723b r10 = this.c;
        float r11 = (r10.a.right - r10.b) - this.j;
        if (this.a.isRight() == false) goto L13;
        float r12 = this.c.c;
    L14:
        float r13 = r11 - r12;
        C2723b r14 = this.c;
        float r15 = (r14.a.bottom - r14.b) - this.j;
        if (this.a.isDown() == false) goto L17;
        float r16 = this.c.c;
    L18:
        r1.set(r5, r9, r13, r15 - r16);
        C2723b r17 = this.e;
        C2723b r18 = this.c;
        r17.h = Math.max(0.0f, (r18.h - (r18.b / 2.0f)) - this.j);
        C2723b r19 = this.e;
        C2723b r20 = this.c;
        r19.i = Math.max(0.0f, (r20.i - (r20.b / 2.0f)) - this.j);
        C2723b r21 = this.e;
        C2723b r22 = this.c;
        r21.j = Math.max(0.0f, (r22.j - (r22.b / 2.0f)) - this.j);
        C2723b r23 = this.e;
        C2723b r24 = this.c;
        r23.k = Math.max(0.0f, (r24.k - (r24.b / 2.0f)) - this.j);
        C2723b r25 = this.c;
        float r26 = r25.d;
        double r27 = ((double) r26) - (((double) (((r25.b / 2.0f) + this.j) * 2.0f)) / Math.sin(Math.atan(r25.c / (r26 / 2.0f))));
        C2723b r28 = this.c;
        double r29 = r27 * ((double) r28.c);
        float r30 = r28.d;
        C2723b r31 = this.e;
        float r32 = (float) (((r29 / ((double) r30)) + ((double) (r28.b / 2.0f))) + ((double) this.j));
        r31.c = r32;
        r31.d = (r32 * r30) / r28.c;
        E(this.a, this.d, r31);
        float r33 = this.q;
        if (r33 <= 0.0f) goto L21;
        this.h.setShadowLayer(r33, 0.0f, 0.0f, this.r);
        RectF r34 = this.e.a;
        float r35 = this.q;
        r34.inset(r35, r35);
    L21:
        G(this.e, this.i);
        return;
    L17:
        r16 = 0.0f;
        goto L18
    L13:
        r12 = 0.0f;
        goto L14
    L9:
        r8 = 0.0f;
        goto L10
    L5:
        r4 = 0.0f;
        goto L6
    }

    private void G(C2723b r3, Path r4) {
        r4.reset();
        int r0 = a.a[this.a.ordinal()];
        if (r0 != 1) goto L5;
        f(r3, r4);
        return;
    L5:
        if (r0 != 2) goto L7;
        h(r3, r4);
        return;
    L7:
        if (r0 != 3) goto L9;
        i(r3, r4);
        return;
    L9:
        if (r0 == 4) goto L11;
        g(r3, r4);
        return;
    L11:
        e(r3, r4);
    }

    private void a(C2723b r10, Path r11) {
        RectF r0 = r10.a;
        float r3 = r0.left;
        float r6 = r0.bottom;
        float r12 = r10.j;
        j(r11, r3, r6 - (r12 * 2.0f), r3 + (r12 * 2.0f), r6, 90.0f, 90.0f);
    }

    private void b(C2723b r10, Path r11) {
        RectF r0 = r10.a;
        float r5 = r0.right;
        float r12 = r10.k;
        float r6 = r0.bottom;
        j(r11, r5 - (r12 * 2.0f), r6 - (r12 * 2.0f), r5, r6, 0.0f, 90.0f);
    }

    private void c(C2723b r10, Path r11) {
        RectF r0 = r10.a;
        float r3 = r0.left;
        float r4 = r0.top;
        float r12 = r10.h;
        j(r11, r3, r4, r3 + (r12 * 2.0f), r4 + (r12 * 2.0f), 180.0f, 90.0f);
    }

    private void d(C2723b r10, Path r11) {
        RectF r0 = r10.a;
        float r5 = r0.right;
        float r12 = r10.i;
        float r4 = r0.top;
        j(r11, r5 - (r12 * 2.0f), r4, r5, r4 + (r12 * 2.0f), 270.0f, 90.0f);
    }

    private void e(C2723b r6, Path r7) {
        RectF r0 = r6.a;
        if (m() == false) goto L5;
        float r1 = r6.f + (r6.d / 2.0f);
    L6:
        r7.moveTo(r1, r6.g);
        r7.lineTo(r6.f - (r6.d / 2.0f), r0.bottom);
        r7.lineTo(r0.left + r6.j, r0.bottom);
        a(r6, r7);
        r7.lineTo(r0.left, r0.top + r6.h);
        c(r6, r7);
        r7.lineTo(r0.right - r6.i, r0.top);
        d(r6, r7);
        r7.lineTo(r0.right, r0.bottom - r6.k);
        b(r6, r7);
        r7.lineTo(r6.f + (r6.d / 2.0f), r0.bottom);
        if (m() == false) goto L9;
        float r2 = r6.f + (r6.d / 2.0f);
    L10:
        r7.lineTo(r2, r6.g);
        return;
    L9:
        r2 = r6.f;
        goto L10
    L5:
        r1 = r6.f;
        goto L6
    }

    private void f(C2723b r6, Path r7) {
        RectF r0 = r6.a;
        r7.moveTo(r6.f, r6.g);
        r7.lineTo(r0.left, r6.g - (r6.d / 2.0f));
        r7.lineTo(r0.left, r0.top + r6.h);
        c(r6, r7);
        r7.lineTo(r0.right - r6.i, r0.top);
        d(r6, r7);
        r7.lineTo(r0.right, r0.bottom - r6.k);
        b(r6, r7);
        r7.lineTo(r0.left + r6.j, r0.bottom);
        a(r6, r7);
        r7.lineTo(r0.left, r6.g + (r6.d / 2.0f));
        r7.lineTo(r6.f, r6.g);
    }

    private void g(C2723b r12, Path r13) {
        RectF r0 = r12.a;
        r13.moveTo(r0.left, r0.top + r12.h);
        float r5 = r0.left;
        float r6 = r0.top;
        float r1 = r12.h;
        j(r13, r5, r6, r5 + (r1 * 2.0f), r6 + (r1 * 2.0f), 180.0f, 90.0f);
        r13.lineTo(r0.right - r12.i, r0.top);
        d(r12, r13);
        r13.lineTo(r0.right, r0.bottom - r12.k);
        b(r12, r13);
        r13.lineTo(r0.left + r12.j, r0.bottom);
        a(r12, r13);
        r13.lineTo(r0.left, r0.top + r12.h);
    }

    private void h(C2723b r6, Path r7) {
        RectF r0 = r6.a;
        r7.moveTo(r6.f, r6.g);
        r7.lineTo(r0.right, r6.g + (r6.d / 2.0f));
        r7.lineTo(r0.right, r0.bottom - r6.k);
        b(r6, r7);
        r7.lineTo(r0.left + r6.j, r0.bottom);
        a(r6, r7);
        r7.lineTo(r0.left, r0.top + r6.h);
        c(r6, r7);
        r7.lineTo(r0.right - r6.i, r0.top);
        d(r6, r7);
        r7.lineTo(r0.right, r6.g - (r6.d / 2.0f));
        r7.lineTo(r6.f, r6.g);
    }

    private void i(C2723b r12, Path r13) {
        RectF r0 = r12.a;
        r13.moveTo(r12.f + (r12.d / 2.0f), r0.top);
        r13.lineTo(r0.right - r12.i, r0.top);
        d(r12, r13);
        r13.lineTo(r0.right, r0.bottom - r12.k);
        b(r12, r13);
        r13.lineTo(r0.left + r12.j, r0.bottom);
        a(r12, r13);
        r13.lineTo(r0.left, r0.top + r12.h);
        c(r12, r13);
        r13.lineTo(r12.f - (r12.d / 2.0f), r0.top);
        float r7 = r12.f;
        float r8 = r12.g;
        r13.cubicTo(r7, r8, r7, r8, r7 + (r12.d / 2.0f), r0.top);
    }

    private void j(Path r2, float r3, float r4, float r5, float r6, float r7, float r8) {
        this.s.set(r3, r4, r5, r6);
        r2.arcTo(this.s, r7, r8);
    }

    private static float k(BubbleStyle.ArrowPosPolicy r1, PointF r2, C2723b r3) {
        int r4 = a.b[r1.ordinal()];
        if (r4 != 1) goto L5;
        float r5 = r3.a.centerY();
        float r6 = r2.y;
    L16:
        return r5 + r6;
    L5:
        if (r4 == 2) goto L19;
        if (r4 != 3) goto L9;
        r5 = r3.a.top;
        r6 = r3.e;
        goto L16
    L9:
        if (r4 == 4) goto L18;
        return 0.0f;
    L18:
        return r3.a.bottom - r3.e;
    L19:
        return r3.a.centerY();
    }

    private static float l(BubbleStyle.ArrowPosPolicy r1, PointF r2, C2723b r3) {
        int r4 = a.b[r1.ordinal()];
        if (r4 != 1) goto L5;
        float r5 = r3.a.centerX();
        float r6 = r2.x;
    L16:
        return r5 + r6;
    L5:
        if (r4 == 2) goto L19;
        if (r4 != 3) goto L9;
        r5 = r3.a.left;
        r6 = r3.e;
        goto L16
    L9:
        if (r4 == 4) goto L18;
        return 0.0f;
    L18:
        return r3.a.right - r3.e;
    L19:
        return r3.a.centerX();
    }

    void A(int r1) {
        this.r = r1;
    }

    void B(float r1) {
        this.q = r1;
    }

    void H() {
        D();
        F();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r3) {
        this.h.setStyle(Paint.Style.FILL);
        this.h.setColor(this.k);
        r3.drawPath(this.i, this.h);
        if (this.d.b <= 0.0f) goto L6;
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeCap(Paint.Cap.ROUND);
        this.f.setStrokeJoin(Paint.Join.ROUND);
        this.f.setStrokeWidth(this.d.b);
        this.f.setColor(this.l);
        r3.drawPath(this.g, this.f);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    public boolean m() {
        return this.m;
    }

    void n(int r3, int r4) {
        this.c.a.set(0.0f, 0.0f, r3, r4);
    }

    void o(BubbleStyle.ArrowDirection r1) {
        this.a = r1;
    }

    void p(float r2) {
        this.c.c = r2;
    }

    void q(float r2) {
        this.c.e = r2;
    }

    void r(BubbleStyle.ArrowPosPolicy r1) {
        this.b = r1;
    }

    void s(float r2, float r3) {
        PointF r0 = this.n;
        r0.x = r2;
        r0.y = r3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r1) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r1) {
    }

    void t(float r2) {
        this.c.d = r2;
    }

    void u(int r1) {
        this.l = r1;
    }

    void v(float r2) {
        this.c.b = r2;
    }

    void w(float r2, float r3, float r4, float r5) {
        C2723b r0 = this.c;
        r0.h = r2;
        r0.i = r3;
        r0.k = r4;
        r0.j = r5;
    }

    void x(int r1) {
        this.k = r1;
    }

    void y(float r1) {
        this.j = r1;
    }

    public void z(boolean r1) {
        this.m = r1;
    }
}
