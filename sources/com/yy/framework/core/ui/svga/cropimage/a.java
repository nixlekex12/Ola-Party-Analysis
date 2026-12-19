package com.yy.framework.core.ui.svga.cropimage;

import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
class a {
    private b a;
    private b b;

    /* JADX INFO: renamed from: com.yy.framework.core.ui.svga.cropimage.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0860a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[PivotPoint.values().length];
            b = r0;
            r0[PivotPoint.LEFT_TOP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L48
        L103:
            b[PivotPoint.LEFT_CENTER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L49
        L125:
            b[PivotPoint.LEFT_BOTTOM.ordinal()] = 3;     // Catch: NoSuchFieldError -> L50
        L133:
            b[PivotPoint.CENTER_TOP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L51
        L139:
            b[PivotPoint.CENTER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L52
        L89:
            b[PivotPoint.CENTER_BOTTOM.ordinal()] = 6;     // Catch: NoSuchFieldError -> L53
        L91:
            b[PivotPoint.RIGHT_TOP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L54
        L115:
            b[PivotPoint.RIGHT_CENTER.ordinal()] = 8;     // Catch: NoSuchFieldError -> L55
        L119:
            b[PivotPoint.RIGHT_BOTTOM.ordinal()] = 9;     // Catch: NoSuchFieldError -> L56
        L20:
            int[] r9 = new int[ScalableType.values().length];
            a = r9;
            r9[ScalableType.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L57
        L147:
            a[ScalableType.FIT_XY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L58
        L97:
            a[ScalableType.FIT_CENTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L59
        L109:
            a[ScalableType.FIT_START.ordinal()] = 4;     // Catch: NoSuchFieldError -> L60
        L113:
            a[ScalableType.FIT_END.ordinal()] = 5;     // Catch: NoSuchFieldError -> L61
        L123:
            a[ScalableType.LEFT_TOP.ordinal()] = 6;     // Catch: NoSuchFieldError -> L62
        L143:
            a[ScalableType.LEFT_CENTER.ordinal()] = 7;     // Catch: NoSuchFieldError -> L63
        L151:
            a[ScalableType.LEFT_BOTTOM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L64
        L85:
            a[ScalableType.CENTER_TOP.ordinal()] = 9;     // Catch: NoSuchFieldError -> L65
        L107:
            a[ScalableType.CENTER.ordinal()] = 10;     // Catch: NoSuchFieldError -> L66
        L111:
            a[ScalableType.CENTER_BOTTOM.ordinal()] = 11;     // Catch: NoSuchFieldError -> L67
        L131:
            a[ScalableType.RIGHT_TOP.ordinal()] = 12;     // Catch: NoSuchFieldError -> L68
        L135:
            a[ScalableType.RIGHT_CENTER.ordinal()] = 13;     // Catch: NoSuchFieldError -> L69
        L87:
            a[ScalableType.RIGHT_BOTTOM.ordinal()] = 14;     // Catch: NoSuchFieldError -> L70
        L93:
            a[ScalableType.LEFT_TOP_CROP.ordinal()] = 15;     // Catch: NoSuchFieldError -> L71
        L117:
            a[ScalableType.LEFT_CENTER_CROP.ordinal()] = 16;     // Catch: NoSuchFieldError -> L72
        L121:
            a[ScalableType.LEFT_BOTTOM_CROP.ordinal()] = 17;     // Catch: NoSuchFieldError -> L73
        L141:
            a[ScalableType.CENTER_TOP_CROP.ordinal()] = 18;     // Catch: NoSuchFieldError -> L74
        L145:
            a[ScalableType.CENTER_CROP.ordinal()] = 19;     // Catch: NoSuchFieldError -> L75
        L95:
            a[ScalableType.CENTER_BOTTOM_CROP.ordinal()] = 20;     // Catch: NoSuchFieldError -> L76
        L101:
            a[ScalableType.RIGHT_TOP_CROP.ordinal()] = 21;     // Catch: NoSuchFieldError -> L77
        L127:
            a[ScalableType.RIGHT_CENTER_CROP.ordinal()] = 22;     // Catch: NoSuchFieldError -> L78
        L129:
            a[ScalableType.RIGHT_BOTTOM_CROP.ordinal()] = 23;     // Catch: NoSuchFieldError -> L79
        L149:
            a[ScalableType.START_INSIDE.ordinal()] = 24;     // Catch: NoSuchFieldError -> L80
        L83:
            a[ScalableType.CENTER_INSIDE.ordinal()] = 25;     // Catch: NoSuchFieldError -> L81
        L105:
            a[ScalableType.END_INSIDE.ordinal()] = 26;     // Catch: NoSuchFieldError -> L82
            return;
        }
    }

    public a(b r1, b r2) {
        this.a = r1;
        this.b = r2;
    }

    private Matrix a() {
        if (this.b.a() > this.a.b()) goto L9;
        if (this.b.a() > this.a.a()) goto L9;
        return j(PivotPoint.CENTER);
    L9:
        return c();
    }

    private Matrix b() {
        if (this.b.a() > this.a.b()) goto L9;
        if (this.b.a() > this.a.a()) goto L9;
        return j(PivotPoint.RIGHT_BOTTOM);
    L9:
        return d();
    }

    private Matrix c() {
        return h(PivotPoint.CENTER);
    }

    private Matrix d() {
        return h(PivotPoint.RIGHT_BOTTOM);
    }

    private Matrix e() {
        return h(PivotPoint.LEFT_TOP);
    }

    private Matrix f() {
        Matrix r0 = new Matrix();
        r0.postScale(this.a.b() / this.b.b(), this.a.a() / this.b.a());
        return r0;
    }

    private Matrix g(PivotPoint r5) {
        Matrix r0 = new Matrix();
        float r1 = this.a.b() / this.b.b();
        float r2 = Math.max(r1, this.a.a() / this.b.a());
        r0.postScale(r2, r2);
        if (r1 != r2) goto L5;
        n(r0, r2, r5);
    L6:
        return r0;
    L5:
        m(r0, r2, r5);
        goto L6
    }

    private Matrix h(PivotPoint r5) {
        Matrix r0 = new Matrix();
        float r1 = this.a.b() / this.b.b();
        float r2 = Math.min(r1, this.a.a() / this.b.a());
        r0.postScale(r2, r2);
        if (r1 != r2) goto L5;
        n(r0, r2, r5);
    L6:
        return r0;
    L5:
        m(r0, r2, r5);
        goto L6
    }

    private Matrix i() {
        Matrix r0 = new Matrix();
        r0.postScale(1.0f, 1.0f);
        return r0;
    }

    private Matrix j(PivotPoint r3) {
        Matrix r0 = new Matrix();
        r0.postScale(1.0f, 1.0f);
        l(r0, r3);
        return r0;
    }

    private void l(@NonNull Matrix r4, PivotPoint r5) {
        float r0 = 0.0f;
        switch(C0860a.b[r5.ordinal()]) {
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L14;
        };
    L5:
        r0 = this.b.b() - this.a.b();
        goto L12
    L6:
        r0 = this.b.b() - this.a.b();
        goto L13
    L7:
        float r6 = this.b.b() - this.a.b();
    L11:
        r0 = r6;
        goto L14
    L8:
        r0 = (this.b.b() - this.a.b()) / 2.0f;
        goto L12
    L9:
        r0 = (this.b.b() - this.a.b()) / 2.0f;
        goto L13
    L10:
        r6 = (this.b.b() - this.a.b()) / 2.0f;
    L12:
        float r7 = this.b.a() - this.a.a();
    L15:
        r4.postTranslate(-r0, -r7);
        return;
    L13:
        r7 = (this.b.a() - this.a.a()) / 2.0f;
    L14:
        r7 = 0.0f;
        goto L15
    }

    private void m(Matrix r2, float r3, PivotPoint r4) {
        switch(C0860a.b[r4.ordinal()]) {
            case 4: goto L6;
            case 5: goto L6;
            case 6: goto L6;
            case 7: goto L5;
            case 8: goto L5;
            case 9: goto L5;
            default: goto L9;
        };
    L5:
        float r5 = (this.b.b() * r3) - this.a.b();
    L7:
        r2.postTranslate(-r5, 0.0f);
        return;
    L6:
        r5 = ((this.b.b() * r3) - this.a.b()) / 2.0f;
        goto L7
    }

    private void n(Matrix r3, float r4, PivotPoint r5) {
        int r6 = C0860a.b[r5.ordinal()];
        if (r6 != 2) goto L5;
    L16:
        float r7 = ((this.b.a() * r4) - this.a.a()) / 2.0f;
    L17:
        r3.postTranslate(0.0f, -r7);
        return;
    L5:
        if (r6 != 3) goto L7;
    L15:
        r7 = (this.b.a() * r4) - this.a.a();
        goto L17
    L7:
        if (r6 == 5) goto L16;
        if (r6 == 6) goto L15;
        if (r6 == 8) goto L16;
        if (r6 == 9) goto L15;
    }

    private Matrix o() {
        if (this.b.a() > this.a.b()) goto L9;
        if (this.b.a() > this.a.a()) goto L9;
        return j(PivotPoint.LEFT_TOP);
    L9:
        return e();
    }

    public Matrix k(ScalableType r2) {
        switch(C0860a.a[r2.ordinal()]) {
            case 1: goto L57;
            case 2: goto L55;
            case 3: goto L53;
            case 4: goto L51;
            case 5: goto L49;
            case 6: goto L47;
            case 7: goto L45;
            case 8: goto L43;
            case 9: goto L41;
            case 10: goto L39;
            case 11: goto L37;
            case 12: goto L35;
            case 13: goto L33;
            case 14: goto L31;
            case 15: goto L29;
            case 16: goto L27;
            case 17: goto L25;
            case 18: goto L23;
            case 19: goto L21;
            case 20: goto L19;
            case 21: goto L17;
            case 22: goto L15;
            case 23: goto L13;
            case 24: goto L11;
            case 25: goto L9;
            case 26: goto L7;
            default: goto L4;
        };
    L4:
        return null;
    L7:
        return b();
    L9:
        return a();
    L11:
        return o();
    L13:
        return g(PivotPoint.RIGHT_BOTTOM);
    L15:
        return g(PivotPoint.RIGHT_CENTER);
    L17:
        return g(PivotPoint.RIGHT_TOP);
    L19:
        return g(PivotPoint.CENTER_BOTTOM);
    L21:
        return g(PivotPoint.CENTER);
    L23:
        return g(PivotPoint.CENTER_TOP);
    L25:
        return g(PivotPoint.LEFT_BOTTOM);
    L27:
        return g(PivotPoint.LEFT_CENTER);
    L29:
        return g(PivotPoint.LEFT_TOP);
    L31:
        return j(PivotPoint.RIGHT_BOTTOM);
    L33:
        return j(PivotPoint.RIGHT_CENTER);
    L35:
        return j(PivotPoint.RIGHT_TOP);
    L37:
        return j(PivotPoint.CENTER_BOTTOM);
    L39:
        return j(PivotPoint.CENTER);
    L41:
        return j(PivotPoint.CENTER_TOP);
    L43:
        return j(PivotPoint.LEFT_BOTTOM);
    L45:
        return j(PivotPoint.LEFT_CENTER);
    L47:
        return j(PivotPoint.LEFT_TOP);
    L49:
        return d();
    L51:
        return e();
    L53:
        return c();
    L55:
        return f();
    L57:
        return i();
    }
}
