package com.yy.hiyo.channel.cbase.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.m;
import androidx.core.os.n;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.j;
import androidx.core.view.accessibility.l;
import androidx.core.view.d1;
import androidx.core.view.n0;
import androidx.core.view.y2;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
public class VerticalSlidingLayout extends ViewGroup {
    private static final int[] q0 = null;
    private static final Comparator<d> r0 = null;
    private static final Interpolator s0 = null;
    private static final h t0 = null;
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private float G;
    private int H;
    private VelocityTracker I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f931J;
    private int K;
    private int L;
    private int M;
    private boolean N;
    private androidx.core.widget.h O;
    private androidx.core.widget.h P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private int T;
    private ViewPager.OnPageChangeListener U;
    private ViewPager.OnPageChangeListener V;
    private f W;
    private int a;
    private ViewPager.PageTransformer a0;
    private final ArrayList<d> b;
    private int b0;
    private final d c;
    private Method c0;
    private final Rect d;
    private int d0;
    private ArrayList<View> e0;
    private PagerAdapter f;
    private boolean f0;
    private int g;
    private boolean g0;
    private int h;
    private Pair<Boolean, Boolean> h0;
    private Parcelable i;
    private float i0;
    private ClassLoader j;
    private float j0;
    private Scroller k;
    private float k0;
    private g l;
    private float l0;
    private int m;
    private float m0;
    private Drawable n;
    private float n0;
    private int o;
    private final Runnable o0;
    private int p;
    private int p0;
    private float q;
    private float r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;
    private boolean y;
    private boolean z;

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public boolean a;
        public int b;
        float c;
        boolean d;
        int e;
        int f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context r2, AttributeSet r3) {
            super(r2, r3);
            TypedArray r4 = r2.obtainStyledAttributes(r3, VerticalSlidingLayout.d());
            this.b = r4.getInteger(0, 48);
            r4.recycle();
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        Parcelable adapterState;
        ClassLoader loader;
        int position;

        class a implements n<SavedState> {
            a() {
            }

            public SavedState a(Parcel r2, ClassLoader r3) {
                return new SavedState(r2, r3);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // androidx.core.os.n
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1, ClassLoader r2) {
                return a(r1, r2);
            }

            @Override // androidx.core.os.n
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = m.a(new a());
        }

        SavedState(Parcel r2, ClassLoader r3) {
            super(r2);
            if (r3 != null) goto L5;
            r3 = getClass().getClassLoader();
        L5:
            this.position = r2.readInt();
            this.adapterState = r2.readParcelable(r3);
            this.loader = r3;
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.position + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            super.writeToParcel(r2, r3);
            r2.writeInt(this.position);
            r2.writeParcelable(this.adapterState, r3);
        }
    }

    class a implements Comparator<d> {
        a() {
        }

        public int a(d r1, d r2) {
            return r1.b - r2.b;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(d r1, d r2) {
            return a(r1, r2);
        }
    }

    class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r3) {
            float r4 = r3 - 1.0f;
            return ((((r4 * r4) * r4) * r4) * r4) + 1.0f;
        }
    }

    class c implements Runnable {
        final /* synthetic */ VerticalSlidingLayout a;

        c(VerticalSlidingLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalSlidingLayout.a(this.a, 0);
            this.a.I();
        }
    }

    static class d {
        Object a;
        int b;
        boolean c;
        float d;
        float e;

        d() {
        }
    }

    class e extends androidx.core.view.a {
        final /* synthetic */ VerticalSlidingLayout a;

        e(VerticalSlidingLayout r1) {
            this.a = r1;
        }

        private boolean canScroll() {
            if (VerticalSlidingLayout.b(this.a) != null) goto L5;
        L7:
            return false;
        L5:
            if (VerticalSlidingLayout.b(this.a).getCount() <= 1) goto L7;
            return true;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View r2, AccessibilityEvent r3) {
            super.onInitializeAccessibilityEvent(r2, r3);
            r3.setClassName(ViewPager.class.getName());
            l r4 = l.a();
            r4.f(canScroll());
            if (r3.getEventType() == 4096) goto L5;
            return;
        L5:
            if (VerticalSlidingLayout.b(this.a) == null) goto L9;
            r4.c(VerticalSlidingLayout.b(this.a).getCount());
            r4.b(VerticalSlidingLayout.c(this.a));
            r4.h(VerticalSlidingLayout.c(this.a));
            return;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View r2, j r3) {
            super.onInitializeAccessibilityNodeInfo(r2, r3);
            r3.d0(ViewPager.class.getName());
            r3.z0(canScroll());
            if (this.a.x(1) == false) goto L6;
            r3.a(4096);
        L6:
            if (this.a.x(-1) == false) goto L9;
            r3.a(Segment.SIZE);
            return;
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View r2, int r3, Bundle r4) {
            if (super.performAccessibilityAction(r2, r3, r4) == false) goto L6;
            return true;
        L6:
            if (r3 == 4096) goto L17;
            if (r3 == 8192) goto L11;
            return false;
        L11:
            if (this.a.x(-1) == false) goto L15;
            VerticalSlidingLayout r5 = this.a;
            int r6 = VerticalSlidingLayout.c(r5) - 1;
        L13:
            r5.setCurrentItem(r6);
            return true;
        L15:
            return false;
        L17:
            if (this.a.x(1) == false) goto L19;
            r5 = this.a;
            r6 = VerticalSlidingLayout.c(r5) + 1;
            goto L13
        L19:
            return false;
        }
    }

    interface f {
        void a(PagerAdapter r1, PagerAdapter r2);
    }

    private class g extends DataSetObserver {
        final /* synthetic */ VerticalSlidingLayout a;

        private g(VerticalSlidingLayout r1) {
            this.a = r1;
        }

        /* synthetic */ g(VerticalSlidingLayout r1, a r2) {
            this(r1);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            this.a.j();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            this.a.j();
        }
    }

    static class h implements Comparator<View> {
        h() {
        }

        public int a(View r3, View r4) {
            LayoutParams r5 = (LayoutParams) r3.getLayoutParams();
            LayoutParams r6 = (LayoutParams) r4.getLayoutParams();
            boolean r0 = r5.a;
            if (r0 == r6.a) goto L9;
            if (r0 == false) goto L6;
            return 1;
        L6:
            return -1;
        L9:
            return r5.e - r6.e;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(View r1, View r2) {
            return a(r1, r2);
        }
    }

    static {
        q0 = new int[]{R.attr.layout_gravity};
        r0 = new a();
        s0 = new b();
        t0 = new h();
    }

    public VerticalSlidingLayout(Context r3) {
        super(r3);
        this.b = new ArrayList();
        this.c = new d();
        this.d = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.x = 1;
        this.H = -1;
        this.Q = true;
        this.R = false;
        this.f0 = true;
        this.g0 = false;
        Boolean r1 = Boolean.FALSE;
        this.h0 = new Pair(r1, r1);
        this.i0 = 0.0f;
        this.j0 = 0.0f;
        this.k0 = 0.0f;
        this.l0 = 0.0f;
        this.m0 = 0.0f;
        this.n0 = 0.0f;
        this.o0 = new c(this);
        this.p0 = 0;
        w();
    }

    public VerticalSlidingLayout(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.b = new ArrayList();
        this.c = new d();
        this.d = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.x = 1;
        this.H = -1;
        this.Q = true;
        this.R = false;
        this.f0 = true;
        this.g0 = false;
        Boolean r1 = Boolean.FALSE;
        this.h0 = new Pair(r1, r1);
        this.i0 = 0.0f;
        this.j0 = 0.0f;
        this.k0 = 0.0f;
        this.l0 = 0.0f;
        this.m0 = 0.0f;
        this.n0 = 0.0f;
        this.o0 = new c(this);
        this.p0 = 0;
        w();
    }

    private void C(MotionEvent r4) {
        int r1 = n0.b(r4);
        if (n0.d(r4, r1) != this.H) goto L11;
        if (r1 != 0) goto L6;
        int r2 = 1;
    L7:
        this.E = n0.f(r4, r2);
        this.H = n0.d(r4, r2);
        VelocityTracker r5 = this.I;
        if (r5 == null) goto L12;
        r5.clear();
        return;
    L12:
        return;
    L6:
        r2 = 0;
        goto L7
    }

    private boolean E(int r8) {
        if (this.b.size() != 0) goto L9;
        this.S = false;
        B(0, 0.0f, 0);
        if (this.S == false) goto L8;
        return false;
    L8:
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    L9:
        d r1 = u();
        int r3 = getClientHeight();
        int r4 = this.m;
        int r5 = r3 + r4;
        float r6 = r3;
        int r7 = r1.b;
        float r9 = ((r8 / r6) - r1.e) / (r1.d + (r4 / r6));
        this.S = false;
        B(r7, r9, (int) (r5 * r9));
        if (this.S == false) goto L14;
        return true;
    L14:
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean G(float r10) {
        float r1 = this.E - r10;
        this.E = r10;
        float r11 = getScrollY() + r1;
        float r2 = getClientHeight();
        float r3 = this.q * r2;
        float r4 = this.r * r2;
        boolean r5 = false;
        d r6 = this.b.get(0);
        ArrayList<d> r7 = this.b;
        boolean r8 = true;
        d r9 = r7.get(r7.size() - 1);
        if (r6.b == 0) goto L5;
        r3 = r6.e * r2;
        boolean r12 = false;
    L7:
        if (r9.b == (this.f.getCount() - 1)) goto L10;
        r4 = r9.e * r2;
        r8 = false;
    L10:
        if (r11 >= r3) goto L15;
        if (r12 == false) goto L13;
        r5 = this.O.h(Math.abs(r3 - r11) / r2);
    L13:
        r11 = r3;
    L19:
        int r13 = (int) r11;
        this.D += r11 - r13;
        scrollTo(getScrollX(), r13);
        E(r13);
        return r5;
    L15:
        if (r11 <= r4) goto L19;
        if (r8 == false) goto L18;
        r5 = this.P.h(Math.abs(r11 - r4) / r2);
    L18:
        r11 = r4;
        goto L19
    L5:
        r12 = true;
        goto L7
    }

    private boolean H(float r1, float r2) {
        return G(r2);
    }

    private void K(int r7, int r8, int r9, int r10) {
        if (r8 > 0) goto L4;
    L8:
        d r11 = v(this.g);
        if (r11 == null) goto L11;
        float r12 = Math.min(r11.e, this.r);
    L12:
        int r13 = (int) (r12 * ((r7 - getPaddingTop()) - getPaddingBottom()));
        if (r13 == getScrollY()) goto L18;
        i(false);
        scrollTo(getScrollX(), r13);
        return;
    L18:
        return;
    L11:
        r12 = 0.0f;
        goto L12
    L4:
        if (this.b.isEmpty() == true) goto L8;
        int r2 = (int) ((getScrollY() / (((r8 - getPaddingTop()) - getPaddingBottom()) + r10)) * (((r7 - getPaddingTop()) - getPaddingBottom()) + r9));
        scrollTo(getScrollX(), r2);
        if (this.k.isFinished() == true) goto L16;
        this.k.startScroll(0, r2, 0, (int) (v(this.g).e * r7), this.k.getDuration() - this.k.timePassed());
        return;
    }

    private void L() {
        int r1 = 0;
    L4:
        if (r1 >= getChildCount()) goto L9;
        if (((LayoutParams) getChildAt(r1).getLayoutParams()).a == true) goto L8;
        removeViewAt(r1);
        r1 = r1 - 1;
    L8:
        r1 = r1 + 1;
        goto L4
    }

    private void M(boolean r2) {
        ViewParent r1 = getParent();
        if (r1 == null) goto L6;
        r1.requestDisallowInterceptTouchEvent(r2);
        return;
    }

    private void N(int r6, boolean r7, int r8, boolean r9) {
        d r1 = v(r6);
        if (r1 == null) goto L5;
        int r2 = (int) (getClientHeight() * Math.max(this.q, Math.min(r1.e, this.r)));
    L6:
        if (r7 == false) goto L16;
        T(0, r2, r8);
        if (r9 == false) goto L12;
        ViewPager.OnPageChangeListener r10 = this.U;
        if (r10 == null) goto L12;
        r10.onPageSelected(r6);
    L12:
        if (r9 == false) goto L26;
        ViewPager.OnPageChangeListener r11 = this.V;
        if (r11 == null) goto L27;
        r11.onPageSelected(r6);
        return;
    L27:
        return;
    L26:
        return;
    L16:
        if (r9 == false) goto L20;
        ViewPager.OnPageChangeListener r12 = this.U;
        if (r12 == null) goto L20;
        r12.onPageSelected(r6);
    L20:
        if (r9 == false) goto L24;
        ViewPager.OnPageChangeListener r13 = this.V;
        if (r13 == null) goto L24;
        r13.onPageSelected(r6);
    L24:
        i(false);
        scrollTo(0, r2);
        E(r2);
        return;
    L5:
        r2 = 0;
        goto L6
    }

    private void U() {
        if (this.d0 == 0) goto L14;
        ArrayList<View> r1 = this.e0;
        if (r1 != null) goto L7;
        this.e0 = new ArrayList();
    L8:
        int r2 = getChildCount();
        int r3 = 0;
    L9:
        if (r3 >= r2) goto L11;
        View r4 = getChildAt(r3);
        this.e0.add(r4);
        r3 = r3 + 1;
        goto L9
    L11:
        Collections.sort(this.e0, t0);
        return;
    L7:
        r1.clear();
        goto L8
    }

    static /* synthetic */ void a(VerticalSlidingLayout r1, int r2) {
        r1.setScrollState(r2);
    }

    static /* synthetic */ PagerAdapter b(VerticalSlidingLayout r1) {
        return r1.f;
    }

    static /* synthetic */ int c(VerticalSlidingLayout r1) {
        return r1.g;
    }

    static /* synthetic */ int[] d() {
        return q0;
    }

    private void g(d r11, int r12, d r13) {
        int r1 = this.f.getCount();
        int r2 = getClientHeight();
        if (r2 <= 0) goto L5;
        float r3 = this.m / r2;
    L7:
        if (r13 == null) goto L37;
        int r4 = r13.b;
        int r5 = r11.b;
        if (r4 >= r5) goto L24;
        float r6 = (r13.e + r13.d) + r3;
        int r7 = r4 + 1;
        int r14 = 0;
    L12:
        if (r7 > r11.b) goto L37;
        if (r14 >= this.b.size()) goto L37;
    L15:
        d r8 = this.b.get(r14);
        if (r7 <= r8.b) goto L21;
        if (r14 >= (this.b.size() - 1)) goto L21;
        r14 = r14 + 1;
    L21:
        if (r7 >= r8.b) goto L23;
        r6 = r6 + (this.f.getPageWidth(r7) + r3);
        r7 = r7 + 1;
        goto L21
    L23:
        r8.e = r6;
        r6 = r6 + (r8.d + r3);
        r7 = r7 + 1;
        goto L12
    L24:
        if (r4 <= r5) goto L37;
        int r9 = this.b.size() - 1;
        float r15 = r13.e;
    L26:
        r4 = r4 - 1;
        if (r4 < r11.b) goto L37;
        if (r9 < 0) goto L37;
    L29:
        d r10 = this.b.get(r9);
        if (r4 >= r10.b) goto L34;
        if (r9 <= 0) goto L34;
        r9 = r9 - 1;
    L34:
        if (r4 <= r10.b) goto L36;
        r15 = r15 - (this.f.getPageWidth(r4) + r3);
        r4 = r4 - 1;
        goto L34
    L36:
        r15 = r15 - (r10.d + r3);
        r10.e = r15;
    L37:
        int r16 = this.b.size();
        float r17 = r11.e;
        int r18 = r11.b;
        int r19 = r18 - 1;
        if (r18 != 0) goto L40;
        float r20 = r17;
    L41:
        this.q = r20;
        int r21 = r1 - 1;
        if (r18 != r21) goto L44;
        float r22 = (r11.d + r17) - 1.0f;
    L45:
        this.r = r22;
        int r23 = r12 - 1;
    L46:
        if (r23 < 0) goto L55;
        d r24 = this.b.get(r23);
    L48:
        int r25 = r24.b;
        if (r19 <= r25) goto L51;
        r17 = r17 - (this.f.getPageWidth(r19) + r3);
        r19 = r19 - 1;
        goto L48
    L51:
        r17 = r17 - (r24.d + r3);
        r24.e = r17;
        if (r25 != 0) goto L54;
        this.q = r17;
    L54:
        r23 = r23 - 1;
        r19 = r19 - 1;
        goto L46
    L55:
        float r26 = (r11.e + r11.d) + r3;
        int r110 = r11.b + 1;
        int r111 = r12 + 1;
    L56:
        if (r111 >= r16) goto L64;
        d r27 = this.b.get(r111);
    L58:
        int r28 = r27.b;
        if (r110 >= r28) goto L61;
        r26 = r26 + (this.f.getPageWidth(r110) + r3);
        r110 = r110 + 1;
        goto L58
    L61:
        if (r28 != r21) goto L63;
        this.r = (r27.d + r26) - 1.0f;
    L63:
        r27.e = r26;
        r26 = r26 + (r27.d + r3);
        r111 = r111 + 1;
        r110 = r110 + 1;
        goto L56
    L64:
        this.R = false;
        return;
    L44:
        r22 = Float.MAX_VALUE;
        goto L45
    L40:
        r20 = -3.4028235E38f;
        goto L41
    L5:
        r3 = 0.0f;
        goto L7
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private void i(boolean r8) {
        if (this.p0 != 2) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L11;
        setScrollingCacheEnabled(false);
        this.k.abortAnimation();
        int r3 = getScrollX();
        int r4 = getScrollY();
        int r5 = this.k.getCurrX();
        int r6 = this.k.getCurrY();
        if (r3 != r5) goto L10;
        if (r4 == r6) goto L11;
    L10:
        scrollTo(r5, r6);
    L11:
        this.w = false;
        int r7 = 0;
    L13:
        if (r7 >= this.b.size()) goto L18;
        d r9 = this.b.get(r7);
        if (r9.c == false) goto L17;
        r9.c = false;
        r1 = true;
    L17:
        r7 = r7 + 1;
        goto L13
    L18:
        if (r1 == false) goto L26;
        if (r8 == false) goto L21;
        ViewCompat.p0(this, this.o0);
        return;
    L21:
        this.o0.run();
        return;
    L26:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private int k(int r2, float r3, int r4, int r5) {
        if (Math.abs(r5) <= this.L) goto L10;
        if (Math.abs(r4) <= this.f931J) goto L10;
        if (r4 > 0) goto L15;
        r2 = r2 + 1;
    L15:
        if (this.b.size() <= 0) goto L18;
        d r6 = this.b.get(0);
        ArrayList<d> r7 = this.b;
        return Math.max(r6.b, Math.min(r2, r7.get(r7.size() - 1).b));
    L18:
        return r2;
    L10:
        if (r2 < this.g) goto L12;
        float r8 = 0.8f;
    L13:
        r2 = (int) ((r2 + r3) + r8);
        goto L15
    L12:
        r8 = 0.2f;
        goto L13
    }

    private void m(boolean r7) {
        int r1 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        if (r7 == false) goto L6;
        int r3 = this.b0;
    L7:
        getChildAt(r2).setLayerType(r3, null);
        r2 = r2 + 1;
        goto L3
    L6:
        r3 = 0;
        goto L7
    }

    private void n() {
        this.y = false;
        this.z = false;
        VelocityTracker r1 = this.I;
        if (r1 == null) goto L6;
        r1.recycle();
        this.I = null;
    L6:
        if (((Boolean) this.h0.first).booleanValue() == false) goto L9;
        this.g0 = ((Boolean) this.h0.second).booleanValue();
        this.h0 = new Pair(Boolean.FALSE, Boolean.valueOf(this.g0));
        return;
    }

    private Rect p(Rect r3, View r4) {
        if (r3 != null) goto L4;
        r3 = new Rect();
    L4:
        if (r4 != null) goto L7;
        r3.set(0, 0, 0, 0);
        return r3;
    L7:
        r3.left = r4.getLeft();
        r3.right = r4.getRight();
        r3.top = r4.getTop();
        int r1 = r4.getBottom();
    L8:
        r3.bottom = r1;
        ViewParent r5 = r4.getParent();
        if ((r5 instanceof ViewGroup) == false) goto L12;
        if (r5 == this) goto L12;
        r4 = (ViewGroup) r5;
        r3.left += r4.getLeft();
        r3.right += r4.getRight();
        r3.top += r4.getTop();
        r1 = r3.bottom + r4.getBottom();
    L12:
        return r3;
    }

    private boolean q(MotionEvent r16) {
        int r1 = r16.getAction() & 255;
        if (r1 != 3) goto L5;
    L64:
        this.y = false;
        this.z = false;
        this.H = -1;
        VelocityTracker r2 = this.I;
        if (r2 == null) goto L67;
        r2.recycle();
        this.I = null;
    L67:
        return false;
    L5:
        if (r1 == 1) goto L64;
        if (r1 != 0) goto L9;
    L14:
        if (r1 != 0) goto L19;
        if (z(r16) == false) goto L19;
        return false;
    L19:
        if (r1 == 0) goto L53;
        if (r1 != 2) goto L22;
        int r3 = this.H;
        if (r3 == (-1)) goto L60;
        int r4 = n0.a(r16, r3);
        float r10 = n0.f(r16, r4);
        float r5 = r10 - this.E;
        float r11 = Math.abs(r5);
        float r12 = n0.e(r16, r4);
        float r13 = Math.abs(r12 - this.F);
        if (r5 != 0.0f) goto L31;
    L36:
        int r6 = this.C;
        if (r11 <= r6) goto L46;
        if ((r11 * 0.5f) <= r13) goto L46;
        this.y = true;
        M(true);
        setScrollState(1);
        float r7 = this.G;
        float r8 = this.C;
        if (r5 <= 0.0f) goto L43;
        float r9 = r7 + r8;
    L44:
        this.E = r9;
        this.D = r12;
        setScrollingCacheEnabled(true);
    L49:
        if (this.y == false) goto L60;
        if (H(r12, r10) == false) goto L60;
        ViewCompat.o0(this);
        goto L60
    L43:
        r9 = r7 - r8;
    L46:
        if (r13 <= r6) goto L49;
        this.z = true;
        goto L49
    L31:
        if (y(this.E, r5) == true) goto L36;
        if (h(this, false, (int) r5, (int) r12, (int) r10) == false) goto L36;
        this.D = r12;
        this.E = r10;
        this.z = true;
        return false;
    L60:
        if (this.I != null) goto L62;
        this.I = VelocityTracker.obtain();
    L62:
        this.I.addMovement(r16);
        return this.y;
    L22:
        if (r1 != 6) goto L60;
        C(r16);
        goto L60
    L53:
        float r14 = r16.getX();
        this.F = r14;
        this.D = r14;
        float r15 = r16.getY();
        this.G = r15;
        this.E = r15;
        this.H = n0.d(r16, 0);
        this.z = false;
        this.m0 = r16.getX();
        this.n0 = r16.getY();
        this.k.computeScrollOffset();
        if (this.p0 == 2) goto L56;
    L58:
        i(false);
        this.y = false;
        goto L60
    L56:
        if (Math.abs(this.k.getFinalY() - this.k.getCurrY()) <= this.M) goto L58;
        this.k.abortAnimation();
        this.w = false;
        I();
        this.y = true;
        M(true);
        setScrollState(1);
        goto L60
    L9:
        if (this.y == false) goto L12;
        return true;
    L12:
        if (this.z == false) goto L14;
        return false;
    }

    private boolean r(MotionEvent r8) {
        if (this.N == false) goto L5;
        return true;
    L5:
        boolean r2 = false;
        if (r8.getAction() == 0) goto L8;
    L10:
        PagerAdapter r1 = this.f;
        if (r1 != null) goto L13;
    L60:
        return false;
    L13:
        if (r1.getCount() == 0) goto L60;
        if (this.I != null) goto L18;
        this.I = VelocityTracker.obtain();
    L18:
        this.I.addMovement(r8);
        int r3 = r8.getAction() & 255;
        if (r3 != 0) goto L21;
        this.k.abortAnimation();
        this.w = false;
        I();
        float r4 = r8.getX();
        this.F = r4;
        this.D = r4;
        float r5 = r8.getY();
        this.G = r5;
        this.E = r5;
        this.H = n0.d(r8, 0);
        this.m0 = this.D;
        this.n0 = this.E;
    L57:
        if (r2 == false) goto L59;
        ViewCompat.o0(this);
    L59:
        return true;
    L21:
        if (r3 == 1) goto L53;
        if (r3 == 2) goto L37;
        if (r3 == 3) goto L34;
        if (r3 != 5) goto L29;
        int r6 = n0.b(r8);
        this.E = n0.f(r8, r6);
        this.H = n0.d(r8, r6);
        goto L57
    L29:
        if (r3 != 6) goto L57;
        C(r8);
        this.E = n0.f(r8, n0.a(r8, this.H));
        goto L57
    L34:
        if (this.y == false) goto L57;
        N(this.g, true, 0, false);
    L55:
        this.H = -1;
        n();
        r2 = this.O.j() | this.P.j();
        goto L57
    L37:
        if (this.y == true) goto L50;
        int r7 = n0.a(r8, this.H);
        float r9 = n0.f(r8, r7);
        float r10 = Math.abs(r9 - this.E);
        float r11 = n0.e(r8, r7);
        float r12 = Math.abs(r11 - this.D);
        if (r10 <= this.C) goto L50;
        if (r10 <= r12) goto L50;
        this.y = true;
        M(true);
        float r13 = this.G;
        if ((r9 - r13) <= 0.0f) goto L45;
        float r14 = r13 + this.C;
    L46:
        this.E = r14;
        this.D = r11;
        setScrollState(1);
        setScrollingCacheEnabled(true);
        ViewParent r15 = getParent();
        if (r15 == null) goto L50;
        r15.requestDisallowInterceptTouchEvent(true);
        goto L50
    L45:
        r14 = r13 - this.C;
    L50:
        if (this.y == false) goto L57;
        int r16 = n0.a(r8, this.H);
        r2 = false | H(n0.e(r8, r16), n0.f(r8, r16));
        goto L57
    L53:
        if (this.y == false) goto L57;
        VelocityTracker r17 = this.I;
        r17.computeCurrentVelocity(1000, this.K);
        int r18 = (int) d1.a(r17, this.H);
        this.w = true;
        int r19 = getClientHeight();
        int r20 = getScrollY();
        d r21 = u();
        Q(k(r21.b, ((r20 / r19) - r21.e) / r21.d, r18, (int) (n0.f(r8, n0.a(r8, this.H)) - this.G)), true, true, r18);
        goto L55
    L8:
        if (r8.getEdgeFlags() == 0) goto L10;
        return false;
    }

    private void setScrollState(int r2) {
        if (this.p0 != r2) goto L5;
        return;
    L5:
        this.p0 = r2;
        if (this.a0 == null) goto L11;
        if (r2 == 0) goto L9;
        boolean r1 = true;
    L10:
        m(r1);
        goto L11
    L9:
        r1 = false;
    L11:
        ViewPager.OnPageChangeListener r3 = this.U;
        if (r3 == null) goto L15;
        r3.onPageScrollStateChanged(r2);
        return;
    }

    private void setScrollingCacheEnabled(boolean r2) {
        if (this.v == r2) goto L6;
        this.v = r2;
        return;
    }

    private d u() {
        int r1 = getClientHeight();
        float r2 = 0.0f;
        if (r1 <= 0) goto L5;
        float r3 = getScrollY() / r1;
    L6:
        if (r1 <= 0) goto L8;
        float r4 = this.m / r1;
    L9:
        d r5 = null;
        float r6 = 0.0f;
        int r7 = -1;
        int r8 = 0;
        boolean r9 = true;
    L11:
        if (r8 >= this.b.size()) goto L30;
        d r10 = this.b.get(r8);
        if (r9 == true) goto L17;
        int r11 = r7 + 1;
        if (r10.b == r11) goto L17;
        r10 = this.c;
        r10.e = (r2 + r6) + r4;
        r10.b = r11;
        r10.d = this.f.getPageWidth(r11);
        r8 = r8 - 1;
    L17:
        r2 = r10.e;
        float r12 = (r10.d + r2) + r4;
        if (r9 == true) goto L24;
        if (r3 >= r2) goto L24;
        return r5;
    L24:
        if (r3 < r12) goto L29;
        if (r8 == (this.b.size() - 1)) goto L29;
        r7 = r10.b;
        r6 = r10.d;
        r8 = r8 + 1;
        r5 = r10;
        r9 = false;
    L29:
        return r10;
    L30:
        return r5;
    L8:
        r4 = 0.0f;
        goto L9
    L5:
        r3 = 0.0f;
        goto L6
    }

    private boolean y(float r4, float r5) {
        if (r4 >= this.B) goto L7;
        if (r5 <= 0.0f) goto L7;
    L10:
        return true;
    L7:
        if (r4 > (getHeight() - this.B)) goto L9;
    L11:
        return false;
    L9:
        if (r5 >= 0.0f) goto L11;
        goto L10
    }

    private boolean z(MotionEvent r4) {
        if (this.f0 == true) goto L5;
        return false;
    L5:
        float r1 = r4.getX();
        float r5 = r4.getY();
        if (r1 <= this.j0) goto L8;
    L15:
        return false;
    L8:
        if (r1 < this.i0) goto L15;
        if (r5 > this.l0) goto L15;
        if (r5 < this.k0) goto L15;
        return true;
    }

    public boolean A() {
        return this.g0;
    }

    protected void B(int r12, float r13, int r14) {
        if (this.T <= 0) goto L25;
        int r1 = getScrollY();
        int r2 = getPaddingTop();
        int r3 = getPaddingBottom();
        int r4 = getHeight();
        int r5 = getChildCount();
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L25;
        View r7 = getChildAt(r6);
        LayoutParams r8 = (LayoutParams) r7.getLayoutParams();
        if (r8.a == false) goto L24;
        int r9 = r8.b & 112;
        if (r9 != 16) goto L12;
        int r10 = Math.max((r4 - r7.getMeasuredHeight()) / 2, r2);
    L19:
        int r11 = r10;
        int r15 = r2;
        r2 = r11;
    L20:
        int r16 = (r2 + r1) - r7.getTop();
        if (r16 == 0) goto L23;
        r7.offsetTopAndBottom(r16);
    L23:
        r2 = r15;
        goto L24
    L12:
        if (r9 != 48) goto L14;
        r15 = r7.getHeight() + r2;
        goto L20
    L14:
        if (r9 == 80) goto L16;
        r15 = r2;
        goto L20
    L16:
        r10 = (r4 - r3) - r7.getMeasuredHeight();
        r3 = r3 + r7.getMeasuredHeight();
    L24:
        r6 = r6 + 1;
    L25:
        ViewPager.OnPageChangeListener r17 = this.U;
        if (r17 == null) goto L28;
        r17.onPageScrolled(r12, r13, r14);
    L28:
        ViewPager.OnPageChangeListener r18 = this.V;
        if (r18 == null) goto L32;
        r18.onPageScrolled(r12, r13, r14);
    L32:
        if (this.a0 == null) goto L47;
        int r19 = getScrollY();
        int r20 = getChildCount();
        int r21 = 0;
    L34:
        if (r21 >= r20) goto L47;
        View r22 = getChildAt(r21);
        if (((LayoutParams) r22.getLayoutParams()).a == true) goto L46;
        float r23 = (r22.getTop() - r19) / getClientHeight();
        ViewPager.PageTransformer r24 = this.a0;
        if ((r24 instanceof com.yy.hiyo.channel.cbase.view.d) == false) goto L45;
        com.yy.hiyo.channel.cbase.view.d r25 = (com.yy.hiyo.channel.cbase.view.d) r24;
        if (r12 != 0) goto L43;
        boolean r26 = true;
    L44:
        r25.a(r22, r23, r26);
        goto L46
    L43:
        r26 = false;
        goto L44
    L45:
        r24.transformPage(r22, r23);
    L46:
        r21 = r21 + 1;
    L47:
        this.S = true;
    }

    public boolean D() {
        PagerAdapter r1 = this.f;
        if (r1 != null) goto L5;
        return false;
    L5:
        if (this.g >= (r1.getCount() - 1)) goto L10;
        O(this.g + 1, true);
        return true;
    L10:
        return false;
    }

    public boolean F() {
        int r1 = this.g;
        if (r1 <= 0) goto L6;
        O(r1 - 1, true);
        return true;
    L6:
        return false;
    }

    void I() {
        J(this.g);
    }

    void J(int r18) {
        int r2 = this.g;
        if (r2 == r18) goto L8;
        if (r2 >= r18) goto L6;
        int r4 = 130;
    L7:
        d r3 = v(r2);
        this.g = r18;
    L10:
        if (this.f != null) goto L14;
        U();
        return;
    L14:
        if (this.w == false) goto L18;
        U();
        return;
    L18:
        if (getWindowToken() != null) goto L20;
        return;
    L20:
        this.f.startUpdate(this);
        int r1 = this.x;
        int r5 = Math.max(0, this.g - r1);
        int r7 = this.f.getCount();
        int r6 = Math.min(r7 - 1, this.g + r1);
        if (r7 != this.a) goto L146;
        int r8 = 0;
    L24:
        if (r8 >= this.b.size()) goto L30;
        d r9 = this.b.get(r8);
        int r10 = r9.b;
        int r11 = this.g;
        if (r10 >= r11) goto L27;
        r8 = r8 + 1;
        goto L24
    L27:
        if (r10 != r11) goto L30;
    L31:
        if (r9 != null) goto L34;
        if (r7 <= 0) goto L34;
        r9 = e(this.g, r8);
    L34:
        if (r9 == null) goto L105;
        int r12 = r8 - 1;
        if (r12 < 0) goto L38;
        d r13 = this.b.get(r12);
    L39:
        int r14 = getClientHeight();
        if (r14 > 0) goto L42;
        float r15 = 0.0f;
    L43:
        int r16 = this.g - 1;
        float r17 = 0.0f;
    L44:
        if (r16 < 0) goto L69;
        if (r17 < r15) goto L57;
        if (r16 >= r5) goto L57;
        if (r13 == null) goto L69;
        if (r16 != r13.b) goto L68;
        if (r13.c == true) goto L68;
        this.b.remove(r12);
        this.f.destroyItem(this, r16, r13.a);
        r12 = r12 - 1;
        r8 = r8 - 1;
        if (r12 >= 0) goto L65;
    L66:
        d r19 = null;
    L67:
        r13 = r19;
    L65:
        r19 = this.b.get(r12);
    L68:
        r16 = r16 - 1;
    L57:
        if (r13 != null) goto L59;
    L63:
        r17 = r17 + e(r16, r12 + 1).d;
        r8 = r8 + 1;
        if (r12 < 0) goto L66;
    L59:
        if (r16 != r13.b) goto L63;
        r17 = r17 + r13.d;
        r12 = r12 - 1;
        if (r12 < 0) goto L66;
    L69:
        float r20 = r9.d;
        int r21 = r8 + 1;
        if (r20 < 2.0f) goto L72;
    L104:
        g(r9, r8, r3);
        goto L105
    L72:
        if (r21 >= this.b.size()) goto L74;
        d r22 = this.b.get(r21);
    L75:
        if (r14 > 0) goto L77;
        float r110 = 0.0f;
    L78:
        int r111 = this.g;
    L79:
        r111 = r111 + 1;
        if (r111 >= r7) goto L104;
        if (r20 < r110) goto L94;
        if (r111 <= r6) goto L94;
        if (r22 == null) goto L104;
        if (r111 != r22.b) goto L79;
        if (r22.c == true) goto L79;
        this.b.remove(r21);
        this.f.destroyItem(this, r111, r22.a);
        if (r21 < this.b.size()) goto L92;
    L93:
        r22 = null;
    L92:
        r22 = this.b.get(r21);
    L94:
        if (r22 != null) goto L96;
    L100:
        d r23 = e(r111, r21);
        r21 = r21 + 1;
        r20 = r20 + r23.d;
        if (r21 >= this.b.size()) goto L93;
    L96:
        if (r111 != r22.b) goto L100;
        r20 = r20 + r22.d;
        r21 = r21 + 1;
        if (r21 >= this.b.size()) goto L93;
    L77:
        r110 = (getPaddingRight() / r14) + 2.0f;
        goto L78
    L74:
        r22 = null;
        goto L75
    L42:
        r15 = (2.0f - r9.d) + (getPaddingLeft() / r14);
        goto L43
    L38:
        r13 = null;
    L105:
        PagerAdapter r24 = this.f;
        int r25 = this.g;
        if (r9 == null) goto L108;
        Object r26 = r9.a;
    L109:
        r24.setPrimaryItem(this, r25, r26);
        this.f.finishUpdate(this);
        int r27 = getChildCount();
        int r28 = 0;
    L110:
        if (r28 >= r27) goto L120;
        View r29 = getChildAt(r28);
        LayoutParams r30 = (LayoutParams) r29.getLayoutParams();
        r30.f = r28;
        if (r30.a == true) goto L119;
        if (r30.c != 0.0f) goto L119;
        d r31 = t(r29);
        if (r31 == null) goto L119;
        r30.c = r31.d;
        r30.e = r31.b;
    L119:
        r28 = r28 + 1;
        goto L110
    L120:
        U();
        if (hasFocus() == false) goto L140;
        View r32 = findFocus();
        if (r32 == null) goto L125;
        d r33 = s(r32);
    L126:
        if (r33 != null) goto L128;
    L129:
        int r34 = 0;
    L131:
        if (r34 >= getChildCount()) goto L183;
        View r35 = getChildAt(r34);
        d r36 = t(r35);
        if (r36 == null) goto L139;
        if (r36.b != this.g) goto L139;
        if (r35.requestFocus(r4) == false) goto L139;
        return;
    L139:
        r34 = r34 + 1;
        goto L131
    L183:
        return;
    L128:
        if (r33.b != this.g) goto L129;
        return;
    L125:
        r33 = null;
        goto L126
    L140:
        return;
    L108:
        r26 = null;
    L30:
        r9 = null;
        goto L31
    L146:
        String r37 = getResources().getResourceName(getId());     // Catch: Resources.NotFoundException -> L143
    L145:
        throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.a + ", found: " + r7 + " Pager id: " + r37 + " Pager class: " + getClass() + " Problematic adapter: " + this.f.getClass());
    L143:
        r37 = Integer.toHexString(getId());
        goto L145
    L6:
        r4 = 33;
        goto L7
    L8:
        r4 = 2;
        r3 = null;
        goto L10
    }

    public void O(int r2, boolean r3) {
        this.w = false;
        P(r2, r3, false);
    }

    void P(int r2, boolean r3, boolean r4) {
        Q(r2, r3, r4, 0);
    }

    void Q(int r5, boolean r6, boolean r7, int r8) {
        PagerAdapter r1 = this.f;
        boolean r2 = false;
        if (r1 != null) goto L5;
    L45:
        setScrollingCacheEnabled(false);
        return;
    L5:
        if (r1.getCount() <= 0) goto L45;
        if (r7 == true) goto L15;
        if (this.g != r5) goto L15;
        if (this.b.size() == 0) goto L15;
        setScrollingCacheEnabled(false);
        return;
    L15:
        if (r5 >= 0) goto L18;
        r5 = 0;
    L20:
        int r3 = this.x;
        int r4 = this.g;
        if (r5 <= (r4 + r3)) goto L23;
    L24:
        int r9 = 0;
    L26:
        if (r9 >= this.b.size()) goto L29;
        this.b.get(r9).c = true;
        r9 = r9 + 1;
    L29:
        if (this.g == r5) goto L32;
        r2 = true;
    L32:
        if (this.Q == false) goto L43;
        this.g = r5;
        if (r2 == false) goto L38;
        ViewPager.OnPageChangeListener r10 = this.U;
        if (r10 == null) goto L38;
        r10.onPageSelected(r5);
    L38:
        if (r2 == false) goto L42;
        ViewPager.OnPageChangeListener r11 = this.V;
        if (r11 == null) goto L42;
        r11.onPageSelected(r5);
    L42:
        requestLayout();
        return;
    L43:
        J(r5);
        N(r5, r6, r8, r2);
        return;
    L23:
        if (r5 >= (r4 - r3)) goto L29;
    L18:
        if (r5 < this.f.getCount()) goto L20;
        r5 = this.f.getCount() - 1;
        goto L20
    }

    public void R(float r1, float r2, float r3, float r4) {
        this.i0 = r1;
        this.j0 = r2;
        this.k0 = r3;
        this.l0 = r4;
    }

    public void S(boolean r5, @Nullable ViewPager.PageTransformer r6, int r7) {
        int r1 = 1;
        if (r6 == null) goto L5;
        boolean r2 = true;
    L7:
        if (this.a0 == null) goto L9;
        boolean r3 = true;
    L10:
        if (r2 == r3) goto L12;
        boolean r4 = true;
    L13:
        this.a0 = r6;
        setChildrenDrawingOrderEnabledCompat(r2);
        if (r2 == false) goto L18;
        if (r5 == false) goto L17;
        r1 = 2;
    L17:
        this.d0 = r1;
        this.b0 = r7;
    L19:
        if (r4 == false) goto L22;
        I();
        return;
    L22:
        return;
    L18:
        this.d0 = 0;
        goto L19
    L12:
        r4 = false;
        goto L13
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = false;
        goto L7
    }

    void T(int r9, int r10, int r11) {
        if (getChildCount() != 0) goto L6;
        setScrollingCacheEnabled(false);
        return;
    L6:
        int r3 = getScrollX();
        int r4 = getScrollY();
        int r5 = r9 - r3;
        int r6 = r10 - r4;
        if (r5 != 0) goto L11;
        if (r6 != 0) goto L11;
        i(false);
        I();
        setScrollState(0);
        return;
    L11:
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int r12 = getClientHeight();
        int r13 = r12 / 2;
        float r14 = r12;
        float r15 = r13;
        float r16 = r15 + (l(Math.min(1.0f, (Math.abs(r5) * 1.0f) / r14)) * r15);
        int r17 = Math.abs(r11);
        if (r17 <= 0) goto L14;
        int r18 = Math.round(Math.abs(r16 / r17) * 1000.0f) * 4;
    L15:
        this.k.startScroll(r3, r4, r5, r6, Math.min(r18, 600));
        ViewCompat.o0(this);
        return;
    L14:
        r18 = (int) (((Math.abs(r5) / ((r14 * this.f.getPageWidth(this.g)) + this.m)) + 1.0f) * 100.0f);
        goto L15
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> r7, int r8, int r9) {
        int r1 = r7.size();
        int r2 = getDescendantFocusability();
        if (r2 == 393216) goto L16;
        int r3 = 0;
    L6:
        if (r3 >= getChildCount()) goto L16;
        View r4 = getChildAt(r3);
        if (r4.getVisibility() != 0) goto L14;
        d r5 = t(r4);
        if (r5 == null) goto L14;
        if (r5.b != this.g) goto L14;
        r4.addFocusables(r7, r8, r9);
    L14:
        r3 = r3 + 1;
    L16:
        if (r2 != 262144) goto L20;
        if (r1 == r7.size()) goto L20;
        return;
    L20:
        if (isFocusable() == true) goto L23;
        return;
    L23:
        if ((r9 & 1) == 1) goto L25;
    L29:
        r7.add(this);
        return;
    L25:
        if (isInTouchMode() == false) goto L29;
        if (isFocusableInTouchMode() == true) goto L29;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> r5) {
        int r1 = 0;
    L4:
        if (r1 >= getChildCount()) goto L13;
        View r2 = getChildAt(r1);
        if (r2.getVisibility() != 0) goto L12;
        d r3 = t(r2);
        if (r3 == null) goto L12;
        if (r3.b != this.g) goto L12;
        r2.addTouchables(r5);
    L12:
        r1 = r1 + 1;
        goto L4
    }

    @Override // android.view.ViewGroup
    public void addView(View r4, int r5, ViewGroup.LayoutParams r6) {
        if (checkLayoutParams(r6) == true) goto L5;
        r6 = generateLayoutParams(r6);
    L5:
        LayoutParams r1 = (LayoutParams) r6;
        boolean r2 = r1.a | false;
        r1.a = r2;
        if (this.u == false) goto L11;
        if (r2 == true) goto L10;
        r1.d = true;
        addViewInLayout(r4, r5, r6);
        return;
    L10:
        throw new IllegalStateException("Cannot add pager decor view during layout");
    L11:
        super.addView(r4, r5, r6);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof LayoutParams) == true) goto L5;
    L7:
        return false;
    L5:
        if (super.checkLayoutParams(r2) == false) goto L7;
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.k.isFinished() == false) goto L5;
    L14:
        i(true);
        return;
    L5:
        if (this.k.computeScrollOffset() == false) goto L14;
        int r1 = getScrollX();
        int r2 = getScrollY();
        int r3 = this.k.getCurrX();
        int r4 = this.k.getCurrY();
        if (r1 != r3) goto L9;
        if (r2 != r4) goto L9;
    L12:
        ViewCompat.o0(this);
        return;
    L9:
        scrollTo(r3, r4);
        if (E(r4) == true) goto L12;
        this.k.abortAnimation();
        scrollTo(r3, 0);
        goto L12
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r2) {
        if (super.dispatchKeyEvent(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (o(r2) == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r7) {
        if (r7.getEventType() == 4096) goto L5;
        int r1 = getChildCount();
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L19;
        View r3 = getChildAt(r2);
        if (r3.getVisibility() != 0) goto L18;
        d r4 = t(r3);
        if (r4 == null) goto L18;
        if (r4.b != this.g) goto L18;
        if (r3.dispatchPopulateAccessibilityEvent(r7) == false) goto L18;
        return true;
    L18:
        r2 = r2 + 1;
        goto L7
    L19:
        return false;
    L5:
        return super.dispatchPopulateAccessibilityEvent(r7);
    }

    @Override // android.view.View
    public void draw(Canvas r8) {
        super.draw(r8);
        int r1 = ViewCompat.K(this);
        boolean r2 = false;
        if (r1 == 0) goto L13;
        if (r1 != 1) goto L11;
        PagerAdapter r3 = this.f;
        if (r3 == null) goto L11;
        if (r3.getCount() > 1) goto L13;
    L11:
        this.O.c();
        this.P.c();
    L18:
        if (r2 == false) goto L21;
        ViewCompat.o0(this);
        return;
    L21:
        return;
    L13:
        if (this.O.e() == true) goto L16;
        int r4 = r8.save();
        int r5 = getHeight();
        int r6 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        r8.translate(getPaddingLeft(), this.q * r5);
        this.O.k(r6, r5);
        r2 = false | this.O.b(r8);
        r8.restoreToCount(r4);
    L16:
        if (this.P.e() == true) goto L18;
        int r7 = r8.save();
        int r9 = getHeight();
        int r10 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        r8.rotate(180.0f);
        r8.translate((-r10) - getPaddingLeft(), (-(this.r + 1.0f)) * r9);
        this.P.k(r10, r9);
        r2 = r2 | this.P.b(r8);
        r8.restoreToCount(r7);
        goto L18
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r1 = this.n;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.isStateful() == false) goto L9;
        r1.setState(getDrawableState());
        return;
    }

    d e(int r3, int r4) {
        d r1 = new d();
        r1.b = r3;
        r1.a = this.f.instantiateItem(this, r3);
        r1.d = this.f.getPageWidth(r3);
        if (r4 >= 0) goto L5;
    L8:
        this.b.add(r1);
    L9:
        return r1;
    L5:
        if (r4 >= this.b.size()) goto L8;
        this.b.add(r4, r1);
        goto L9
    }

    public boolean f(int r7) {
        View r1 = findFocus();
        boolean r2 = false;
        if (r1 != this) goto L5;
    L4:
        r1 = null;
    L19:
        View r3 = FocusFinder.getInstance().findNextFocus(this, r1, r7);
        if (r3 == null) goto L34;
        if (r3 == r1) goto L34;
        if (r7 != 33) goto L29;
        int r4 = p(this.d, r3).top;
        int r5 = p(this.d, r1).top;
        if (r1 == null) goto L27;
        if (r4 < r5) goto L27;
        boolean r6 = F();
    L28:
        r2 = r6;
    L42:
        if (r2 == false) goto L44;
        playSoundEffect(SoundEffectConstants.getContantForFocusDirection(r7));
    L44:
        return r2;
    L27:
        r6 = r3.requestFocus();
        goto L28
    L29:
        if (r7 != 130) goto L42;
        int r8 = p(this.d, r3).bottom;
        int r9 = p(this.d, r1).bottom;
        if (r1 == null) goto L27;
        if (r8 > r9) goto L27;
        r6 = D();
    L34:
        if (r7 == 33) goto L41;
        if (r7 == 1) goto L41;
        if (r7 != 130) goto L39;
    L40:
        r2 = D();
        goto L42
    L39:
        if (r7 != 2) goto L42;
    L41:
        r2 = F();
        goto L42
    L5:
        if (r1 == null) goto L19;
        ViewParent r10 = r1.getParent();
    L8:
        if ((r10 instanceof ViewGroup) == false) goto L12;
        if (r10 == this) goto L10;
        r10 = r10.getParent();
        goto L8
    L10:
        boolean r11 = true;
    L13:
        if (r11 == true) goto L19;
        StringBuilder r12 = new StringBuilder();
        r12.append(r1.getClass().getSimpleName());
        ViewParent r13 = r1.getParent();
    L16:
        if ((r13 instanceof ViewGroup) == false) goto L18;
        r12.append(" => ");
        r12.append(r13.getClass().getSimpleName());
        r13 = r13.getParent();
        goto L16
    L18:
        Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + r12.toString());
        goto L4
    L12:
        r11 = false;
        goto L13
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return generateDefaultLayoutParams();
    }

    public PagerAdapter getAdapter() {
        return this.f;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r3, int r4) {
        if (this.d0 != 2) goto L6;
        r4 = (r3 - 1) - r4;
    L6:
        return ((LayoutParams) this.e0.get(r4).getLayoutParams()).f;
    }

    public int getCurrentItem() {
        return this.g;
    }

    public int getOffscreenPageLimit() {
        return this.x;
    }

    public int getPageMargin() {
        return this.m;
    }

    protected boolean h(View r13, boolean r14, int r15, int r16, int r17) {
        if ((r13 instanceof ViewGroup) == false) goto L18;
        ViewGroup r1 = (ViewGroup) r13;
        int r3 = r13.getScrollX();
        int r4 = r13.getScrollY();
        int r5 = r1.getChildCount() - 1;
    L5:
        if (r5 < 0) goto L18;
        View r7 = r1.getChildAt(r5);
        int r6 = r17 + r4;
        if (r6 < r7.getTop()) goto L17;
        if (r6 >= r7.getBottom()) goto L17;
        int r8 = r16 + r3;
        if (r8 < r7.getLeft()) goto L17;
        if (r8 >= r7.getRight()) goto L17;
        if (h(r7, true, r15, r8 - r7.getLeft(), r6 - r7.getTop()) == false) goto L17;
        return true;
    L17:
        r5 = r5 - 1;
    L18:
        if (r14 == true) goto L20;
    L22:
        return false;
    L20:
        if (ViewCompat.f(r13, -r15) == false) goto L22;
        return true;
    }

    void j() {
        int r1 = this.f.getCount();
        this.a = r1;
        if (this.b.size() < ((this.x * 2) + 1)) goto L5;
    L7:
        boolean r2 = false;
    L8:
        int r3 = this.g;
        int r5 = 0;
        boolean r6 = false;
    L10:
        if (r5 >= this.b.size()) goto L30;
        d r7 = this.b.get(r5);
        int r8 = this.f.getItemPosition(r7.a);
        if (r8 == (-1)) goto L29;
        if (r8 != (-2)) goto L23;
        this.b.remove(r5);
        r5 = r5 - 1;
        if (r6 == true) goto L19;
        this.f.startUpdate(this);
        r6 = true;
    L19:
        this.f.destroyItem(this, r7.b, r7.a);
        int r4 = this.g;
        if (r4 != r7.b) goto L22;
        r3 = Math.max(0, Math.min(r4, r1 - 1));
    L22:
        r2 = true;
        goto L29
    L23:
        int r9 = r7.b;
        if (r9 == r8) goto L29;
        if (r9 != this.g) goto L28;
        r3 = r8;
    L28:
        r7.b = r8;
    L29:
        r5 = r5 + 1;
        goto L10
    L30:
        if (r6 == false) goto L32;
        this.f.finishUpdate(this);
    L32:
        Collections.sort(this.b, r0);
        if (r2 == false) goto L49;
        int r10 = getChildCount();
        int r11 = 0;
    L35:
        if (r11 >= r10) goto L40;
        LayoutParams r12 = (LayoutParams) getChildAt(r11).getLayoutParams();
        if (r12.a == true) goto L39;
        r12.c = 0.0f;
    L39:
        r11 = r11 + 1;
        goto L35
    L40:
        P(r3, false, true);
        requestLayout();
        return;
    L49:
        return;
    L5:
        if (this.b.size() >= r1) goto L7;
        r2 = true;
        goto L8
    }

    float l(float r5) {
        return (float) Math.sin((float) (((double) (r5 - 0.5f)) * 0.4712389167638204d));
    }

    public boolean o(KeyEvent r2) {
        if (r2.getAction() != 0) goto L12;
        int r3 = r2.getKeyCode();
        if (r3 != 21) goto L7;
        int r4 = 17;
    L14:
        return f(r4);
    L7:
        if (r3 != 22) goto L12;
        r4 = 66;
    L12:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.o0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r19) {
        super.onDraw(r19);
        if (this.m > 0) goto L5;
        return;
    L5:
        if (this.n != null) goto L7;
        return;
    L7:
        if (this.b.size() > 0) goto L9;
        return;
    L9:
        if (this.f == null) goto L34;
        int r1 = getScrollY();
        int r2 = getHeight();
        float r4 = r2;
        float r3 = this.m / r4;
        int r6 = 0;
        d r5 = this.b.get(0);
        float r7 = r5.e;
        int r8 = this.b.size();
        int r9 = r5.b;
        int r10 = this.b.get(r8 - 1).b;
    L11:
        if (r9 >= r10) goto L35;
    L12:
        int r11 = r5.b;
        if (r9 <= r11) goto L16;
        if (r6 >= r8) goto L16;
        r6 = r6 + 1;
        r5 = this.b.get(r6);
    L16:
        if (r9 != r11) goto L18;
        float r12 = r5.e;
        float r13 = r5.d;
        float r14 = (r12 + r13) * r4;
        r7 = (r12 + r13) + r3;
    L19:
        int r15 = this.m;
        if ((r15 + r14) <= r1) goto L24;
        this.n.setBounds(this.o, (int) r14, this.p, (int) ((r15 + r14) + 0.5f));
        this.n.draw(r19);
    L24:
        if (r14 > (r1 + r2)) goto L36;
        r9 = r9 + 1;
        r3 = r3;
        goto L11
    L36:
        return;
    L18:
        float r16 = this.f.getPageWidth(r9);
        r14 = (r7 + r16) * r4;
        r7 = r7 + (r16 + r3);
        goto L19
    L35:
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r2) {
        if (this.g0 == true) goto L12;
        return super.onInterceptTouchEvent(r2);
    L12:
        return q(r2);
    L9:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        int r1 = getChildCount();
        int r2 = r22 - r20;
        int r3 = r23 - r21;
        int r4 = getPaddingLeft();
        int r5 = getPaddingTop();
        int r6 = getPaddingRight();
        int r7 = getPaddingBottom();
        int r8 = getScrollY();
        int r10 = 0;
        int r11 = 0;
    L4:
        if (r10 >= r1) goto L33;
        View r13 = getChildAt(r10);
        if (r13.getVisibility() == 8) goto L32;
        LayoutParams r12 = (LayoutParams) r13.getLayoutParams();
        if (r12.a == false) goto L32;
        int r14 = r12.b;
        int r15 = r14 & 7;
        int r16 = r14 & 112;
        if (r15 != 1) goto L12;
        int r17 = Math.max((r2 - r13.getMeasuredWidth()) / 2, r4);
    L19:
        int r18 = r17;
        int r110 = r4;
        r4 = r18;
    L21:
        if (r16 != 16) goto L23;
        int r111 = Math.max((r3 - r13.getMeasuredHeight()) / 2, r5);
    L30:
        int r112 = r111;
        int r113 = r5;
        r5 = r112;
    L31:
        int r9 = r5 + r8;
        r13.layout(r4, r9, r13.getMeasuredWidth() + r4, r9 + r13.getMeasuredHeight());
        r11 = r11 + 1;
        r5 = r113;
        r4 = r110;
        goto L32
    L23:
        if (r16 != 48) goto L25;
        r113 = r13.getMeasuredHeight() + r5;
        goto L31
    L25:
        if (r16 == 80) goto L27;
        r113 = r5;
        goto L31
    L27:
        r111 = (r3 - r7) - r13.getMeasuredHeight();
        r7 = r7 + r13.getMeasuredHeight();
        goto L30
    L12:
        if (r15 != 3) goto L14;
        r110 = r13.getMeasuredWidth() + r4;
        goto L21
    L14:
        if (r15 == 5) goto L16;
        r110 = r4;
        goto L21
    L16:
        r17 = (r2 - r6) - r13.getMeasuredWidth();
        r6 = r6 + r13.getMeasuredWidth();
    L32:
        r10 = r10 + 1;
        goto L4
    L33:
        int r24 = (r3 - r5) - r7;
        int r25 = 0;
    L34:
        if (r25 >= r1) goto L46;
        View r26 = getChildAt(r25);
        if (r26.getVisibility() == 8) goto L45;
        LayoutParams r27 = (LayoutParams) r26.getLayoutParams();
        if (r27.a == true) goto L45;
        d r114 = t(r26);
        if (r114 == null) goto L45;
        float r115 = r24;
        int r116 = ((int) (r114.e * r115)) + r5;
        if (r27.d == false) goto L44;
        r27.d = false;
        r26.measure(View.MeasureSpec.makeMeasureSpec((r2 - r4) - r6, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (r115 * r27.c), 1073741824));
    L44:
        r26.layout(r4, r116, r26.getMeasuredWidth() + r4, r26.getMeasuredHeight() + r116);
    L45:
        r25 = r25 + 1;
        goto L34
    L46:
        this.o = r4;
        this.p = r2 - r6;
        this.T = r11;
        if (this.Q == false) goto L49;
        boolean r28 = false;
        N(this.g, false, 0, false);
    L50:
        this.Q = r28;
        return;
    L49:
        r28 = false;
        goto L50
    }

    @Override // android.view.View
    protected void onMeasure(int r14, int r15) {
        int r1 = 0;
        setMeasuredDimension(View.getDefaultSize(0, r14), View.getDefaultSize(0, r15));
        int r16 = getMeasuredHeight();
        this.B = Math.min(r16 / 10, this.A);
        int r17 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r18 = (r16 - getPaddingTop()) - getPaddingBottom();
        int r2 = getChildCount();
        int r3 = 0;
    L3:
        boolean r4 = true;
        int r5 = 1073741824;
        if (r3 >= r2) goto L49;
        View r6 = getChildAt(r3);
        if (r6.getVisibility() == 8) goto L48;
        LayoutParams r7 = (LayoutParams) r6.getLayoutParams();
        if (r7 == null) goto L48;
        if (r7.a == false) goto L48;
        int r8 = r7.b;
        int r9 = r8 & 7;
        int r10 = r8 & 112;
        if (r10 != 48) goto L14;
    L17:
        boolean r11 = true;
    L19:
        if (r9 != 3) goto L21;
    L24:
        int r12 = Integer.MIN_VALUE;
        if (r11 == false) goto L27;
        r12 = 1073741824;
    L29:
        int r13 = Integer.MIN_VALUE;
    L30:
        int r19 = ((ViewGroup.LayoutParams) r7).width;
        if (r19 == (-2)) goto L36;
        if (r19 != (-1)) goto L35;
        r19 = r17;
    L35:
        r12 = 1073741824;
    L37:
        int r20 = ((ViewGroup.LayoutParams) r7).height;
        if (r20 == (-2)) goto L42;
        if (r20 != (-1)) goto L43;
        r20 = r18;
    L43:
        r6.measure(View.MeasureSpec.makeMeasureSpec(r19, r12), View.MeasureSpec.makeMeasureSpec(r20, r5));
        if (r11 == false) goto L46;
        r18 = r18 - r6.getMeasuredHeight();
        goto L48
    L46:
        if (r4 == false) goto L48;
        r17 = r17 - r6.getMeasuredWidth();
        goto L48
    L42:
        r20 = r18;
        r5 = r13;
        goto L43
    L36:
        r19 = r17;
        goto L37
    L27:
        if (r4 == false) goto L29;
        r13 = 1073741824;
        goto L30
    L21:
        if (r9 == 5) goto L24;
        r4 = false;
        goto L24
    L14:
        if (r10 == 80) goto L17;
        r11 = false;
    L48:
        r3 = r3 + 1;
        goto L3
    L49:
        this.s = View.MeasureSpec.makeMeasureSpec(r17, 1073741824);
        this.t = View.MeasureSpec.makeMeasureSpec(r18, 1073741824);
        this.u = true;
        I();
        this.u = false;
        int r110 = getChildCount();
    L50:
        if (r1 >= r110) goto L75;
        View r21 = getChildAt(r1);     // Catch: Exception -> L59
        if (r21.getVisibility() == 8) goto L58;
        LayoutParams r22 = (LayoutParams) r21.getLayoutParams();     // Catch: Exception -> L59
        if (r22 != null) goto L56;
    L57:
        r21.measure(this.s, View.MeasureSpec.makeMeasureSpec((int) (r18 * r22.c), 1073741824));     // Catch: Exception -> L59
        goto L58
    L56:
        if (r22.a == false) goto L57;
    L58:
        r1 = r1 + 1;
    L59:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r9, Rect r10) {
        int r1 = getChildCount();
        int r3 = -1;
        if ((r9 & 2) == 0) goto L5;
        r3 = r1;
        int r2 = 0;
        int r4 = 1;
    L6:
        if (r2 == r3) goto L17;
        View r5 = getChildAt(r2);
        if (r5.getVisibility() != 0) goto L16;
        d r6 = t(r5);
        if (r6 == null) goto L16;
        if (r6.b != this.g) goto L16;
        if (r5.requestFocus(r9, r10) == false) goto L16;
        return true;
    L16:
        r2 = r2 + r4;
        goto L6
    L17:
        return false;
    L5:
        r2 = r1 - 1;
        r4 = -1;
        goto L6
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r4) {
        if ((r4 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r4);
        return;
    L6:
        SavedState r5 = (SavedState) r4;
        super.onRestoreInstanceState(r5.getSuperState());
        PagerAdapter r1 = this.f;
        if (r1 == null) goto L9;
        r1.restoreState(r5.adapterState, r5.loader);
        P(r5.position, false, true);
        return;
    L9:
        this.h = r5.position;
        this.i = r5.adapterState;
        this.j = r5.loader;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.position = this.g;
        PagerAdapter r2 = this.f;
        if (r2 == null) goto L5;
        r1.adapterState = r2.saveState();
    L5:
        return r1;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (r2 == r4) goto L6;
        int r5 = this.m;
        K(r2, r4, r5, r5);
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (this.g0 == true) goto L12;
        return super.onTouchEvent(r2);
    L12:
        return r(r2);
    L9:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r2) {
        if (this.u == false) goto L5;
        removeViewInLayout(r2);
        return;
    L5:
        super.removeView(r2);
    }

    d s(View r2) {
    L2:
        Object r1 = r2.getParent();
        if (r1 == this) goto L12;
        if (r1 == null) goto L9;
        if ((r1 instanceof View) == false) goto L16;
        r2 = (View) r1;
        goto L2
    L16:
        return null;
    L9:
        return null;
    L12:
        return t(r2);
    }

    public void setAdapter(PagerAdapter r8) {
        PagerAdapter r1 = this.f;
        if (r1 == null) goto L9;
        r1.unregisterDataSetObserver(this.l);
        this.f.startUpdate(this);
        int r2 = 0;
    L6:
        if (r2 >= this.b.size()) goto L8;
        d r3 = this.b.get(r2);
        this.f.destroyItem(this, r3.b, r3.a);
        r2 = r2 + 1;
        goto L6
    L8:
        this.f.finishUpdate(this);
        this.b.clear();
        L();
        this.g = 0;
        scrollTo(0, 0);
    L9:
        PagerAdapter r4 = this.f;
        this.f = r8;
        this.a = 0;
        if (r8 == null) goto L20;
        a r5 = null;
        if (this.l != null) goto L14;
        this.l = new g(this, r5);
    L14:
        this.f.registerDataSetObserver(this.l);
        this.w = false;
        boolean r6 = this.Q;
        this.Q = true;
        this.a = this.f.getCount();
        if (this.h < 0) goto L17;
        this.f.restoreState(this.i, this.j);
        P(this.h, false, true);
        this.h = -1;
        this.i = null;
        this.j = null;
        goto L20
    L17:
        if (r6 == true) goto L19;
        I();
        goto L20
    L19:
        requestLayout();
    L20:
        f r7 = this.W;
        if (r7 == null) goto L26;
        if (r4 == r8) goto L27;
        r7.a(r4, r8);
        return;
    L27:
        return;
    }

    public void setCanSetLimitArea(boolean r1) {
        this.f0 = r1;
    }

    void setChildrenDrawingOrderEnabledCompat(boolean r8) {
        if (this.c0 != null) goto L15;
        this.c0 = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L6
    L6:
        e = move-exception;
        Log.e("ViewPager", "Can't find setChildrenDrawingOrderEnabled", e);
    L15:
        this.c0.invoke(this, new Object[]{Boolean.valueOf(r8)});     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        Log.e("ViewPager", "Error changing children drawing order", e);
    }

    public void setCurrentItem(int r3) {
        this.w = false;
        P(r3, !this.Q, false);
    }

    public void setOffscreenPageLimit(int r4) {
        if (r4 >= 1) goto L6;
        Log.w("ViewPager", "Requested offscreen page limit " + r4 + " too small; defaulting to 1");
        r4 = 1;
    L6:
        if (r4 == this.x) goto L9;
        this.x = r4;
        I();
        return;
    }

    void setOnAdapterChangeListener(f r1) {
        this.W = r1;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener r1) {
        this.U = r1;
    }

    public void setPageMargin(int r3) {
        int r1 = this.m;
        this.m = r3;
        int r2 = getHeight();
        K(r2, r2, r3, r1);
        requestLayout();
    }

    public void setPageMarginDrawable(int r2) {
        setPageMarginDrawable(getContext().getResources().getDrawable(r2));
    }

    public void setPageMarginDrawable(Drawable r1) {
        this.n = r1;
        if (r1 == null) goto L5;
        refreshDrawableState();
    L5:
        if (r1 != null) goto L7;
        boolean r2 = true;
    L8:
        setWillNotDraw(r2);
        invalidate();
        return;
    L7:
        r2 = false;
        goto L8
    }

    public void setScrollable(boolean r3) {
        if (this.y == false) goto L5;
        this.h0 = new Pair(Boolean.TRUE, Boolean.valueOf(r3));
        return;
    L5:
        this.g0 = r3;
    }

    public void setScroller(@NonNull Scroller r1) {
        this.k = r1;
    }

    d t(View r5) {
        int r1 = 0;
    L4:
        if (r1 >= this.b.size()) goto L9;
        d r2 = this.b.get(r1);
        if (this.f.isViewFromObject(r5, r2.a) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return r2;
    L9:
        return null;
    }

    d v(int r4) {
        int r1 = 0;
    L4:
        if (r1 >= this.b.size()) goto L9;
        d r2 = this.b.get(r1);
        if (r2.b == r4) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return r2;
    L9:
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable r2) {
        if (super.verifyDrawable(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (r2 == this.n) goto L8;
        return false;
    }

    void w() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context r1 = getContext();
        this.k = new Scroller(r1, s0);
        ViewConfiguration r2 = ViewConfiguration.get(r1);
        float r3 = r1.getResources().getDisplayMetrics().density;
        this.C = y2.d(r2);
        this.f931J = (int) (400.0f * r3);
        this.K = r2.getScaledMaximumFlingVelocity();
        this.O = new androidx.core.widget.h(r1);
        this.P = new androidx.core.widget.h(r1);
        this.L = (int) (80.0f * r3);
        this.M = (int) (2.0f * r3);
        this.A = (int) (r3 * 16.0f);
        ViewCompat.x0(this, new e(this));
        if (ViewCompat.E(this) != 0) goto L6;
        ViewCompat.J0(this, 1);
        return;
    }

    public boolean x(int r5) {
        if (this.f != null) goto L5;
        return false;
    L5:
        int r1 = getClientHeight();
        int r2 = getScrollY();
        if (r5 < 0) goto L8;
        if (r5 > 0) goto L13;
        return false;
    L13:
        if (r2 >= ((int) (r1 * this.r))) goto L18;
        return true;
    L18:
        return false;
    L8:
        if (r2 <= ((int) (r1 * this.q))) goto L16;
        return true;
    L16:
        return false;
    }
}
