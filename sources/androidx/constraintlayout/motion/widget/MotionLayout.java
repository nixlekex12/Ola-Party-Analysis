package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.view.r0;
import com.live.party.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements r0 {
    public static boolean r0;
    private androidx.constraintlayout.motion.utils.g A;
    private c B;
    private androidx.constraintlayout.motion.widget.b C;
    boolean D;
    int E;
    int F;
    int G;
    int H;
    boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    float f807J;
    float K;
    long L;
    float M;
    private boolean N;
    private ArrayList<MotionHelper> O;
    private ArrayList<MotionHelper> P;
    private ArrayList<i> Q;
    private int R;
    private long S;
    private float T;
    private int U;
    private float V;
    boolean W;
    q a;
    protected boolean a0;
    Interpolator b;
    int b0;
    float c;
    int c0;
    private int d;
    int d0;
    int e0;
    int f;
    int f0;
    private int g;
    int g0;
    private int h;
    float h0;
    private int i;
    private androidx.constraintlayout.motion.widget.e i0;
    private boolean j;
    private boolean j0;
    HashMap<View, n> k;
    private h k0;
    private long l;
    TransitionState l0;
    private float m;
    e m0;
    float n;
    private boolean n0;
    float o;
    private RectF o0;
    private long p;
    private View p0;
    float q;
    ArrayList<Integer> q0;
    private boolean r;
    boolean s;
    boolean t;
    private i u;
    private float v;
    private float w;
    int x;
    d y;
    private boolean z;

    static final enum TransitionState extends Enum<TransitionState> {
        private static final /* synthetic */ TransitionState[] $VALUES = null;
        public static final TransitionState FINISHED = null;
        public static final TransitionState MOVING = null;
        public static final TransitionState SETUP = null;
        public static final TransitionState UNDEFINED = null;

        static {
            TransitionState r0 = new TransitionState("UNDEFINED", 0);
            UNDEFINED = r0;
            TransitionState r1 = new TransitionState("SETUP", 1);
            SETUP = r1;
            TransitionState r3 = new TransitionState("MOVING", 2);
            MOVING = r3;
            TransitionState r5 = new TransitionState("FINISHED", 3);
            FINISHED = r5;
            $VALUES = new TransitionState[]{r0, r1, r3, r5};
        }

        private TransitionState(String r1, int r2) {
            super(r1, r2);
        }

        public static TransitionState valueOf(String r1) {
            return (TransitionState) Enum.valueOf(TransitionState.class, r1);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ MotionLayout b;

        a(MotionLayout r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setNestedScrollingEnabled(true);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[TransitionState.values().length];
            a = r0;
            r0[TransitionState.UNDEFINED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[TransitionState.SETUP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[TransitionState.MOVING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[TransitionState.FINISHED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    class c extends o {
        float a;
        float b;
        float c;
        final /* synthetic */ MotionLayout d;

        c(MotionLayout r1) {
            this.d = r1;
        }

        @Override // androidx.constraintlayout.motion.widget.o
        public float a() {
            return this.d.c;
        }

        public void b(float r1, float r2, float r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r6) {
            float r0 = this.a;
            if (r0 <= 0.0f) goto L10;
            float r2 = this.c;
            if ((r0 / r2) >= r6) goto L7;
            r6 = r0 / r2;
        L7:
            float r4 = r0 - (r2 * r6);
            this.d.c = r4;
            float r1 = (r0 * r6) - (((r2 * r6) * r6) / 2.0f);
        L9:
            return r1 + this.b;
        L10:
            float r3 = this.c;
            if (((-r0) / r3) >= r6) goto L13;
            r6 = (-r0) / r3;
        L13:
            float r5 = (r3 * r6) + r0;
            this.d.c = r5;
            r1 = (r0 * r6) + (((r3 * r6) * r6) / 2.0f);
            goto L9
        }
    }

    private class d {
        float[] a;
        int[] b;
        float[] c;
        Path d;
        Paint e;
        Paint f;
        Paint g;
        Paint h;
        Paint i;
        private float[] j;
        final int k;
        final int l;
        final int m;
        final int n;
        final int o;
        DashPathEffect p;
        int q;
        Rect r;
        boolean s;
        int t;
        final /* synthetic */ MotionLayout u;

        public d(MotionLayout r7) {
            this.u = r7;
            this.k = -21965;
            this.l = -2067046;
            this.m = -13391360;
            this.n = 1996488704;
            this.o = 10;
            this.r = new Rect();
            this.s = false;
            this.t = 1;
            Paint r4 = new Paint();
            this.e = r4;
            r4.setAntiAlias(true);
            this.e.setColor(-21965);
            this.e.setStrokeWidth(2.0f);
            this.e.setStyle(Paint.Style.STROKE);
            Paint r0 = new Paint();
            this.f = r0;
            r0.setAntiAlias(true);
            this.f.setColor(-2067046);
            this.f.setStrokeWidth(2.0f);
            this.f.setStyle(Paint.Style.STROKE);
            Paint r1 = new Paint();
            this.g = r1;
            r1.setAntiAlias(true);
            this.g.setColor(-13391360);
            this.g.setStrokeWidth(2.0f);
            this.g.setStyle(Paint.Style.STROKE);
            Paint r2 = new Paint();
            this.h = r2;
            r2.setAntiAlias(true);
            this.h.setColor(-13391360);
            this.h.setTextSize(r7.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.j = new float[8];
            Paint r8 = new Paint();
            this.i = r8;
            r8.setAntiAlias(true);
            DashPathEffect r9 = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.p = r9;
            this.g.setPathEffect(r9);
            this.c = new float[100];
            this.b = new int[50];
            if (this.s == false) goto L6;
            this.e.setStrokeWidth(8.0f);
            this.i.setStrokeWidth(8.0f);
            this.f.setStrokeWidth(8.0f);
            this.t = 4;
            return;
        }

        private void c(Canvas r3) {
            r3.drawLines(this.a, this.e);
        }

        private void d(Canvas r7) {
            int r0 = 0;
            boolean r1 = false;
            boolean r2 = false;
        L4:
            if (r0 >= this.q) goto L12;
            int r3 = this.b[r0];
            if (r3 != 1) goto L9;
            r1 = true;
        L9:
            if (r3 != 2) goto L11;
            r2 = true;
        L11:
            r0 = r0 + 1;
            goto L4
        L12:
            if (r1 == false) goto L14;
            g(r7);
        L14:
            if (r2 == false) goto L20;
            e(r7);
            return;
        }

        private void e(Canvas r19) {
            float[] r1 = this.a;
            float r2 = r1[0];
            float r4 = r1[1];
            float r5 = r1[r1.length - 2];
            float r3 = r1[r1.length - 1];
            r19.drawLine(Math.min(r2, r5), Math.max(r4, r3), Math.max(r2, r5), Math.max(r4, r3), this.g);
            r19.drawLine(Math.min(r2, r5), Math.min(r4, r3), Math.min(r2, r5), Math.max(r4, r3), this.g);
        }

        private void f(Canvas r19, float r20, float r21) {
            float[] r1 = this.a;
            float r2 = r1[0];
            float r8 = r1[1];
            float r4 = r1[r1.length - 2];
            float r9 = r1[r1.length - 1];
            float r3 = Math.min(r2, r4);
            float r10 = Math.max(r8, r9);
            float r5 = r20 - Math.min(r2, r4);
            float r11 = Math.max(r8, r9) - r21;
            String r6 = "" + (((int) (((double) ((r5 * 100.0f) / Math.abs(r4 - r2))) + 0.5d)) / 100.0f);
            l(r6, this.h);
            r19.drawText(r6, ((r5 / 2.0f) - (this.r.width() / 2)) + r3, r21 - 20.0f, this.h);
            r19.drawLine(r20, r21, Math.min(r2, r4), r21, this.g);
            String r7 = "" + (((int) (((double) ((r11 * 100.0f) / Math.abs(r9 - r8))) + 0.5d)) / 100.0f);
            l(r7, this.h);
            r19.drawText(r7, r20 + 5.0f, r10 - ((r11 / 2.0f) - (this.r.height() / 2)), this.h);
            r19.drawLine(r20, r21, r20, Math.max(r8, r9), this.g);
        }

        private void g(Canvas r9) {
            float[] r0 = this.a;
            r9.drawLine(r0[0], r0[1], r0[r0.length - 2], r0[r0.length - 1], this.g);
        }

        private void h(Canvas r13, float r14, float r15) {
            float[] r0 = this.a;
            float r1 = r0[0];
            float r3 = r0[1];
            float r4 = r0[r0.length - 2];
            float r2 = r0[r0.length - 1];
            float r5 = (float) Math.hypot(r1 - r4, r3 - r2);
            float r6 = r4 - r1;
            float r7 = r2 - r3;
            float r8 = (((r14 - r1) * r6) + ((r15 - r3) * r7)) / (r5 * r5);
            float r9 = r1 + (r6 * r8);
            float r10 = r3 + (r8 * r7);
            Path r11 = new Path();
            r11.moveTo(r14, r15);
            r11.lineTo(r9, r10);
            float r12 = (float) Math.hypot(r9 - r14, r10 - r15);
            String r16 = "" + (((int) ((r12 * 100.0f) / r5)) / 100.0f);
            l(r16, this.h);
            r13.drawTextOnPath(r16, r11, (r12 / 2.0f) - (this.r.width() / 2), -20.0f, this.h);
            r13.drawLine(r14, r15, r9, r10, this.g);
        }

        private void i(Canvas r16, float r17, float r18, int r19, int r20) {
            String r1 = "" + (((int) (((double) (((r17 - (r19 / 2)) * 100.0f) / (this.u.getWidth() - r19))) + 0.5d)) / 100.0f);
            l(r1, this.h);
            r16.drawText(r1, ((r17 / 2.0f) - (this.r.width() / 2)) + 0.0f, r18 - 20.0f, this.h);
            r16.drawLine(r17, r18, Math.min(0.0f, 1.0f), r18, this.g);
            String r2 = "" + (((int) (((double) (((r18 - (r20 / 2)) * 100.0f) / (this.u.getHeight() - r20))) + 0.5d)) / 100.0f);
            l(r2, this.h);
            r16.drawText(r2, r17 + 5.0f, 0.0f - ((r18 / 2.0f) - (this.r.height() / 2)), this.h);
            r16.drawLine(r17, r18, r17, Math.max(0.0f, 1.0f), this.g);
        }

        private void j(Canvas r7, n r8) {
            this.d.reset();
            int r1 = 0;
        L4:
            if (r1 > 50) goto L6;
            r8.e(r1 / 50, this.j, 0);
            Path r2 = this.d;
            float[] r3 = this.j;
            r2.moveTo(r3[0], r3[1]);
            Path r4 = this.d;
            float[] r5 = this.j;
            r4.lineTo(r5[2], r5[3]);
            Path r6 = this.d;
            float[] r9 = this.j;
            r6.lineTo(r9[4], r9[5]);
            Path r10 = this.d;
            float[] r11 = this.j;
            r10.lineTo(r11[6], r11[7]);
            this.d.close();
            r1 = r1 + 1;
            goto L4
        L6:
            this.e.setColor(1140850688);
            r7.translate(2.0f, 2.0f);
            r7.drawPath(this.d, this.e);
            r7.translate(-2.0f, -2.0f);
            this.e.setColor(-65536);
            r7.drawPath(this.d, this.e);
        }

        private void k(Canvas r20, int r21, int r22, n r23) {
            View r0 = r23.a;
            if (r0 == null) goto L5;
            int r11 = r0.getWidth();
            int r12 = r23.a.getHeight();
        L6:
            int r14 = 1;
        L8:
            if (r14 >= (r22 - 1)) goto L35;
            if (r21 == 4) goto L12;
        L14:
            float[] r1 = this.c;
            int r2 = r14 * 2;
            float r5 = r1[r2];
            float r4 = r1[r2 + 1];
            this.d.reset();
            this.d.moveTo(r5, r4 + 10.0f);
            this.d.lineTo(r5 + 10.0f, r4);
            this.d.lineTo(r5, r4 - 10.0f);
            this.d.lineTo(r5 - 10.0f, r4);
            this.d.close();
            int r3 = r14 - 1;
            r23.k(r3);
            if (r21 != 4) goto L25;
            int r6 = this.b[r3];
            if (r6 != 1) goto L20;
            h(r20, r5 - 0.0f, r4 - 0.0f);
        L19:
            int r10 = 3;
        L24:
            r20.drawPath(this.d, this.i);
        L26:
            if (r21 != 2) goto L28;
            h(r20, r5 - 0.0f, r4 - 0.0f);
        L28:
            if (r21 != r10) goto L31;
            f(r20, r5 - 0.0f, r4 - 0.0f);
        L31:
            if (r21 != 6) goto L33;
            i(r20, r5 - 0.0f, r4 - 0.0f, r11, r12);
        L33:
            r20.drawPath(this.d, this.i);
        L34:
            r14 = r14 + 1;
            goto L8
        L20:
            if (r6 != 2) goto L22;
            f(r20, r5 - 0.0f, r4 - 0.0f);
            goto L19
        L22:
            if (r6 != 3) goto L19;
            r10 = 3;
            i(r20, r5 - 0.0f, r4 - 0.0f, r11, r12);
            goto L24
        L25:
            r4 = r4;
            r5 = r5;
            r10 = 3;
            goto L26
        L12:
            if (this.b[r14 - 1] != 0) goto L14;
        L35:
            float[] r7 = this.a;
            if (r7.length <= 1) goto L42;
            r20.drawCircle(r7[0], r7[1], 8.0f, this.f);
            float[] r8 = this.a;
            r20.drawCircle(r8[r8.length - 2], r8[r8.length - 1], 8.0f, this.f);
            return;
        L42:
            return;
        L5:
            r11 = 0;
            r12 = 0;
            goto L6
        }

        public void a(Canvas r6, HashMap<View, n> r7, int r8, int r9) {
            if (r7 != null) goto L4;
            return;
        L4:
            if (r7.size() == 0) goto L42;
            r6.save();
            if (this.u.isInEditMode() == false) goto L9;
        L11:
            Iterator<n> r10 = r7.values().iterator();
        L13:
            if (r10.hasNext() == false) goto L30;
            n r0 = r10.next();
            int r1 = r0.h();
            if (r9 <= 0) goto L18;
            if (r1 != 0) goto L18;
            r1 = 1;
        L18:
            if (r1 == 0) goto L13;
            this.q = r0.c(this.c, this.b);
            if (r1 < 1) goto L13;
            int r2 = r8 / 16;
            float[] r3 = this.a;
            if (r3 != null) goto L25;
        L26:
            this.a = new float[r2 * 2];
            this.d = new Path();
        L27:
            int r4 = this.t;
            r6.translate(r4, r4);
            this.e.setColor(1996488704);
            this.i.setColor(1996488704);
            this.f.setColor(1996488704);
            this.g.setColor(1996488704);
            r0.d(this.a, r2);
            b(r6, r1, this.q, r0);
            this.e.setColor(-21965);
            this.f.setColor(-2067046);
            this.i.setColor(-2067046);
            this.g.setColor(-13391360);
            int r5 = this.t;
            r6.translate(-r5, -r5);
            b(r6, r1, this.q, r0);
            if (r1 != 5) goto L13;
            j(r6, r0);
            goto L13
        L25:
            if (r3.length == (r2 * 2)) goto L27;
        L30:
            r6.restore();
            return;
        L9:
            if ((r9 & 1) != 2) goto L11;
            String r11 = this.u.getContext().getResources().getResourceName(MotionLayout.p3(this.u)) + ":" + this.u.getProgress();
            r6.drawText(r11, 10.0f, this.u.getHeight() - 30, this.h);
            r6.drawText(r11, 11.0f, this.u.getHeight() - 29, this.e);
            goto L11
        }

        public void b(Canvas r2, int r3, int r4, n r5) {
            if (r3 != 4) goto L6;
            d(r2);
        L6:
            if (r3 != 2) goto L9;
            g(r2);
        L9:
            if (r3 != 3) goto L11;
            e(r2);
        L11:
            c(r2);
            k(r2, r3, r4, r5);
        }

        void l(String r4, Paint r5) {
            r5.getTextBounds(r4, 0, r4.length(), this.r);
        }
    }

    class e {
        androidx.constraintlayout.solver.widgets.d a;
        androidx.constraintlayout.solver.widgets.d b;
        androidx.constraintlayout.widget.b c;
        androidx.constraintlayout.widget.b d;
        int e;
        int f;
        final /* synthetic */ MotionLayout g;

        e(MotionLayout r1) {
            this.g = r1;
            this.a = new androidx.constraintlayout.solver.widgets.d();
            this.b = new androidx.constraintlayout.solver.widgets.d();
            this.c = null;
            this.d = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void i(androidx.constraintlayout.solver.widgets.d r12, androidx.constraintlayout.widget.b r13) {
            SparseArray<ConstraintWidget> r6 = new SparseArray();
            Constraints.LayoutParams r7 = new Constraints.LayoutParams(-2, -2);
            r6.clear();
            r6.put(0, r12);
            r6.put(this.g.getId(), r12);
            Iterator<ConstraintWidget> r0 = r12.e1().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ConstraintWidget r1 = r0.next();
            r6.put(((View) r1.t()).getId(), r1);
            goto L4
        L6:
            Iterator<ConstraintWidget> r8 = r12.e1().iterator();
        L8:
            if (r8.hasNext() == false) goto L19;
            ConstraintWidget r9 = r8.next();
            View r10 = (View) r9.t();
            r13.g(r10.getId(), r7);
            r9.Y0(r13.B(r10.getId()));
            r9.z0(r13.w(r10.getId()));
            if ((r10 instanceof ConstraintHelper) == false) goto L14;
            r13.e((ConstraintHelper) r10, r9, r7, r6);
            if ((r10 instanceof Barrier) == false) goto L14;
            ((Barrier) r10).w();
        L14:
            r7.resolveLayoutDirection(this.g.getLayoutDirection());
            MotionLayout.P3(this.g, false, r10, r9, r7, r6);
            if (r13.A(r10.getId()) != 1) goto L17;
            int r2 = r10.getVisibility();
        L18:
            r9.X0(r2);
            goto L8
        L17:
            r2 = r13.z(r10.getId());
            goto L18
        L19:
            Iterator<ConstraintWidget> r14 = r12.e1().iterator();
        L21:
            if (r14.hasNext() == false) goto L25;
            ConstraintWidget r3 = r14.next();
            if ((r3 instanceof androidx.constraintlayout.solver.widgets.j) == false) goto L21;
            ConstraintHelper r4 = (ConstraintHelper) r3.t();
            androidx.constraintlayout.solver.widgets.g r5 = (androidx.constraintlayout.solver.widgets.g) r3;
            r4.u(r12, r5, r6);
            ((androidx.constraintlayout.solver.widgets.j) r5).h1();
            goto L21
        }

        public void a() {
            int r0 = this.g.getChildCount();
            this.g.k.clear();
            int r1 = 0;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L5;
            View r3 = this.g.getChildAt(r2);
            this.g.k.put(r3, new n(r3));
            r2 = r2 + 1;
        L5:
            if (r1 >= r0) goto L26;
            View r4 = this.g.getChildAt(r1);
            n r5 = this.g.k.get(r4);
            if (r5 == null) goto L25;
            if (this.c == null) goto L18;
            ConstraintWidget r6 = c(this.a, r4);
            if (r6 == null) goto L15;
            r5.t(r6, this.c);
            goto L18
        L15:
            if (this.g.x == 0) goto L18;
            Log.e("MotionLayout", androidx.constraintlayout.motion.widget.a.a() + "no widget for  " + androidx.constraintlayout.motion.widget.a.c(r4) + " (" + r4.getClass().getName() + ")");
        L18:
            if (this.d == null) goto L25;
            ConstraintWidget r7 = c(this.b, r4);
            if (r7 == null) goto L23;
            r5.q(r7, this.d);
            goto L25
        L23:
            if (this.g.x == 0) goto L25;
            Log.e("MotionLayout", androidx.constraintlayout.motion.widget.a.a() + "no widget for  " + androidx.constraintlayout.motion.widget.a.c(r4) + " (" + r4.getClass().getName() + ")");
        L25:
            r1 = r1 + 1;
            goto L5
        }

        void b(androidx.constraintlayout.solver.widgets.d r5, androidx.constraintlayout.solver.widgets.d r6) {
            ArrayList<ConstraintWidget> r0 = r5.e1();
            HashMap<ConstraintWidget, ConstraintWidget> r1 = new HashMap();
            r1.put(r5, r6);
            r6.e1().clear();
            r6.m(r5, r1);
            Iterator<ConstraintWidget> r7 = r0.iterator();
        L4:
            if (r7.hasNext() == false) goto L19;
            ConstraintWidget r2 = r7.next();
            if ((r2 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L9;
            ConstraintWidget r3 = new androidx.constraintlayout.solver.widgets.a();
        L18:
            r6.a(r3);
            r1.put(r2, r3);
            goto L4
        L9:
            if ((r2 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L12;
            r3 = new androidx.constraintlayout.solver.widgets.f();
            goto L18
        L12:
            if ((r2 instanceof androidx.constraintlayout.solver.widgets.e) == false) goto L15;
            r3 = new androidx.constraintlayout.solver.widgets.e();
            goto L18
        L15:
            if ((r2 instanceof androidx.constraintlayout.solver.widgets.g) == false) goto L17;
            r3 = new androidx.constraintlayout.solver.widgets.h();
            goto L18
        L17:
            r3 = new ConstraintWidget();
            goto L18
        L19:
            Iterator<ConstraintWidget> r8 = r0.iterator();
        L21:
            if (r8.hasNext() == false) goto L23;
            ConstraintWidget r9 = r8.next();
            r1.get(r9).m(r9, r1);
            goto L21
        }

        ConstraintWidget c(androidx.constraintlayout.solver.widgets.d r5, View r6) {
            if (r5.t() != r6) goto L5;
            return r5;
        L5:
            ArrayList<ConstraintWidget> r7 = r5.e1();
            int r0 = r7.size();
            int r1 = 0;
        L6:
            if (r1 >= r0) goto L11;
            ConstraintWidget r2 = r7.get(r1);
            if (r2.t() == r6) goto L9;
            r1 = r1 + 1;
            goto L6
        L9:
            return r2;
        L11:
            return null;
        }

        void d(androidx.constraintlayout.solver.widgets.d r5, androidx.constraintlayout.widget.b r6, androidx.constraintlayout.widget.b r7) {
            this.c = r6;
            this.d = r7;
            this.a = new androidx.constraintlayout.solver.widgets.d();
            this.b = new androidx.constraintlayout.solver.widgets.d();
            this.a.J1(MotionLayout.H3(this.g).w1());
            this.b.J1(MotionLayout.K3(this.g).w1());
            this.a.h1();
            this.b.h1();
            b(MotionLayout.L3(this.g), this.a);
            b(MotionLayout.M3(this.g), this.b);
            if (this.g.o <= 0.5d) goto L7;
            if (r6 == null) goto L6;
            i(this.a, r6);
        L6:
            i(this.b, r7);
        L10:
            this.a.L1(MotionLayout.N3(this.g));
            this.a.N1();
            this.b.L1(MotionLayout.O3(this.g));
            this.b.N1();
            ViewGroup.LayoutParams r8 = this.g.getLayoutParams();
            if (r8 != null) goto L13;
            return;
        L13:
            if (r8.width != (-2)) goto L16;
            androidx.constraintlayout.solver.widgets.d r9 = this.a;
            ConstraintWidget.DimensionBehaviour r0 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            r9.D0(r0);
            this.b.D0(r0);
        L16:
            if (r8.height != (-2)) goto L20;
            androidx.constraintlayout.solver.widgets.d r10 = this.a;
            ConstraintWidget.DimensionBehaviour r11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            r10.U0(r11);
            this.b.U0(r11);
            return;
        L20:
            return;
        L7:
            i(this.b, r7);
            if (r6 == null) goto L10;
            i(this.a, r6);
            goto L10
        }

        public boolean e(int r2, int r3) {
            if (r2 == this.e) goto L5;
        L8:
            return true;
        L5:
            if (r3 != this.f) goto L8;
            return false;
        }

        public void f(int r12, int r13) {
            int r0 = View.MeasureSpec.getMode(r12);
            int r3 = View.MeasureSpec.getMode(r13);
            MotionLayout r4 = this.g;
            r4.f0 = r0;
            r4.g0 = r3;
            int r5 = r4.getOptimizationLevel();
            MotionLayout r6 = this.g;
            if (r6.f != r6.getStartState()) goto L8;
            MotionLayout.u3(this.g, this.b, r5, r12, r13);
            if (this.c == null) goto L11;
            MotionLayout.v3(this.g, this.a, r5, r12, r13);
        L11:
            boolean r7 = false;
            if ((this.g.getParent() instanceof MotionLayout) == true) goto L14;
        L17:
            boolean r8 = true;
        L18:
            if (r8 == false) goto L36;
            MotionLayout r9 = this.g;
            r9.f0 = r0;
            r9.g0 = r3;
            if (r9.f != r9.getStartState()) goto L25;
            MotionLayout.z3(this.g, this.b, r5, r12, r13);
            if (this.c == null) goto L28;
            MotionLayout.B3(this.g, this.a, r5, r12, r13);
        L28:
            this.g.b0 = this.a.U();
            this.g.c0 = this.a.y();
            this.g.d0 = this.b.U();
            this.g.e0 = this.b.y();
            MotionLayout r1 = this.g;
            if (r1.b0 == r1.d0) goto L31;
        L34:
            boolean r10 = true;
        L35:
            r1.a0 = r10;
            goto L36
        L31:
            if (r1.c0 != r1.e0) goto L34;
            r10 = false;
            goto L35
        L25:
            if (this.c == null) goto L27;
            MotionLayout.C3(this.g, this.a, r5, r12, r13);
        L27:
            MotionLayout.D3(this.g, this.b, r5, r12, r13);
        L36:
            MotionLayout r2 = this.g;
            int r11 = r2.b0;
            int r14 = r2.c0;
            int r15 = r2.f0;
            if (r15 == Integer.MIN_VALUE) goto L39;
            if (r15 == 0) goto L39;
        L40:
            int r16 = r2.g0;
            if (r16 == Integer.MIN_VALUE) goto L43;
            if (r16 == 0) goto L43;
        L45:
            if (this.a.E1() == false) goto L47;
        L50:
            boolean r17 = true;
        L52:
            if (this.a.C1() == false) goto L54;
        L55:
            r7 = true;
        L56:
            MotionLayout.J3(this.g, r12, r13, r11, r14, r17, r7);
            return;
        L54:
            if (this.b.C1() == false) goto L56;
        L47:
            if (this.b.E1() == true) goto L50;
            r17 = false;
        L43:
            r14 = (int) (r14 + (r2.h0 * (r2.e0 - r14)));
        L39:
            r11 = (int) (r11 + (r2.h0 * (r2.d0 - r11)));
            goto L40
        L14:
            if (r0 != 1073741824) goto L17;
            if (r3 != 1073741824) goto L17;
            r8 = false;
            goto L18
        L8:
            if (this.c == null) goto L10;
            MotionLayout.w3(this.g, this.a, r5, r12, r13);
        L10:
            MotionLayout.y3(this.g, this.b, r5, r12, r13);
            goto L11
        }

        public void g() {
            f(MotionLayout.Q3(this.g), MotionLayout.s3(this.g));
            MotionLayout.t3(this.g);
        }

        public void h(int r1, int r2) {
            this.e = r1;
            this.f = r2;
        }
    }

    protected interface f {
        void a();

        void b(MotionEvent r1);

        float c();

        void d(int r1);

        float e();
    }

    private static class g implements f {
        private static g b;
        VelocityTracker a;

        static {
            b = new g();
        }

        private g() {
        }

        public static g f() {
            g r0 = b;
            r0.a = VelocityTracker.obtain();
            return b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void a() {
            VelocityTracker r0 = this.a;
            if (r0 == null) goto L6;
            r0.recycle();
            this.a = null;
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void b(MotionEvent r2) {
            VelocityTracker r0 = this.a;
            if (r0 == null) goto L6;
            r0.addMovement(r2);
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float c() {
            VelocityTracker r0 = this.a;
            if (r0 != null) goto L5;
            return 0.0f;
        L5:
            return r0.getYVelocity();
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void d(int r2) {
            VelocityTracker r0 = this.a;
            if (r0 == null) goto L6;
            r0.computeCurrentVelocity(r2);
            return;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float e() {
            VelocityTracker r0 = this.a;
            if (r0 != null) goto L5;
            return 0.0f;
        L5:
            return r0.getXVelocity();
        }
    }

    class h {
        float a;
        float b;
        int c;
        int d;
        final String e;
        final String f;
        final String g;
        final String h;
        final /* synthetic */ MotionLayout i;

        h(MotionLayout r1) {
            this.i = r1;
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = -1;
            this.d = -1;
            this.e = "motion.progress";
            this.f = "motion.velocity";
            this.g = "motion.StartState";
            this.h = "motion.EndState";
        }

        void a() {
            int r0 = this.c;
            if (r0 == (-1)) goto L5;
        L6:
            if (r0 != (-1)) goto L8;
            this.i.C4(this.d);
        L12:
            this.i.setState(TransitionState.SETUP);
        L14:
            if (Float.isNaN(this.b) == true) goto L16;
            this.i.v4(this.a, this.b);
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = -1;
            this.d = -1;
            return;
        L16:
            if (Float.isNaN(this.a) == false) goto L18;
            return;
        L18:
            this.i.setProgress(this.a);
            return;
        L8:
            int r2 = this.d;
            if (r2 != (-1)) goto L11;
            this.i.setState(r0, -1, -1);
            goto L12
        L11:
            this.i.w4(r0, r2);
            goto L12
        L5:
            if (this.d == (-1)) goto L14;
            goto L6
        }

        public Bundle b() {
            Bundle r0 = new Bundle();
            r0.putFloat("motion.progress", this.a);
            r0.putFloat("motion.velocity", this.b);
            r0.putInt("motion.StartState", this.c);
            r0.putInt("motion.EndState", this.d);
            return r0;
        }

        public void c() {
            this.d = MotionLayout.p3(this.i);
            this.c = MotionLayout.r3(this.i);
            this.b = this.i.getVelocity();
            this.a = this.i.getProgress();
        }

        public void d(int r1) {
            this.d = r1;
        }

        public void e(float r1) {
            this.a = r1;
        }

        public void f(int r1) {
            this.c = r1;
        }

        public void g(Bundle r2) {
            this.a = r2.getFloat("motion.progress");
            this.b = r2.getFloat("motion.velocity");
            this.c = r2.getInt("motion.StartState");
            this.d = r2.getInt("motion.EndState");
        }

        public void h(float r1) {
            this.b = r1;
        }
    }

    public interface i {
        void a(MotionLayout r1, int r2, int r3, float r4);

        void b(MotionLayout r1, int r2);

        void c(MotionLayout r1, int r2, int r3);

        void d(MotionLayout r1, int r2, boolean r3, float r4);
    }

    public MotionLayout(@NonNull Context r5, @Nullable AttributeSet r6) {
        super(r5, r6);
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.j = true;
        this.k = new HashMap();
        this.l = 0;
        this.m = 1.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.q = 0.0f;
        this.s = false;
        this.t = false;
        this.x = 0;
        this.z = false;
        this.A = new androidx.constraintlayout.motion.utils.g();
        this.B = new c(this);
        this.D = true;
        this.I = false;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = 0;
        this.S = -1;
        this.T = 0.0f;
        this.U = 0;
        this.V = 0.0f;
        this.W = false;
        this.a0 = false;
        this.i0 = new androidx.constraintlayout.motion.widget.e();
        this.j0 = false;
        this.l0 = TransitionState.UNDEFINED;
        this.m0 = new e(this);
        this.n0 = false;
        this.o0 = new RectF();
        this.p0 = null;
        this.q0 = new ArrayList();
        l4(r6);
    }

    public MotionLayout(@NonNull Context r4, @Nullable AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.j = true;
        this.k = new HashMap();
        this.l = 0;
        this.m = 1.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.q = 0.0f;
        this.s = false;
        this.t = false;
        this.x = 0;
        this.z = false;
        this.A = new androidx.constraintlayout.motion.utils.g();
        this.B = new c(this);
        this.D = true;
        this.I = false;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = 0;
        this.S = -1;
        this.T = 0.0f;
        this.U = 0;
        this.V = 0.0f;
        this.W = false;
        this.a0 = false;
        this.i0 = new androidx.constraintlayout.motion.widget.e();
        this.j0 = false;
        this.l0 = TransitionState.UNDEFINED;
        this.m0 = new e(this);
        this.n0 = false;
        this.o0 = new RectF();
        this.p0 = null;
        this.q0 = new ArrayList();
        l4(r5);
    }

    static /* synthetic */ void B3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    static /* synthetic */ void C3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    static /* synthetic */ void D3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    private static boolean G4(float r5, float r6, float r7) {
        if (r5 <= 0.0f) goto L9;
        float r3 = r5 / r7;
        if ((r6 + ((r5 * r3) - (((r7 * r3) * r3) / 2.0f))) > 1.0f) goto L14;
        return false;
    L14:
        return true;
    L9:
        float r4 = (-r5) / r7;
        if ((r6 + ((r5 * r4) + (((r7 * r4) * r4) / 2.0f))) < 0.0f) goto L15;
        return false;
    L15:
        return true;
    }

    static /* synthetic */ androidx.constraintlayout.solver.widgets.d H3(MotionLayout r1) {
        return r1.mLayoutWidget;
    }

    static /* synthetic */ void J3(MotionLayout r1, int r2, int r3, int r4, int r5, boolean r6, boolean r7) {
        r1.resolveMeasuredDimension(r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ androidx.constraintlayout.solver.widgets.d K3(MotionLayout r1) {
        return r1.mLayoutWidget;
    }

    static /* synthetic */ androidx.constraintlayout.solver.widgets.d L3(MotionLayout r1) {
        return r1.mLayoutWidget;
    }

    static /* synthetic */ androidx.constraintlayout.solver.widgets.d M3(MotionLayout r1) {
        return r1.mLayoutWidget;
    }

    static /* synthetic */ boolean N3(MotionLayout r1) {
        return r1.isRtl();
    }

    static /* synthetic */ boolean O3(MotionLayout r1) {
        return r1.isRtl();
    }

    static /* synthetic */ void P3(MotionLayout r1, boolean r2, View r3, ConstraintWidget r4, ConstraintLayout.LayoutParams r5, SparseArray r6) {
        r1.applyConstraintsFromLayoutParams(r2, r3, r4, r5, r6);
    }

    static /* synthetic */ int Q3(MotionLayout r1) {
        return r1.h;
    }

    private void S3() {
        q r1 = this.a;
        if (r1 != null) goto L6;
        Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
        return;
    L6:
        int r2 = r1.x();
        q r3 = this.a;
        T3(r2, r3.i(r3.x()));
        SparseIntArray r4 = new SparseIntArray();
        SparseIntArray r5 = new SparseIntArray();
        Iterator<q.b> r6 = this.a.l().iterator();
    L8:
        if (r6.hasNext() == false) goto L21;
        q.b r7 = r6.next();
        q.b r8 = this.a.c;
        V3(r7);
        int r9 = r7.z();
        int r10 = r7.x();
        String r11 = androidx.constraintlayout.motion.widget.a.b(getContext(), r9);
        String r12 = androidx.constraintlayout.motion.widget.a.b(getContext(), r10);
        if (r4.get(r9) != r10) goto L13;
        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + r11 + "->" + r12);
    L13:
        if (r5.get(r10) != r9) goto L15;
        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + r11 + "->" + r12);
    L15:
        r4.put(r9, r10);
        r5.put(r10, r9);
        if (this.a.i(r9) != null) goto L19;
        Log.e("MotionLayout", " no such constraintSetStart " + r11);
    L19:
        if (this.a.i(r10) != null) goto L8;
        Log.e("MotionLayout", " no such constraintSetEnd " + r11);
        goto L8
    }

    private void T3(int r11, androidx.constraintlayout.widget.b r12) {
        String r13 = androidx.constraintlayout.motion.widget.a.b(getContext(), r11);
        int r1 = getChildCount();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L12;
        View r6 = getChildAt(r3);
        int r7 = r6.getId();
        if (r7 != (-1)) goto L9;
        Log.w("MotionLayout", "CHECK: " + r13 + " ALL VIEWS SHOULD HAVE ID's " + r6.getClass().getName() + " does not!");
    L9:
        if (r12.v(r7) != null) goto L11;
        Log.w("MotionLayout", "CHECK: " + r13 + " NO CONSTRAINTS for " + androidx.constraintlayout.motion.widget.a.c(r6));
    L11:
        r3 = r3 + 1;
        goto L4
    L12:
        int[] r4 = r12.x();
    L14:
        if (r2 >= r4.length) goto L25;
        int r5 = r4[r2];
        String r8 = androidx.constraintlayout.motion.widget.a.b(getContext(), r5);
        if (findViewById(r4[r2]) != null) goto L19;
        Log.w("MotionLayout", "CHECK: " + r13 + " NO View matches id " + r8);
    L19:
        if (r12.w(r5) != (-1)) goto L22;
        Log.w("MotionLayout", "CHECK: " + r13 + "(" + r8 + ") no LAYOUT_HEIGHT");
    L22:
        if (r12.B(r5) != (-1)) goto L24;
        Log.w("MotionLayout", "CHECK: " + r13 + "(" + r8 + ") no LAYOUT_HEIGHT");
    L24:
        r2 = r2 + 1;
        goto L14
    }

    private void V3(q.b r2) {
        if (r2.z() != r2.x()) goto L6;
        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        return;
    }

    private void W3() {
        int r1 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        View r3 = getChildAt(r2);
        n r4 = this.k.get(r3);
        if (r4 == null) goto L8;
        r4.s(r3);
    L8:
        r2 = r2 + 1;
        goto L3
    }

    private void Y3() {
        float r1 = Math.signum(this.q - this.o);
        long r2 = getNanoTime();
        Interpolator r3 = this.b;
        if ((r3 instanceof androidx.constraintlayout.motion.utils.g) == true) goto L5;
        float r4 = (((r2 - this.p) * r1) * 1.0E-9f) / this.m;
    L6:
        float r7 = this.o + r4;
        if (this.r == false) goto L9;
        r7 = this.q;
    L9:
        int r5 = 0;
        if (r1 <= 0.0f) goto L14;
        if (r7 < this.q) goto L14;
    L17:
        r7 = this.q;
        boolean r9 = true;
    L19:
        if (r3 == null) goto L25;
        if (r9 == true) goto L25;
        if (this.z == false) goto L24;
        r7 = r3.getInterpolation((r2 - this.l) * 1.0E-9f);
        goto L25
    L24:
        r7 = r3.getInterpolation(r7);
    L25:
        if (r1 <= 0.0f) goto L29;
        if (r7 < this.q) goto L29;
    L32:
        r7 = this.q;
    L33:
        this.h0 = r7;
        int r6 = getChildCount();
        long r8 = getNanoTime();
    L34:
        if (r5 >= r6) goto L40;
        View r10 = getChildAt(r5);
        n r11 = this.k.get(r10);
        if (r11 == null) goto L38;
        r11.o(r10, r7, r8, this.i0);
    L38:
        r5 = r5 + 1;
        goto L34
    L40:
        if (this.a0 == false) goto L46;
        requestLayout();
        return;
    L46:
        return;
    L29:
        if (r1 > 0.0f) goto L33;
        if (r7 > this.q) goto L33;
    L14:
        if (r1 <= 0.0f) goto L16;
    L18:
        r9 = false;
        goto L19
    L16:
        if (r7 > this.q) goto L18;
    L5:
        r4 = 0.0f;
        goto L6
    }

    private void a4() {
        if (this.u != null) goto L9;
        ArrayList<i> r1 = this.Q;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.isEmpty() == false) goto L9;
        return;
    L9:
        if (this.V != this.n) goto L11;
        return;
    L11:
        if (this.U == (-1)) goto L22;
        i r2 = this.u;
        if (r2 == null) goto L15;
        r2.c(this, this.d, this.g);
    L15:
        ArrayList<i> r3 = this.Q;
        if (r3 == null) goto L21;
        Iterator<i> r4 = r3.iterator();
    L19:
        if (r4.hasNext() == false) goto L21;
        r4.next().c(this, this.d, this.g);
    L21:
        this.W = true;
    L22:
        this.U = -1;
        float r5 = this.n;
        this.V = r5;
        i r6 = this.u;
        if (r6 == null) goto L25;
        r6.a(this, this.d, this.g, r5);
    L25:
        ArrayList<i> r7 = this.Q;
        if (r7 == null) goto L31;
        Iterator<i> r8 = r7.iterator();
    L29:
        if (r8.hasNext() == false) goto L31;
        r8.next().a(this, this.d, this.g, this.n);
    L31:
        this.W = true;
    }

    private boolean j4(float r9, float r10, View r11, MotionEvent r12) {
        if ((r11 instanceof ViewGroup) == false) goto L10;
        ViewGroup r1 = (ViewGroup) r11;
        int r3 = r1.getChildCount();
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L10;
        if (j4(r11.getLeft() + r9, r11.getTop() + r10, r1.getChildAt(r4), r12) == true) goto L8;
        r4 = r4 + 1;
        goto L5
    L8:
        return true;
    L10:
        this.o0.set(r11.getLeft() + r9, r11.getTop() + r10, r9 + r11.getRight(), r10 + r11.getBottom());
        if (r12.getAction() != 0) goto L18;
        if (this.o0.contains(r12.getX(), r12.getY()) == true) goto L15;
    L20:
        return false;
    L15:
        if (r11.onTouchEvent(r12) == false) goto L20;
        return true;
    L18:
        if (r11.onTouchEvent(r12) == false) goto L20;
        return true;
    }

    private void l4(AttributeSet r10) {
        r0 = isInEditMode();
        if (r10 == null) goto L35;
        TypedArray r11 = getContext().obtainStyledAttributes(r10, new int[]{R.attr.applyMotionScene, R.attr.currentState, R.attr.layoutDescription, R.attr.motionDebug, R.attr.motionProgress, R.attr.showPaths});
        int r1 = r11.getIndexCount();
        int r4 = 0;
        boolean r5 = true;
    L5:
        if (r4 >= r1) goto L29;
        int r6 = r11.getIndex(r4);
        int r7 = 2;
        if (r6 != 2) goto L9;
        int r8 = r11.getResourceId(r6, -1);
        this.a = new q(getContext(), this, r8);
    L28:
        r4 = r4 + 1;
        goto L5
    L9:
        if (r6 != 1) goto L12;
        this.f = r11.getResourceId(r6, -1);
        goto L28
    L12:
        if (r6 != 4) goto L14;
        this.q = r11.getFloat(r6, 0.0f);
        this.s = true;
        goto L28
    L14:
        if (r6 != 0) goto L17;
        r5 = r11.getBoolean(r6, r5);
        goto L28
    L17:
        if (r6 != 5) goto L26;
        if (this.x != 0) goto L28;
        if (r11.getBoolean(r6, false) == true) goto L24;
        r7 = 0;
    L24:
        this.x = r7;
        goto L28
    L26:
        if (r6 != 3) goto L28;
        this.x = r11.getInt(r6, 0);
        goto L28
    L29:
        r11.recycle();
        if (this.a != null) goto L32;
        Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
    L32:
        if (r5 == true) goto L35;
        this.a = null;
    L35:
        if (this.x == 0) goto L38;
        S3();
    L38:
        if (this.f != (-1)) goto L52;
        q r12 = this.a;
        if (r12 == null) goto L53;
        this.f = r12.x();
        this.d = this.a.x();
        this.g = this.a.n();
        return;
    L53:
        return;
    }

    static /* synthetic */ int p3(MotionLayout r1) {
        return r1.g;
    }

    static /* synthetic */ int r3(MotionLayout r1) {
        return r1.d;
    }

    static /* synthetic */ int s3(MotionLayout r1) {
        return r1.i;
    }

    static /* synthetic */ void t3(MotionLayout r1) {
        r1.x4();
    }

    private void t4() {
        if (this.u != null) goto L9;
        ArrayList<i> r1 = this.Q;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.isEmpty() == false) goto L9;
        return;
    L9:
        this.W = false;
        Iterator<Integer> r2 = this.q0.iterator();
    L11:
        if (r2.hasNext() == false) goto L21;
        Integer r3 = r2.next();
        i r4 = this.u;
        if (r4 == null) goto L15;
        r4.b(this, r3.intValue());
    L15:
        ArrayList<i> r5 = this.Q;
        if (r5 == null) goto L11;
        Iterator<i> r6 = r5.iterator();
    L19:
        if (r6.hasNext() == false) goto L11;
        r6.next().b(this, r3.intValue());
        goto L19
    L21:
        this.q0.clear();
    }

    static /* synthetic */ void u3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    static /* synthetic */ void v3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    static /* synthetic */ void w3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    private void x4() {
        int r1 = getChildCount();
        this.m0.a();
        boolean r2 = true;
        this.s = true;
        int r8 = getWidth();
        int r9 = getHeight();
        int r3 = this.a.h();
        int r10 = 0;
        if (r3 == (-1)) goto L10;
        int r4 = 0;
    L5:
        if (r4 >= r1) goto L10;
        n r5 = this.k.get(getChildAt(r4));
        if (r5 == null) goto L9;
        r5.r(r3);
    L9:
        r4 = r4 + 1;
    L10:
        int r11 = 0;
    L11:
        if (r11 >= r1) goto L16;
        n r6 = this.k.get(getChildAt(r11));
        if (r6 == null) goto L15;
        this.a.q(r6);
        r6.v(r8, r9, this.m, getNanoTime());
    L15:
        r11 = r11 + 1;
        goto L11
    L16:
        float r7 = this.a.w();
        if (r7 != 0.0f) goto L19;
        return;
    L19:
        if (r7 >= 0.0d) goto L21;
        boolean r12 = true;
    L22:
        float r13 = Math.abs(r7);
        float r14 = -3.4028235E38f;
        float r15 = Float.MAX_VALUE;
        int r16 = 0;
        float r17 = Float.MAX_VALUE;
        float r18 = -3.4028235E38f;
    L23:
        if (r16 >= r1) goto L32;
        n r19 = this.k.get(getChildAt(r16));
        if (Float.isNaN(r19.k) == false) goto L34;
        float r110 = r19.i();
        float r20 = r19.j();
        if (r12 == false) goto L30;
        float r21 = r20 - r110;
    L31:
        r17 = Math.min(r17, r21);
        r18 = Math.max(r18, r21);
        r16 = r16 + 1;
        goto L23
    L30:
        r21 = r20 + r110;
    L34:
        if (r2 == false) goto L50;
        int r22 = 0;
    L36:
        if (r22 >= r1) goto L41;
        n r23 = this.k.get(getChildAt(r22));
        if (Float.isNaN(r23.k) == true) goto L40;
        r15 = Math.min(r15, r23.k);
        r14 = Math.max(r14, r23.k);
    L40:
        r22 = r22 + 1;
    L41:
        if (r10 >= r1) goto L76;
        n r24 = this.k.get(getChildAt(r10));
        if (Float.isNaN(r24.k) == true) goto L49;
        r24.m = 1.0f / (1.0f - r13);
        float r25 = r24.k;
        if (r12 == false) goto L47;
        float r26 = ((r14 - r25) / (r14 - r15)) * r13;
    L48:
        r24.l = r13 - r26;
        goto L49
    L47:
        r26 = ((r25 - r15) * r13) / (r14 - r15);
    L49:
        r10 = r10 + 1;
        goto L41
    L76:
        return;
    L50:
        if (r10 >= r1) goto L77;
        n r27 = this.k.get(getChildAt(r10));
        float r28 = r27.i();
        float r29 = r27.j();
        if (r12 == false) goto L54;
        float r30 = r29 - r28;
    L55:
        r27.m = 1.0f / (1.0f - r13);
        r27.l = r13 - (((r30 - r17) * r13) / (r18 - r17));
        r10 = r10 + 1;
        goto L50
    L54:
        r30 = r29 + r28;
        goto L55
    L77:
        return;
    L32:
        r2 = false;
        goto L34
    L21:
        r12 = false;
        goto L22
    }

    static /* synthetic */ void y3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    static /* synthetic */ void z3(MotionLayout r1, androidx.constraintlayout.solver.widgets.d r2, int r3, int r4, int r5) {
        r1.resolveSystem(r2, r3, r4, r5);
    }

    public void A4() {
        R3(0.0f);
    }

    public void C4(int r2) {
        if (isAttachedToWindow() == false) goto L5;
        E4(r2, -1, -1);
        return;
    L5:
        if (this.k0 != null) goto L7;
        this.k0 = new h(this);
    L7:
        this.k0.d(r2);
    }

    public void E4(int r12, int r13, int r14) {
        q r1 = this.a;
        if (r1 == null) goto L9;
        androidx.constraintlayout.widget.d r2 = r1.b;
        if (r2 == null) goto L9;
        int r15 = r2.a(this.f, r12, r13, r14);
        if (r15 == (-1)) goto L9;
        r12 = r15;
    L9:
        int r16 = this.f;
        if (r16 != r12) goto L13;
        return;
    L13:
        if (this.d != r12) goto L17;
        R3(0.0f);
        return;
    L17:
        if (this.g != r12) goto L20;
        R3(1.0f);
        return;
    L20:
        this.g = r12;
        if (r16 == (-1)) goto L24;
        w4(r16, r12);
        R3(1.0f);
        this.o = 0.0f;
        z4();
        return;
    L24:
        int r17 = 0;
        this.z = false;
        this.q = 1.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = getNanoTime();
        this.l = getNanoTime();
        this.r = false;
        this.b = null;
        this.m = this.a.m() / 1000.0f;
        this.d = -1;
        this.a.M(-1, this.g);
        this.a.x();
        int r3 = getChildCount();
        this.k.clear();
        int r4 = 0;
    L25:
        if (r4 >= r3) goto L27;
        View r5 = getChildAt(r4);
        this.k.put(r5, new n(r5));
        r4 = r4 + 1;
        goto L25
    L27:
        this.s = true;
        this.m0.d(this.mLayoutWidget, null, this.a.i(r12));
        u4();
        this.m0.a();
        W3();
        int r18 = getWidth();
        int r19 = getHeight();
        int r10 = 0;
    L28:
        if (r10 >= r3) goto L30;
        n r6 = this.k.get(getChildAt(r10));
        this.a.q(r6);
        r6.v(r18, r19, this.m, getNanoTime());
        r10 = r10 + 1;
        goto L28
    L30:
        float r110 = this.a.w();
        if (r110 == 0.0f) goto L37;
        float r111 = Float.MAX_VALUE;
        float r7 = -3.4028235E38f;
        int r8 = 0;
    L33:
        if (r8 >= r3) goto L35;
        n r9 = this.k.get(getChildAt(r8));
        float r11 = r9.j() + r9.i();
        r111 = Math.min(r111, r11);
        r7 = Math.max(r7, r11);
        r8 = r8 + 1;
    L35:
        if (r17 >= r3) goto L37;
        n r20 = this.k.get(getChildAt(r17));
        float r21 = r20.i();
        float r22 = r20.j();
        r20.m = 1.0f / (1.0f - r110);
        r20.l = r110 - ((((r21 + r22) - r111) * r110) / (r7 - r111));
        r17 = r17 + 1;
    L37:
        this.n = 0.0f;
        this.o = 0.0f;
        this.s = true;
        invalidate();
    }

    void R3(float r5) {
        q r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        float r2 = this.o;
        float r3 = this.n;
        if (r2 != r3) goto L8;
    L10:
        float r4 = this.o;
        if (r4 != r5) goto L13;
        return;
    L13:
        this.z = false;
        this.q = r5;
        this.m = r1.m() / 1000.0f;
        setProgress(this.q);
        this.b = this.a.p();
        this.r = false;
        this.l = getNanoTime();
        this.s = true;
        this.n = r4;
        this.o = r4;
        invalidate();
        return;
    L8:
        if (this.r == false) goto L10;
        this.o = r3;
        goto L10
    }

    void X3(boolean r23) {
        if (this.p != (-1)) goto L5;
        this.p = getNanoTime();
    L5:
        float r1 = this.o;
        if (r1 > 0.0f) goto L8;
    L10:
        boolean r6 = true;
        boolean r7 = false;
        if (this.N == false) goto L13;
    L17:
        float r2 = Math.signum(this.q - r1);
        long r8 = getNanoTime();
        Interpolator r5 = this.b;
        if ((r5 instanceof o) == true) goto L20;
        float r10 = (((r8 - this.p) * r2) * 1.0E-9f) / this.m;
        this.c = r10;
    L21:
        float r12 = this.o + r10;
        if (this.r == false) goto L25;
        r12 = this.q;
    L25:
        if (r2 <= 0.0f) goto L29;
        if (r12 < this.q) goto L29;
    L32:
        r12 = this.q;
        this.s = false;
        boolean r14 = true;
    L34:
        this.o = r12;
        this.n = r12;
        this.p = r8;
        if (r5 == null) goto L61;
        if (r14 == true) goto L61;
        if (this.z == false) goto L54;
        float r3 = r5.getInterpolation((r8 - this.l) * 1.0E-9f);
        this.o = r3;
        this.p = r8;
        Interpolator r4 = this.b;
        if ((r4 instanceof o) == false) goto L59;
        float r9 = ((o) r4).a();
        this.c = r9;
        if ((Math.abs(r9) * this.m) > 1.0E-5f) goto L45;
        this.s = false;
    L45:
        if (r9 <= 0.0f) goto L50;
        if (r3 < 1.0f) goto L50;
        this.o = 1.0f;
        this.s = false;
        r3 = 1.0f;
    L50:
        if (r9 >= 0.0f) goto L59;
        if (r3 > 0.0f) goto L59;
        this.o = 0.0f;
        this.s = false;
        r12 = 0.0f;
    L59:
        r12 = r3;
        goto L61
    L54:
        r3 = r5.getInterpolation(r12);
        Interpolator r11 = this.b;
        if ((r11 instanceof o) == false) goto L57;
        float r13 = ((o) r11).a();
    L58:
        this.c = r13;
        goto L59
    L57:
        r13 = ((r11.getInterpolation(r12 + r10) - r3) * r2) / r10;
    L61:
        if (Math.abs(this.c) <= 1.0E-5f) goto L63;
        setState(TransitionState.MOVING);
    L63:
        if (r2 <= 0.0f) goto L67;
        if (r12 < this.q) goto L67;
    L70:
        r12 = this.q;
        this.s = false;
    L72:
        if (r12 < 1.0f) goto L74;
    L75:
        this.s = false;
        setState(TransitionState.FINISHED);
    L76:
        int r15 = getChildCount();
        this.N = false;
        long r16 = getNanoTime();
        this.h0 = r12;
        int r17 = 0;
    L77:
        if (r17 >= r15) goto L82;
        View r18 = getChildAt(r17);
        n r19 = this.k.get(r18);
        if (r19 == null) goto L81;
        this.N = r19.o(r18, r12, r16, this.i0) | this.N;
    L81:
        r17 = r17 + 1;
        goto L77
    L82:
        if (r2 <= 0.0f) goto L86;
        if (r12 < this.q) goto L86;
    L89:
        boolean r20 = true;
    L92:
        if (this.N == true) goto L98;
        if (this.s == true) goto L98;
        if (r20 == false) goto L98;
        setState(TransitionState.FINISHED);
    L98:
        if (this.a0 == false) goto L100;
        requestLayout();
    L100:
        this.N = (!r20) | this.N;
        if (r12 > 0.0f) goto L108;
        int r21 = this.d;
        if (r21 == (-1)) goto L108;
        if (this.f == r21) goto L108;
        this.f = r21;
        this.a.i(r21).c(this);
        setState(TransitionState.FINISHED);
        r7 = true;
    L108:
        if (r12 < 1.0d) goto L113;
        int r22 = this.f;
        int r24 = this.g;
        if (r22 == r24) goto L113;
        this.f = r24;
        this.a.i(r24).c(this);
        setState(TransitionState.FINISHED);
        r7 = true;
    L113:
        if (this.N == false) goto L115;
    L124:
        invalidate();
    L126:
        if (this.N == true) goto L132;
        if (this.s == false) goto L132;
        if (r2 <= 0.0f) goto L132;
        if (r12 != 1.0f) goto L132;
    L135:
        p4();
    L136:
        float r25 = this.o;
        if (r25 < 1.0f) goto L144;
        int r26 = this.f;
        int r27 = this.g;
        if (r26 != r27) goto L142;
    L141:
        r6 = r7;
    L142:
        this.f = r27;
        r7 = r6;
    L148:
        this.n0 |= r7;
        if (r7 == true) goto L151;
    L153:
        this.n = this.o;
        return;
    L151:
        if (this.j0 == true) goto L153;
        requestLayout();
        goto L153
    L144:
        if (r25 > 0.0f) goto L148;
        int r28 = this.f;
        r27 = this.d;
        if (r28 == r27) goto L141;
    L132:
        if (r2 >= 0.0f) goto L136;
        if (r12 != 0.0f) goto L136;
    L115:
        if (this.s == true) goto L124;
        if (r2 <= 0.0f) goto L120;
        if (r12 != 1.0f) goto L120;
    L123:
        setState(TransitionState.FINISHED);
    L120:
        if (r2 >= 0.0f) goto L126;
        if (r12 != 0.0f) goto L126;
    L86:
        if (r2 <= 0.0f) goto L88;
    L90:
        r20 = false;
        goto L92
    L88:
        if (r12 > this.q) goto L90;
    L74:
        if (r12 > 0.0f) goto L76;
    L67:
        if (r2 > 0.0f) goto L72;
        if (r12 > this.q) goto L72;
    L29:
        if (r2 <= 0.0f) goto L31;
    L33:
        r14 = false;
        goto L34
    L31:
        if (r12 > this.q) goto L33;
    L20:
        r10 = 0.0f;
        goto L21
    L13:
        if (this.s == false) goto L136;
        if (r23 == true) goto L17;
        if (this.q == r1) goto L136;
    L8:
        if (r1 >= 1.0f) goto L10;
        this.f = -1;
        goto L10
    }

    protected void c4() {
        if (this.u != null) goto L9;
        ArrayList<i> r1 = this.Q;
        if (r1 != null) goto L7;
    L18:
        t4();
        return;
    L7:
        if (r1.isEmpty() == true) goto L18;
    L9:
        if (this.U != (-1)) goto L18;
        this.U = this.f;
        if (this.q0.isEmpty() == true) goto L13;
        ArrayList<Integer> r2 = this.q0;
        int r3 = r2.get(r2.size() - 1).intValue();
    L14:
        int r4 = this.f;
        if (r3 == r4) goto L18;
        if (r4 == (-1)) goto L18;
        this.q0.add(Integer.valueOf(r4));
        goto L18
    L13:
        r3 = -1;
        goto L14
    }

    public void d4(int r3, boolean r4, float r5) {
        i r1 = this.u;
        if (r1 == null) goto L5;
        r1.d(this, r3, r4, r5);
    L5:
        ArrayList<i> r2 = this.Q;
        if (r2 == null) goto L11;
        Iterator<i> r6 = r2.iterator();
    L9:
        if (r6.hasNext() == false) goto L13;
        r6.next().d(this, r3, r4, r5);
        goto L9
    L13:
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r10) {
        X3(false);
        super.dispatchDraw(r10);
        if (this.a != null) goto L6;
        return;
    L6:
        if ((this.x & 1) != 1) goto L21;
        if (isInEditMode() == true) goto L21;
        this.R++;
        long r3 = getNanoTime();
        long r5 = this.S;
        if (r5 == (-1)) goto L14;
        long r6 = r3 - r5;
        if (r6 <= 200000000) goto L15;
        this.T = ((int) ((this.R / (r6 * 1.0E-9f)) * 100.0f)) / 100.0f;
        this.R = 0;
    L15:
        Paint r1 = new Paint();
        r1.setTextSize(42.0f);
        float r2 = ((int) (getProgress() * 1000.0f)) / 10.0f;
        String r4 = this.T + " fps " + androidx.constraintlayout.motion.widget.a.d(this, this.d) + " -> ";
        StringBuilder r7 = new StringBuilder();
        r7.append(r4);
        r7.append(androidx.constraintlayout.motion.widget.a.d(this, this.g));
        r7.append(" (progress: ");
        r7.append(r2);
        r7.append(" ) state=");
        int r8 = this.f;
        if (r8 != (-1)) goto L18;
        String r9 = "undefined";
    L19:
        r7.append(r9);
        String r11 = r7.toString();
        r1.setColor(-16777216);
        r10.drawText(r11, 11.0f, getHeight() - 29, r1);
        r1.setColor(-7864184);
        r10.drawText(r11, 10.0f, getHeight() - 30, r1);
        goto L21
    L18:
        r9 = androidx.constraintlayout.motion.widget.a.d(this, r8);
    L14:
        this.S = r3;
    L21:
        if (this.x > 1) goto L23;
        return;
    L23:
        if (this.y != null) goto L25;
        this.y = new d(this);
    L25:
        this.y.a(r10, this.k, this.a.m(), this.x);
    }

    void e4(int r3, float r4, float r5, float r6, float[] r7) {
        HashMap<View, n> r1 = this.k;
        View r2 = getViewById(r3);
        n r8 = r1.get(r2);
        if (r8 == null) goto L5;
        r8.g(r4, r5, r6, r7);
        float r9 = r2.getY();
        this.v = r4;
        this.w = r9;
        return;
    L5:
        if (r2 != null) goto L7;
        String r10 = "" + r3;
    L8:
        Log.w("MotionLayout", "WARNING could not find view id " + r10);
        return;
    L7:
        r10 = r2.getContext().getResources().getResourceName(r3);
        goto L8
    }

    public q.b f4(int r2) {
        return this.a.y(r2);
    }

    public int[] getConstraintSetIds() {
        q r1 = this.a;
        if (r1 != null) goto L7;
        return null;
    L7:
        return r1.k();
    }

    public int getCurrentState() {
        return this.f;
    }

    public ArrayList<q.b> getDefinedTransitions() {
        q r1 = this.a;
        if (r1 != null) goto L7;
        return null;
    L7:
        return r1.l();
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.C != null) goto L6;
        this.C = new androidx.constraintlayout.motion.widget.b(this);
    L6:
        return this.C;
    }

    public int getEndState() {
        return this.g;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.o;
    }

    public int getStartState() {
        return this.d;
    }

    public float getTargetPosition() {
        return this.q;
    }

    public Bundle getTransitionState() {
        if (this.k0 != null) goto L5;
        this.k0 = new h(this);
    L5:
        this.k0.c();
        return this.k0.b();
    }

    public long getTransitionTimeMs() {
        q r1 = this.a;
        if (r1 == null) goto L6;
        this.m = r1.m() / 1000.0f;
    L6:
        return (long) (this.m * 1000.0f);
    }

    public float getVelocity() {
        return this.c;
    }

    public void i4(View r9, float r10, float r11, float[] r12, int r13) {
        float r1 = this.c;
        float r2 = this.o;
        if (this.b == null) goto L5;
        float r3 = Math.signum(this.q - r2);
        float r4 = this.b.getInterpolation(this.o + 1.0E-5f);
        float r5 = this.b.getInterpolation(this.o);
        r1 = (r3 * ((r4 - r5) / 1.0E-5f)) / this.m;
        float r6 = r5;
    L6:
        Interpolator r7 = this.b;
        if ((r7 instanceof o) == false) goto L9;
        r1 = ((o) r7).a();
    L9:
        n r8 = this.k.get(r9);
        if ((r13 & 1) != 0) goto L12;
        r8.l(r6, r9.getWidth(), r9.getHeight(), r10, r11, r12);
    L14:
        if (r13 >= 2) goto L17;
        r12[0] = r12[0] * r1;
        r12[1] = r12[1] * r1;
        return;
    L17:
        return;
    L12:
        r8.g(r6, r10, r11, r12);
        goto L14
    L5:
        r6 = r2;
        goto L6
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int r5) {
        if (r5 != 0) goto L12;
        this.a = null;
        return;
    L12:
        this.a = new q(getContext(), this, r5);     // Catch: Exception -> L7
        if (isAttachedToWindow() == false) goto L14;
        this.a.J(this);     // Catch: Exception -> L7
        this.m0.d(this.mLayoutWidget, this.a.i(this.d), this.a.i(this.g));     // Catch: Exception -> L7
        u4();     // Catch: Exception -> L7
        this.a.L(isRtl());     // Catch: Exception -> L7
        return;
    L14:
        return;
    L7:
        e = move-exception;
        throw new IllegalArgumentException("unable to parse MotionScene file", e);
    }

    public boolean n4() {
        return this.j;
    }

    protected f o4() {
        return g.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        q r1 = this.a;
        if (r1 == null) goto L10;
        int r2 = this.f;
        if (r2 == (-1)) goto L10;
        androidx.constraintlayout.widget.b r3 = r1.i(r2);
        this.a.J(this);
        if (r3 == null) goto L9;
        r3.d(this);
    L9:
        this.d = this.f;
    L10:
        p4();
        h r4 = this.k0;
        if (r4 == null) goto L13;
        r4.a();
        return;
    L13:
        q r5 = this.a;
        if (r5 == null) goto L22;
        q.b r6 = r5.c;
        if (r6 != null) goto L18;
        return;
    L18:
        if (r6.w() != 4) goto L24;
        z4();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
        return;
    L24:
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r7) {
        q r1 = this.a;
        if (r1 != null) goto L5;
    L35:
        return false;
    L5:
        if (this.j == false) goto L35;
        q.b r2 = r1.c;
        if (r2 == null) goto L35;
        if (r2.B() == false) goto L35;
        t r3 = r2.A();
        if (r3 == null) goto L35;
        if (r7.getAction() != 0) goto L20;
        RectF r4 = r3.j(this, new RectF());
        if (r4 == null) goto L20;
        if (r4.contains(r7.getX(), r7.getY()) == true) goto L20;
        return false;
    L20:
        int r5 = r3.k();
        if (r5 == (-1)) goto L35;
        View r6 = this.p0;
        if (r6 != null) goto L25;
    L26:
        this.p0 = findViewById(r5);
    L27:
        View r8 = this.p0;
        if (r8 == null) goto L35;
        this.o0.set(r8.getLeft(), this.p0.getTop(), this.p0.getRight(), this.p0.getBottom());
        if (this.o0.contains(r7.getX(), r7.getY()) == false) goto L35;
        if (j4(0.0f, 0.0f, this.p0, r7) == true) goto L35;
        return onTouchEvent(r7);
    L25:
        if (r6.getId() == r5) goto L27;
        goto L26
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        this.j0 = true;
    L17:
        th = move-exception;
        this.j0 = false;
        throw th;
    L4:
        if (this.a != null) goto L8;
        super.onLayout(r4, r5, r6, r7, r8);     // Catch: Throwable -> L17
        this.j0 = false;
        return;
    L8:
        int r9 = r7 - r5;
        int r10 = r8 - r6;
        if (this.G == r9) goto L12;
    L13:
        u4();     // Catch: Throwable -> L17
        X3(true);     // Catch: Throwable -> L17
    L14:
        this.G = r9;     // Catch: Throwable -> L17
        this.H = r10;     // Catch: Throwable -> L17
        this.E = r9;     // Catch: Throwable -> L17
        this.F = r10;     // Catch: Throwable -> L17
        this.j0 = false;
        return;
    L12:
        if (this.H == r10) goto L14;
        goto L13
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        if (this.a != null) goto L6;
        super.onMeasure(r7, r8);
        return;
    L6:
        boolean r1 = false;
        if (this.h == r7) goto L9;
    L12:
        boolean r2 = true;
    L14:
        if (this.n0 == false) goto L17;
        this.n0 = false;
        p4();
        t4();
        r2 = true;
    L17:
        if (this.mDirtyHierarchy == false) goto L19;
        r2 = true;
    L19:
        this.h = r7;
        this.i = r8;
        int r3 = this.a.x();
        int r4 = this.a.n();
        if (r2 == true) goto L24;
        if (this.m0.e(r3, r4) == true) goto L24;
    L26:
        r1 = true;
    L28:
        if (this.a0 == true) goto L30;
        if (r1 == true) goto L30;
    L39:
        Y3();
        return;
    L30:
        int r9 = getPaddingTop() + getPaddingBottom();
        int r5 = this.mLayoutWidget.U() + (getPaddingLeft() + getPaddingRight());
        int r10 = this.mLayoutWidget.y() + r9;
        int r11 = this.f0;
        if (r11 == Integer.MIN_VALUE) goto L33;
        if (r11 == 0) goto L33;
    L34:
        int r12 = this.g0;
        if (r12 == Integer.MIN_VALUE) goto L37;
        if (r12 == 0) goto L37;
    L38:
        setMeasuredDimension(r5, r10);
    L37:
        int r13 = this.c0;
        r10 = (int) (r13 + (this.h0 * (this.e0 - r13)));
        requestLayout();
    L33:
        int r14 = this.b0;
        r5 = (int) (r14 + (this.h0 * (this.d0 - r14)));
        requestLayout();
    L24:
        if (this.d == (-1)) goto L26;
        super.onMeasure(r7, r8);
        this.m0.d(this.mLayoutWidget, this.a.i(r3), this.a.i(r4));
        this.m0.g();
        this.m0.h(r3, r4);
        goto L28
    L9:
        if (this.i != r8) goto L12;
        r2 = false;
        goto L14
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View r1, float r2, float r3, boolean r4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View r1, float r2, float r3) {
        return false;
    }

    @Override // androidx.core.view.q0
    public void onNestedPreScroll(View r10, int r11, int r12, int[] r13, int r14) {
        q r15 = this.a;
        if (r15 == null) goto L55;
        q.b r16 = r15.c;
        if (r16 != null) goto L8;
        return;
    L8:
        if (r16.B() == true) goto L10;
        return;
    L10:
        q.b r17 = this.a.c;
        if (r17 != null) goto L13;
    L21:
        q r1 = this.a;
        if (r1 == null) goto L33;
        if (r1.t() == false) goto L33;
        float r2 = this.n;
        if (r2 == 1.0f) goto L30;
        if (r2 != 0.0f) goto L33;
    L30:
        if (r10.canScrollVertically(-1) == false) goto L33;
        return;
    L33:
        if (r17.A() != null) goto L35;
    L46:
        float r18 = this.n;
        long r3 = getNanoTime();
        float r19 = r11;
        this.f807J = r19;
        float r4 = r12;
        this.K = r4;
        this.M = (float) ((r3 - this.L) * 1.0E-9d);
        this.L = r3;
        this.a.F(r19, r4);
        if (r18 == this.n) goto L49;
        r13[0] = r11;
        r13[1] = r12;
    L49:
        X3(false);
        if (r13[0] == 0) goto L52;
    L53:
        this.I = true;
        return;
    L52:
        if (r13[1] != 0) goto L53;
        return;
    L35:
        if ((this.a.c.A().d() & 1) == 0) goto L46;
        float r110 = this.a.u(r11, r12);
        float r5 = this.o;
        if (r5 > 0.0f) goto L41;
        if (r110 >= 0.0f) goto L41;
    L44:
        r10.setNestedScrollingEnabled(false);
        r10.post(new a(this, r10));
        return;
    L41:
        if (r5 < 1.0f) goto L46;
        if (r110 <= 0.0f) goto L46;
    L13:
        if (r17.B() == false) goto L21;
        t r6 = r17.A();
        if (r6 == null) goto L21;
        int r7 = r6.k();
        if (r7 == (-1)) goto L21;
        if (r10.getId() == r7) goto L21;
        return;
    }

    @Override // androidx.core.view.q0
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5, int r6) {
    }

    @Override // androidx.core.view.r0
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5, int r6, int[] r7) {
        if (this.I == true) goto L6;
        if (r2 != 0) goto L6;
        if (r3 != 0) goto L6;
    L7:
        this.I = false;
        return;
    L6:
        r7[0] = r7[0] + r4;
        r7[1] = r7[1] + r5;
        goto L7
    }

    @Override // androidx.core.view.q0
    public void onNestedScrollAccepted(View r1, View r2, int r3, int r4) {
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r2) {
        q r3 = this.a;
        if (r3 == null) goto L6;
        r3.L(isRtl());
        return;
    }

    @Override // androidx.core.view.q0
    public boolean onStartNestedScroll(View r1, View r2, int r3, int r4) {
        q r5 = this.a;
        if (r5 == null) goto L13;
        q.b r6 = r5.c;
        if (r6 != null) goto L7;
        return false;
    L7:
        if (r6.A() != null) goto L9;
        return false;
    L9:
        if ((this.a.c.A().d() & 2) != 0) goto L17;
        return true;
    L17:
        return false;
    L13:
        return false;
    }

    @Override // androidx.core.view.q0
    public void onStopNestedScroll(View r3, int r4) {
        q r5 = this.a;
        if (r5 != null) goto L5;
        return;
    L5:
        float r6 = this.f807J;
        float r1 = this.M;
        r5.G(r6 / r1, this.K / r1);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        q r1 = this.a;
        if (r1 == null) goto L17;
        if (this.j == false) goto L17;
        if (r1.Q() == false) goto L17;
        q.b r2 = this.a.c;
        if (r2 != null) goto L11;
    L14:
        this.a.H(r3, getCurrentState(), this);
        return true;
    L11:
        if (r2.B() == true) goto L14;
        return super.onTouchEvent(r3);
    L17:
        return super.onTouchEvent(r3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View r2) {
        super.onViewAdded(r2);
        if ((r2 instanceof MotionHelper) == false) goto L20;
        MotionHelper r3 = (MotionHelper) r2;
        if (this.Q != null) goto L7;
        this.Q = new ArrayList();
    L7:
        this.Q.add(r3);
        if (r3.y() == false) goto L14;
        if (this.O != null) goto L12;
        this.O = new ArrayList();
    L12:
        this.O.add(r3);
    L14:
        if (r3.x() == true) goto L16;
        return;
    L16:
        if (this.P != null) goto L18;
        this.P = new ArrayList();
    L18:
        this.P.add(r3);
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View r2) {
        super.onViewRemoved(r2);
        ArrayList<MotionHelper> r1 = this.O;
        if (r1 == null) goto L5;
        r1.remove(r2);
    L5:
        ArrayList<MotionHelper> r3 = this.P;
        if (r3 == null) goto L9;
        r3.remove(r2);
        return;
    }

    void p4() {
        q r1 = this.a;
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.f(this, this.f) == false) goto L9;
        requestLayout();
        return;
    L9:
        int r2 = this.f;
        if (r2 == (-1)) goto L13;
        this.a.e(this, r2);
    L13:
        if (this.a.Q() == false) goto L16;
        this.a.O();
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void parseLayoutDescription(int r1) {
        this.mConstraintLayoutSpec = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.a0 == false) goto L5;
    L13:
        super.requestLayout();
        return;
    L5:
        if (this.f != (-1)) goto L13;
        q r1 = this.a;
        if (r1 == null) goto L13;
        q.b r2 = r1.c;
        if (r2 == null) goto L13;
        if (r2.y() != 0) goto L13;
    }

    public void setDebugMode(int r1) {
        this.x = r1;
        invalidate();
    }

    public void setInteractionEnabled(boolean r1) {
        this.j = r1;
    }

    public void setInterpolatedProgress(float r2) {
        if (this.a == null) goto L8;
        setState(TransitionState.MOVING);
        Interpolator r1 = this.a.p();
        if (r1 == null) goto L8;
        setProgress(r1.getInterpolation(r2));
        return;
    L8:
        setProgress(r2);
    }

    public void setOnHide(float r4) {
        ArrayList<MotionHelper> r1 = this.P;
        if (r1 == null) goto L7;
        int r2 = r1.size();
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L9;
        this.P.get(r3).setProgress(r4);
        r3 = r3 + 1;
        goto L5
    L9:
        return;
    }

    public void setOnShow(float r4) {
        ArrayList<MotionHelper> r1 = this.O;
        if (r1 == null) goto L7;
        int r2 = r1.size();
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L9;
        this.O.get(r3).setProgress(r4);
        r3 = r3 + 1;
        goto L5
    L9:
        return;
    }

    public void setProgress(float r6) {
        if (r6 >= 0.0f) goto L5;
    L6:
        Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
    L8:
        if (isAttachedToWindow() == false) goto L10;
        if (r6 > 0.0f) goto L19;
        this.f = this.d;
        if (this.o != 0.0f) goto L26;
    L17:
        TransitionState r1 = TransitionState.FINISHED;
    L24:
        setState(r1);
    L26:
        if (this.a != null) goto L28;
        return;
    L28:
        this.r = true;
        this.q = r6;
        this.n = r6;
        this.p = -1;
        this.l = -1;
        this.b = null;
        this.s = true;
        invalidate();
        return;
    L19:
        if (r6 < 1.0f) goto L23;
        this.f = this.g;
        if (this.o != 1.0f) goto L26;
    L23:
        this.f = -1;
        r1 = TransitionState.MOVING;
        goto L24
    L10:
        if (this.k0 != null) goto L12;
        this.k0 = new h(this);
    L12:
        this.k0.e(r6);
        return;
    L5:
        if (r6 <= 1.0f) goto L8;
        goto L6
    }

    public void setScene(q r2) {
        this.a = r2;
        r2.L(isRtl());
        u4();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int r2, int r3, int r4) {
        setState(TransitionState.SETUP);
        this.f = r2;
        this.d = -1;
        this.g = -1;
        androidx.constraintlayout.widget.a r1 = this.mConstraintLayoutSpec;
        if (r1 == null) goto L5;
        r1.d(r2, r3, r4);
        return;
    L5:
        q r5 = this.a;
        if (r5 == null) goto L10;
        r5.i(r2).d(this);
        return;
    }

    void setState(TransitionState r5) {
        TransitionState r1 = TransitionState.FINISHED;
        if (r5 == r1) goto L5;
    L7:
        TransitionState r2 = this.l0;
        this.l0 = r5;
        TransitionState r3 = TransitionState.MOVING;
        if (r2 != r3) goto L11;
        if (r5 != r3) goto L11;
        a4();
    L11:
        int r4 = b.a[r2.ordinal()];
        if (r4 != 1) goto L14;
    L20:
        if (r5 != r3) goto L22;
        a4();
    L22:
        if (r5 != r1) goto L26;
    L19:
        c4();
        return;
    L26:
        return;
    L14:
        if (r4 == 2) goto L20;
        if (r4 != 3) goto L27;
        if (r5 == r1) goto L19;
        return;
    L27:
        return;
    L5:
        if (this.f != (-1)) goto L7;
    }

    public void setTransition(int r7) {
        if (this.a == null) goto L26;
        q.b r8 = f4(r7);
        this.d = r8.z();
        this.g = r8.x();
        if (isAttachedToWindow() == false) goto L7;
        float r1 = Float.NaN;
        int r2 = this.f;
        float r3 = 0.0f;
        if (r2 != this.d) goto L15;
        r1 = 0.0f;
    L17:
        this.a.N(r8);
        this.m0.d(this.mLayoutWidget, this.a.i(this.d), this.a.i(this.g));
        u4();
        if (Float.isNaN(r1) == true) goto L21;
        r3 = r1;
    L21:
        this.o = r3;
        if (Float.isNaN(r1) == false) goto L24;
        A4();
        return;
    L24:
        setProgress(r1);
        return;
    L15:
        if (r2 != this.g) goto L17;
        r1 = 1.0f;
        goto L17
    L7:
        if (this.k0 != null) goto L9;
        this.k0 = new h(this);
    L9:
        this.k0.f(this.d);
        this.k0.d(this.g);
        return;
    }

    protected void setTransition(q.b r5) {
        this.a.N(r5);
        setState(TransitionState.SETUP);
        if (this.f != this.a.n()) goto L5;
        float r1 = 1.0f;
    L6:
        this.o = r1;
        this.n = r1;
        this.q = r1;
        if (r5.C(1) == false) goto L9;
        long r2 = -1;
    L10:
        this.p = r2;
        int r6 = this.a.x();
        int r3 = this.a.n();
        if (r6 == this.d) goto L13;
    L15:
        this.d = r6;
        this.g = r3;
        this.a.M(r6, r3);
        this.m0.d(this.mLayoutWidget, this.a.i(this.d), this.a.i(this.g));
        this.m0.h(this.d, this.g);
        this.m0.g();
        u4();
        return;
    L13:
        if (r3 != this.g) goto L15;
        return;
    L9:
        r2 = getNanoTime();
        goto L10
    L5:
        r1 = 0.0f;
        goto L6
    }

    public void setTransitionDuration(int r2) {
        q r1 = this.a;
        if (r1 != null) goto L6;
        Log.e("MotionLayout", "MotionScene not defined");
        return;
    L6:
        r1.K(r2);
    }

    public void setTransitionListener(i r1) {
        this.u = r1;
    }

    public void setTransitionState(Bundle r2) {
        if (this.k0 != null) goto L5;
        this.k0 = new h(this);
    L5:
        this.k0.g(r2);
        if (isAttachedToWindow() == false) goto L9;
        this.k0.a();
        return;
    }

    @Override // android.view.View
    public String toString() {
        Context r1 = getContext();
        return androidx.constraintlayout.motion.widget.a.b(r1, this.d) + "->" + androidx.constraintlayout.motion.widget.a.b(r1, this.g) + " (pos:" + this.o + " Dpos/Dt:" + this.c;
    }

    public void u4() {
        this.m0.g();
        invalidate();
    }

    public void v4(float r2, float r3) {
        if (isAttachedToWindow() == false) goto L5;
        setProgress(r2);
        setState(TransitionState.MOVING);
        this.c = r3;
        R3(1.0f);
        return;
    L5:
        if (this.k0 != null) goto L7;
        this.k0 = new h(this);
    L7:
        this.k0.e(r2);
        this.k0.h(r3);
    }

    public void w4(int r4, int r5) {
        if (isAttachedToWindow() == false) goto L5;
        q r1 = this.a;
        if (r1 == null) goto L13;
        this.d = r4;
        this.g = r5;
        r1.M(r4, r5);
        this.m0.d(this.mLayoutWidget, this.a.i(r4), this.a.i(r5));
        u4();
        this.o = 0.0f;
        A4();
        return;
    L13:
        return;
    L5:
        if (this.k0 != null) goto L7;
        this.k0 = new h(this);
    L7:
        this.k0.f(r4);
        this.k0.d(r5);
    }

    public void y4(int r11, float r12, float r13) {
        if (this.a != null) goto L6;
        return;
    L6:
        if (this.o != r12) goto L8;
        return;
    L8:
        this.z = true;
        this.l = getNanoTime();
        float r7 = this.a.m() / 1000.0f;
        this.m = r7;
        this.q = r12;
        this.s = true;
        if (r11 == 0) goto L24;
        if (r11 == 1) goto L24;
        if (r11 == 2) goto L24;
        if (r11 != 4) goto L15;
    L22:
        this.B.b(r13, this.o, this.a.r());
        Interpolator r14 = this.B;
    L23:
        this.b = r14;
    L29:
        this.r = false;
        this.l = getNanoTime();
        invalidate();
        return;
    L15:
        if (r11 != 5) goto L29;
        if (G4(r13, this.o, this.a.r()) == true) goto L22;
        this.A.c(this.o, r12, r13, this.m, this.a.r(), this.a.s());
        this.c = 0.0f;
    L21:
        int r15 = this.f;
        this.q = r12;
        this.f = r15;
        r14 = this.A;
    L24:
        if (r11 != 1) goto L26;
        r12 = 0.0f;
    L28:
        this.A.c(this.o, r12, r13, r7, this.a.r(), this.a.s());
        goto L21
    L26:
        if (r11 != 2) goto L28;
        r12 = 1.0f;
        goto L28
    }

    public void z4() {
        R3(1.0f);
    }
}
