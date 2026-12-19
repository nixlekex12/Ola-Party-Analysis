package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.live.party.R;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class t {
    private static final float[][] v = null;
    private static final float[][] w = null;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private float g;
    private float h;
    private float i;
    private float j;
    private boolean k;
    private float[] l;
    private float m;
    private float n;
    private final MotionLayout o;
    private float p;
    private float q;
    private boolean r;
    private float s;
    private int t;
    private float u;

    class a implements View.OnTouchListener {
        final /* synthetic */ t a;

        a(t r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r1, MotionEvent r2) {
            return false;
        }
    }

    class b implements NestedScrollView.c {
        final /* synthetic */ t a;

        b(t r1) {
            this.a = r1;
        }

        @Override // androidx.core.widget.NestedScrollView.c
        public void a(NestedScrollView r1, int r2, int r3, int r4, int r5) {
        }
    }

    static {
        v = new float[][]{new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
        w = new float[][]{new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    }

    t(Context r3, MotionLayout r4, XmlPullParser r5) {
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = 0.5f;
        this.h = 0.5f;
        this.j = 1.0f;
        this.l = new float[2];
        this.p = 4.0f;
        this.q = 1.2f;
        this.r = true;
        this.s = 1.0f;
        this.u = 10.0f;
        this.o = r4;
        c(r3, Xml.asAttributeSet(r5));
    }

    private void b(TypedArray r7) {
        int r0 = r7.getIndexCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L39;
        int r3 = r7.getIndex(r2);
        if (r3 != 9) goto L8;
        this.d = r7.getResourceId(r3, this.d);
    L38:
        r2 = r2 + 1;
        goto L3
    L8:
        if (r3 != 10) goto L10;
        int r4 = r7.getInt(r3, this.a);
        this.a = r4;
        float[] r5 = v[r4];
        this.h = r5[0];
        this.g = r5[1];
        goto L38
    L10:
        if (r3 != 0) goto L13;
        int r6 = r7.getInt(r3, this.b);
        this.b = r6;
        float[] r8 = w[r6];
        this.i = r8[0];
        this.j = r8[1];
        goto L38
    L13:
        if (r3 != 5) goto L16;
        this.p = r7.getFloat(r3, this.p);
        goto L38
    L16:
        if (r3 != 4) goto L19;
        this.q = r7.getFloat(r3, this.q);
        goto L38
    L19:
        if (r3 != 6) goto L21;
        this.r = r7.getBoolean(r3, this.r);
        goto L38
    L21:
        if (r3 != 1) goto L24;
        this.s = r7.getFloat(r3, this.s);
        goto L38
    L24:
        if (r3 != 2) goto L27;
        this.u = r7.getFloat(r3, this.u);
        goto L38
    L27:
        if (r3 != 11) goto L30;
        this.e = r7.getResourceId(r3, this.e);
        goto L38
    L30:
        if (r3 != 8) goto L33;
        this.c = r7.getInt(r3, this.c);
        goto L38
    L33:
        if (r3 != 7) goto L36;
        this.t = r7.getInteger(r3, 0);
        goto L38
    L36:
        if (r3 != 3) goto L38;
        this.f = r7.getResourceId(r3, 0);
        goto L38
    }

    private void c(Context r2, AttributeSet r3) {
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.dragDirection, R.attr.dragScale, R.attr.dragThreshold, R.attr.limitBoundsTo, R.attr.maxAcceleration, R.attr.maxVelocity, R.attr.moveWhenScrollAtTop, R.attr.nestedScrollFlags, R.attr.onTouchUp, R.attr.touchAnchorId, R.attr.touchAnchorSide, R.attr.touchRegionId});
        b(r4);
        r4.recycle();
    }

    float a(float r2, float r3) {
        return (r2 * this.i) + (r3 * this.j);
    }

    public int d() {
        return this.t;
    }

    RectF e(ViewGroup r4, RectF r5) {
        int r0 = this.f;
        if (r0 != (-1)) goto L5;
        return null;
    L5:
        View r6 = r4.findViewById(r0);
        if (r6 != null) goto L8;
        return null;
    L8:
        r5.set(r6.getLeft(), r6.getTop(), r6.getRight(), r6.getBottom());
        return r5;
    }

    float f() {
        return this.q;
    }

    public float g() {
        return this.p;
    }

    boolean h() {
        return this.r;
    }

    float i(float r8, float r9) {
        float r3 = this.o.getProgress();
        this.o.e4(this.d, r3, this.h, this.g, this.l);
        float r0 = this.i;
        if (r0 == 0.0f) goto L8;
        float[] r10 = this.l;
        if (r10[0] != 0.0f) goto L13;
        r10[0] = 1.0E-7f;
    L13:
        return (r8 * r0) / r10[0];
    L8:
        float[] r11 = this.l;
        if (r11[1] != 0.0f) goto L12;
        r11[1] = 1.0E-7f;
    L12:
        return (r9 * this.j) / r11[1];
    }

    RectF j(ViewGroup r4, RectF r5) {
        int r0 = this.e;
        if (r0 != (-1)) goto L5;
        return null;
    L5:
        View r6 = r4.findViewById(r0);
        if (r6 != null) goto L8;
        return null;
    L8:
        r5.set(r6.getLeft(), r6.getTop(), r6.getRight(), r6.getBottom());
        return r5;
    }

    int k() {
        return this.e;
    }

    void l(MotionEvent r19, MotionLayout.f r20, int r21, q r22) {
        r20.b(r19);
        int r3 = r19.getAction();
        if (r3 != 0) goto L5;
        this.m = r19.getRawX();
        this.n = r19.getRawY();
        this.k = false;
        return;
    L5:
        if (r3 != 1) goto L7;
        this.k = false;
        r20.d(1000);
        float r2 = r20.e();
        float r1 = r20.c();
        float r4 = this.o.getProgress();
        int r11 = this.d;
        if (r11 == (-1)) goto L39;
        this.o.e4(r11, r4, this.h, this.g, this.l);
    L40:
        float r5 = this.i;
        float[] r6 = this.l;
        float r7 = r6[0];
        float r8 = r6[1];
        if (r5 == 0.0f) goto L43;
        float r9 = r2 / r7;
    L45:
        if (Float.isNaN(r9) == true) goto L47;
        float r10 = (r9 / 3.0f) + r4;
    L49:
        if (r10 == 0.0f) goto L64;
        if (r10 == 1.0f) goto L64;
        int r12 = this.c;
        if (r12 == 3) goto L64;
        MotionLayout r13 = this.o;
        if (r10 >= 0.5d) goto L57;
        float r14 = 0.0f;
    L58:
        r13.y4(r12, r14, r9);
        if (0.0f < r4) goto L61;
    L67:
        this.o.setState(MotionLayout.TransitionState.FINISHED);
        return;
    L61:
        if (1.0f <= r4) goto L67;
        return;
    L57:
        r14 = 1.0f;
    L64:
        if (0.0f >= r10) goto L67;
        if (1.0f <= r10) goto L67;
        return;
    L47:
        r10 = r4;
        goto L49
    L43:
        r9 = r1 / r8;
        goto L45
    L39:
        float r15 = Math.min(this.o.getWidth(), this.o.getHeight());
        float[] r16 = this.l;
        r16[1] = this.j * r15;
        r16[0] = r15 * this.i;
        goto L40
    L7:
        if (r3 != 2) goto L75;
        float r17 = r19.getRawY() - this.n;
        float r18 = r19.getRawX() - this.m;
        if (Math.abs((this.i * r18) + (this.j * r17)) <= this.u) goto L12;
    L13:
        float r110 = this.o.getProgress();
        if (this.k == true) goto L16;
        this.k = true;
        this.o.setProgress(r110);
    L16:
        int r111 = this.d;
        if (r111 == (-1)) goto L19;
        this.o.e4(r111, r110, this.h, this.g, this.l);
    L20:
        float r23 = this.i;
        float[] r112 = this.l;
        if (Math.abs(((r23 * r112[0]) + (this.j * r112[1])) * this.s) >= 0.01d) goto L24;
        float[] r24 = this.l;
        r24[0] = 0.01f;
        r24[1] = 0.01f;
    L24:
        if (this.i == 0.0f) goto L26;
        float r113 = r18 / this.l[0];
    L27:
        float r25 = Math.max(Math.min(r110 + r113, 1.0f), 0.0f);
        if (r25 == this.o.getProgress()) goto L34;
        this.o.setProgress(r25);
        r20.d(1000);
        float r26 = r20.e();
        float r27 = r20.c();
        if (this.i == 0.0f) goto L32;
        float r28 = r26 / this.l[0];
    L33:
        this.o.c = r28;
    L35:
        this.m = r19.getRawX();
        this.n = r19.getRawY();
        return;
    L32:
        r28 = r27 / this.l[1];
        goto L33
    L34:
        this.o.c = 0.0f;
        goto L35
    L26:
        r113 = r17 / this.l[1];
        goto L27
    L19:
        float r29 = Math.min(this.o.getWidth(), this.o.getHeight());
        float[] r114 = this.l;
        r114[1] = this.j * r29;
        r114[0] = r29 * this.i;
        goto L20
    L12:
        if (this.k == true) goto L13;
        return;
    }

    void m(float r9, float r10) {
        float r0 = this.o.getProgress();
        if (this.k == true) goto L5;
        this.k = true;
        this.o.setProgress(r0);
    L5:
        this.o.e4(this.d, r0, this.h, this.g, this.l);
        float r1 = this.i;
        float[] r2 = this.l;
        if (Math.abs((r1 * r2[0]) + (this.j * r2[1])) >= 0.01d) goto L8;
        float[] r3 = this.l;
        r3[0] = 0.01f;
        r3[1] = 0.01f;
    L8:
        float r4 = this.i;
        if (r4 == 0.0f) goto L11;
        float r11 = (r9 * r4) / this.l[0];
    L12:
        float r12 = Math.max(Math.min(r0 + r11, 1.0f), 0.0f);
        if (r12 == this.o.getProgress()) goto L16;
        this.o.setProgress(r12);
        return;
    L16:
        return;
    L11:
        r11 = (r10 * this.j) / this.l[1];
        goto L12
    }

    void n(float r10, float r11) {
        boolean r0 = false;
        this.k = false;
        float r1 = this.o.getProgress();
        this.o.e4(this.d, r1, this.h, this.g, this.l);
        float r2 = this.i;
        float[] r3 = this.l;
        float r4 = r3[0];
        float r5 = this.j;
        float r6 = r3[1];
        float r7 = 0.0f;
        if (r2 == 0.0f) goto L5;
        float r12 = (r10 * r2) / r4;
    L7:
        if (Float.isNaN(r12) == true) goto L10;
        r1 = r1 + (r12 / 3.0f);
    L10:
        if (r1 != 0.0f) goto L12;
        return;
    L12:
        if (r1 == 1.0f) goto L14;
        boolean r8 = true;
    L15:
        int r9 = this.c;
        if (r9 == 3) goto L19;
        r0 = true;
    L19:
        if ((r0 & r8) == false) goto L27;
        MotionLayout r13 = this.o;
        if (r1 < 0.5d) goto L24;
        r7 = 1.0f;
    L24:
        r13.y4(r9, r7, r12);
        return;
    L27:
        return;
    L14:
        r8 = false;
        goto L15
    L5:
        r12 = (r11 * r5) / r6;
        goto L7
    }

    void o(float r1, float r2) {
        this.m = r1;
        this.n = r2;
    }

    public void p(boolean r8) {
        if (r8 == false) goto L5;
        float[][] r9 = w;
        r9[4] = r9[3];
        r9[5] = r9[2];
        float[][] r10 = v;
        r10[5] = r10[2];
        r10[6] = r10[1];
    L6:
        float[] r11 = v[this.a];
        this.h = r11[0];
        this.g = r11[1];
        float[] r12 = w[this.b];
        this.i = r12[0];
        this.j = r12[1];
        return;
    L5:
        float[][] r13 = w;
        r13[4] = r13[2];
        r13[5] = r13[3];
        float[][] r14 = v;
        r14[5] = r14[1];
        r14[6] = r14[2];
        goto L6
    }

    void q(float r1, float r2) {
        this.m = r1;
        this.n = r2;
        this.k = false;
    }

    void r() {
        int r0 = this.d;
        if (r0 == (-1)) goto L7;
        View r1 = this.o.findViewById(r0);
        if (r1 != null) goto L9;
        Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + androidx.constraintlayout.motion.widget.a.b(this.o.getContext(), this.d));
    L9:
        if ((r1 instanceof NestedScrollView) == false) goto L12;
        NestedScrollView r2 = (NestedScrollView) r1;
        r2.setOnTouchListener(new a(this));
        r2.setOnScrollChangeListener(new b(this));
        return;
    L12:
        return;
    L7:
        r1 = null;
        goto L9
    }

    public String toString() {
        return this.i + " , " + this.j;
    }
}
