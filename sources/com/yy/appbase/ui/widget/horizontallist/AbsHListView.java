package com.yy.appbase.ui.widget.horizontallist;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.Adapter;
import android.widget.Checkable;
import android.widget.ListAdapter;
import android.widget.OverScroller;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(11)
public abstract class AbsHListView extends AdapterView<ListAdapter> implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnTouchModeChangeListener {
    static final Interpolator f1 = null;
    public static final int[] g1 = null;
    private j A0;
    private Runnable B0;
    protected int C;
    private int C0;
    public Object D;
    private int D0;
    int E;
    private boolean E0;
    protected androidx.collection.i<Boolean> F;
    private int F0;
    androidx.collection.e<Integer> G;
    private int G0;
    protected int H;
    private Runnable H0;
    protected c I;
    protected Runnable I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected ListAdapter f881J;
    private int J0;
    boolean K;
    private int K0;
    boolean L;
    private float L0;
    Drawable M;
    protected final boolean[] M0;
    int N;
    private int N0;
    protected Rect O;
    int O0;
    protected final k P;
    int P0;
    int Q;
    private androidx.core.widget.h Q0;
    int R;
    private androidx.core.widget.h R0;
    int S;
    private int S0;
    int T;
    private int T0;
    protected Rect U;
    private int U0;
    protected int V;
    private boolean V0;
    View W;
    private int W0;
    private int X0;
    private h Y0;
    private int Z0;
    View a0;
    private int a1;
    protected boolean b0;
    protected boolean b1;
    protected boolean c0;
    private int c1;
    protected int d0;
    private SavedState d1;
    int e0;
    private float e1;
    int f0;
    int g0;
    int h0;
    protected int i0;
    int j0;
    int k0;
    private VelocityTracker l0;
    private g m0;
    protected int n0;
    protected boolean o0;
    boolean p0;
    private i q0;
    private boolean r0;
    private Rect s0;
    protected int t0;
    private ContextMenu.ContextMenuInfo u0;
    protected int v0;
    private int w0;
    private e x0;
    private Runnable y0;
    private d z0;

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int a;
        public boolean b;
        public boolean c;
        public int d;
        public long e;

        public LayoutParams(int r1, int r2, int r3) {
            super(r1, r2);
            this.e = -1;
            this.a = r3;
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
            this.e = -1;
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
            this.e = -1;
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        androidx.collection.e<Integer> checkIdState;
        androidx.collection.i<Boolean> checkState;
        int checkedItemCount;
        String filter;
        long firstId;
        boolean inActionMode;
        int position;
        long selectedId;
        int viewLeft;
        int width;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private SavedState(Parcel r3) {
            super(r3);
            this.selectedId = r3.readLong();
            this.firstId = r3.readLong();
            this.viewLeft = r3.readInt();
            this.position = r3.readInt();
            this.width = r3.readInt();
            this.filter = r3.readString();
            if (r3.readByte() == 0) goto L5;
            boolean r0 = true;
        L6:
            this.inActionMode = r0;
            this.checkedItemCount = r3.readInt();
            this.checkState = readSparseBooleanArray(r3);
            this.checkIdState = readSparseLongArray(r3);
            return;
        L5:
            r0 = false;
            goto L6
        }

        /* synthetic */ SavedState(Parcel r1, a r2) {
            this(r1);
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        private androidx.collection.i<Boolean> readSparseBooleanArray(Parcel r3) {
            int r0 = r3.readInt();
            if (r0 >= 0) goto L6;
            return null;
        L6:
            androidx.collection.i<Boolean> r1 = new androidx.collection.i(r0);
            readSparseBooleanArrayInternal(r1, r3, r0);
            return r1;
        }

        private void readSparseBooleanArrayInternal(androidx.collection.i<Boolean> r4, Parcel r5, int r6) {
        L2:
            if (r6 <= 0) goto L8;
            int r0 = r5.readInt();
            boolean r2 = true;
            if (r5.readByte() == 1) goto L7;
            r2 = false;
        L7:
            r4.b(r0, Boolean.valueOf(r2));
            r6 = r6 - 1;
            goto L2
        }

        private androidx.collection.e<Integer> readSparseLongArray(Parcel r3) {
            int r0 = r3.readInt();
            if (r0 > 0) goto L6;
            return null;
        L6:
            androidx.collection.e<Integer> r1 = new androidx.collection.e(r0);
            readSparseLongArrayInternal(r1, r3, r0);
            return r1;
        }

        private void readSparseLongArrayInternal(androidx.collection.e<Integer> r4, Parcel r5, int r6) {
        L2:
            if (r6 <= 0) goto L4;
            r4.m(r5.readLong(), Integer.valueOf(r5.readInt()));
            r6 = r6 - 1;
            goto L2
        }

        private void writeSparseBooleanArray(androidx.collection.i<Boolean> r4, Parcel r5) {
            if (r4 != null) goto L5;
            r5.writeInt(-1);
            return;
        L5:
            int r0 = r4.o();
            r5.writeInt(r0);
            int r1 = 0;
        L6:
            if (r1 >= r0) goto L8;
            r5.writeInt(r4.k(r1));
            r5.writeByte(r4.p(r1).booleanValue() ? 1 : 0);
            r1 = r1 + 1;
            goto L6
        }

        private void writeSparseLongArray(androidx.collection.e<Integer> r5, Parcel r6) {
            int r0 = 0;
            if (r5 == null) goto L5;
            int r1 = r5.q();
        L6:
            r6.writeInt(r1);
        L7:
            if (r0 >= r1) goto L9;
            r6.writeLong(r5.l(r0));
            r6.writeInt(r5.r(r0).intValue());
            r0 = r0 + 1;
            goto L7
        L9:
            return;
        L5:
            r1 = 0;
            goto L6
        }

        public String toString() {
            return "AbsListView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " selectedId=" + this.selectedId + " firstId=" + this.firstId + " viewLeft=" + this.viewLeft + " position=" + this.position + " width=" + this.width + " filter=" + this.filter + " checkState=" + this.checkState + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeLong(this.selectedId);
            r3.writeLong(this.firstId);
            r3.writeInt(this.viewLeft);
            r3.writeInt(this.position);
            r3.writeInt(this.width);
            r3.writeString(this.filter);
            r3.writeByte(this.inActionMode ? 1 : 0);
            r3.writeInt(this.checkedItemCount);
            writeSparseBooleanArray(this.checkState, r3);
            writeSparseLongArray(this.checkIdState, r3);
        }
    }

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ j b;
        final /* synthetic */ AbsHListView c;

        a(AbsHListView r1, View r2, j r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.i0 = -1;
            this.a.setPressed(false);
            this.c.setPressed(false);
            if (this.c.n == true) goto L6;
            this.b.run();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ AbsHListView a;

        b(AbsHListView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsHListView r0 = this.a;
            if (r0.b0 == false) goto L11;
            r0.c0 = false;
            r0.b0 = false;
            AbsHListView.C(r0, false);
            if ((this.a.getPersistentDrawingCache() & 2) != 0) goto L8;
            AbsHListView.D(this.a, false);
        L8:
            if (this.a.isAlwaysDrawnWithCacheEnabled() == true) goto L12;
            this.a.invalidate();
            return;
        L12:
            return;
        }
    }

    public class c extends AdapterView<ListAdapter>.c {
        final /* synthetic */ AbsHListView c;

        public c(AbsHListView r1) {
            this.c = r1;
            super(r1);
        }

        @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView.c, android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
        }

        @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView.c, android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
        }
    }

    private class d extends n implements Runnable {
        final /* synthetic */ AbsHListView c;

        private d(AbsHListView r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ d(AbsHListView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c.isPressed() == false) goto L18;
            AbsHListView r0 = this.c;
            int r1 = r0.q;
            if (r1 < 0) goto L19;
            View r2 = r0.getChildAt(r1 - r0.a);
            AbsHListView r3 = this.c;
            if (r3.n == false) goto L9;
            r3.setPressed(false);
            if (r2 == null) goto L21;
        L16:
            r2.setPressed(false);
            return;
        L21:
            return;
        L9:
            if (b() == false) goto L11;
            AbsHListView r4 = this.c;
            boolean r5 = r4.o0(r2, r4.q, r4.r);
        L12:
            if (r5 == false) goto L20;
            this.c.setPressed(false);
            goto L16
        L20:
            return;
        L11:
            r5 = false;
            goto L12
        L19:
            return;
        }
    }

    private class e extends n implements Runnable {
        final /* synthetic */ AbsHListView c;

        private e(AbsHListView r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ e(AbsHListView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsHListView r0 = this.c;
            View r1 = r0.getChildAt(r0.d0 - r0.a);
            if (r1 == null) goto L14;
            AbsHListView r2 = this.c;
            int r3 = r2.d0;
            long r4 = r2.f881J.getItemId(r3);
            if (b() == false) goto L9;
            AbsHListView r5 = this.c;
            if (r5.n == true) goto L9;
            boolean r6 = r5.o0(r1, r3, r4);
        L10:
            if (r6 == false) goto L12;
            AbsHListView r7 = this.c;
            r7.i0 = -1;
            r7.setPressed(false);
            r1.setPressed(false);
            return;
        L12:
            this.c.i0 = 2;
            return;
        L9:
            r6 = false;
            goto L10
        }
    }

    final class f implements Runnable {
        final /* synthetic */ AbsHListView a;

        f(AbsHListView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsHListView r0 = this.a;
            if (r0.i0 != 0) goto L28;
            r0.i0 = 1;
            View r1 = r0.getChildAt(r0.d0 - r0.a);
            if (r1 != null) goto L7;
            return;
        L7:
            if (r1.hasFocusable() == true) goto L30;
            AbsHListView r2 = this.a;
            r2.H = 0;
            if (r2.n == true) goto L26;
            r1.setPressed(true);
            this.a.setPressed(true);
            this.a.j0();
            AbsHListView r3 = this.a;
            r3.r0(r3.d0, r1);
            this.a.refreshDrawableState();
            int r4 = ViewConfiguration.getLongPressTimeout();
            boolean r5 = this.a.isLongClickable();
            Drawable r6 = this.a.M;
            if (r6 == null) goto L20;
            Drawable r7 = r6.getCurrent();
            if (r7 == null) goto L20;
            if ((r7 instanceof TransitionDrawable) == false) goto L20;
            TransitionDrawable r8 = (TransitionDrawable) r7;
            if (r5 == false) goto L19;
            r8.startTransition(r4);
            goto L20
        L19:
            r8.resetTransition();
        L20:
            if (r5 == true) goto L22;
            this.a.i0 = 2;
            return;
        L22:
            if (AbsHListView.K(this.a) != null) goto L24;
            AbsHListView r9 = this.a;
            AbsHListView.L(r9, new e(r9, null));
        L24:
            AbsHListView.K(this.a).a();
            AbsHListView r10 = this.a;
            r10.postDelayed(AbsHListView.K(r10), r4);
            return;
        L26:
            r2.i0 = 2;
            return;
        L30:
            return;
        }
    }

    private class g implements Runnable {
        private final OverScroller a;
        private int b;
        private final Runnable c;
        final /* synthetic */ AbsHListView d;

        class a implements Runnable {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                int r0 = AbsHListView.M(this.a.d);
                VelocityTracker r1 = AbsHListView.N(this.a.d);
                OverScroller r2 = g.a(this.a);
                if (r1 != null) goto L5;
                return;
            L5:
                if (r0 == (-1)) goto L16;
                r1.computeCurrentVelocity(1000, AbsHListView.s(this.a.d));
                float r3 = -r1.getXVelocity(r0);
                if (Math.abs(r3) >= AbsHListView.t(this.a.d)) goto L10;
            L12:
                this.a.d();
                AbsHListView r4 = this.a.d;
                r4.i0 = 3;
                r4.u0(1);
                return;
            L10:
                if (g.b(this.a, r2, r3, 0.0f) == false) goto L12;
                this.a.d.postDelayed(this, 40);
                return;
            }
        }

        g(AbsHListView r2) {
            this.d = r2;
            this.c = new a(this);
            this.a = new OverScroller(r2.getContext());
        }

        static /* synthetic */ OverScroller a(g r0) {
            return r0.a;
        }

        static /* synthetic */ boolean b(g r0, OverScroller r1, float r2, float r3) {
            return r0.f(r1, r2, r3);
        }

        private boolean f(OverScroller r8, float r9, float r10) {
            if (r8 != null) goto L10;
            return false;
        L10:
            Method r0 = OverScroller.class.getDeclaredMethod("isScrollingInDirection", new Class[]{Float.class, Float.class});     // Catch: Throwable -> L7
            r0.setAccessible(true);     // Catch: Throwable -> L7
            return ((Boolean) r0.invoke(r8, new Object[]{Float.valueOf(r9), Float.valueOf(r10)})).booleanValue();
        L7:
            th = move-exception;
            com.yy.base.logger.m.d("AbsHListView", "reflect isScrollingInDirection error! " + th, new Object[0]);
            return false;
        }

        private void g(OverScroller r7, Interpolator r8) {
            if (r7 != null) goto L10;
            return;
        L10:
            Method r1 = OverScroller.class.getDeclaredMethod("setInterpolator", new Class[]{Interpolator.class});     // Catch: Throwable -> L7
            r1.setAccessible(true);     // Catch: Throwable -> L7
            r1.invoke(r7, new Object[]{r8});     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            com.yy.base.logger.m.d("AbsHListView", "reflect setInterpolator error! " + th, new Object[0]);
        }

        void c(int r5) {
            this.a.notifyHorizontalEdgeReached(this.d.getScrollX(), 0, this.d.P0);
            int r0 = this.d.getOverScrollMode();
            if (r0 != 0) goto L5;
        L10:
            this.d.i0 = 6;
            int r1 = (int) this.a.getCurrVelocity();
            if (r5 <= 0) goto L13;
            androidx.core.widget.h r6 = AbsHListView.v(this.d);
        L14:
            r6.f(r1);
        L15:
            this.d.invalidate();
            this.d.postOnAnimation(this);
            return;
        L13:
            r6 = AbsHListView.w(this.d);
            goto L14
        L5:
            if (r0 == 1) goto L7;
        L9:
            AbsHListView r7 = this.d;
            r7.i0 = -1;
            r7.getClass();
            goto L15
        L7:
            if (AbsHListView.u(this.d) == true) goto L9;
            goto L9
        }

        void d() {
            AbsHListView r0 = this.d;
            r0.i0 = -1;
            r0.removeCallbacks(this);
            this.d.removeCallbacks(this.c);
            this.d.u0(0);
            AbsHListView.x(this.d);
            this.a.abortAnimation();
            AbsHListView.y(this.d, 0, 0, 0, 0, 0, 0, 0, 0, false);
        }

        void e() {
            this.d.postDelayed(this.c, 40);
        }

        void h(int r11) {
            if (r11 >= 0) goto L4;
            int r2 = Integer.MAX_VALUE;
        L5:
            this.b = r2;
            g(this.a, null);
            this.a.fling(r2, 0, r11, 0, 0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
            AbsHListView r12 = this.d;
            r12.i0 = 4;
            r12.postOnAnimation(this);
            return;
        L4:
            r2 = 0;
            goto L5
        }

        void i(int r14) {
            g(this.a, null);
            this.a.fling(this.d.getScrollX(), 0, r14, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0, this.d.getWidth(), 0);
            AbsHListView r15 = this.d;
            r15.i0 = 6;
            r15.invalidate();
            this.d.postOnAnimation(this);
        }

        void j(int r8, int r9, boolean r10) {
            if (r8 >= 0) goto L4;
            int r2 = Integer.MAX_VALUE;
        L5:
            this.b = r2;
            OverScroller r0 = this.a;
            if (r10 == false) goto L8;
            Interpolator r11 = AbsHListView.f1;
        L9:
            g(r0, r11);
            this.a.startScroll(r2, 0, r8, 0, r9);
            AbsHListView r12 = this.d;
            r12.i0 = 4;
            r12.postOnAnimation(this);
            return;
        L8:
            r11 = null;
            goto L9
        L4:
            r2 = 0;
            goto L5
        }

        void k() {
            if (this.a.springBack(this.d.getScrollX(), 0, 0, 0, 0, 0) == false) goto L5;
            AbsHListView r0 = this.d;
            r0.i0 = 6;
            r0.invalidate();
            this.d.postOnAnimation(this);
            return;
        L5:
            AbsHListView r1 = this.d;
            r1.i0 = -1;
            r1.u0(0);
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.d.i0;
            boolean r2 = false;
            if (r0 == 3) goto L32;
            if (r0 != 4) goto L7;
        L34:
            AbsHListView r1 = this.d;
            if (r1.n == false) goto L37;
            r1.j0();
        L37:
            AbsHListView r3 = this.d;
            if (r3.t != 0) goto L40;
        L66:
            d();
            return;
        L40:
            if (r3.getChildCount() == 0) goto L66;
            OverScroller r4 = this.a;
            boolean r5 = r4.computeScrollOffset();
            int r6 = r4.getCurrX();
            int r7 = this.b - r6;
            AbsHListView r8 = this.d;
            if (r7 <= 0) goto L45;
            r8.d0 = r8.a;
            View r9 = r8.getChildAt(0);
            AbsHListView r10 = this.d;
            r10.e0 = r9.getLeft();
            int r11 = Math.min(((this.d.getWidth() - this.d.getPaddingRight()) - this.d.getPaddingLeft()) - 1, r7);
        L46:
            AbsHListView r12 = this.d;
            View r13 = r12.getChildAt(r12.d0 - r12.a);
            if (r13 == null) goto L49;
            int r14 = r13.getLeft();
        L50:
            boolean r15 = this.d.I0(r11, r11);
            if (r15 == false) goto L54;
            if (r11 == 0) goto L54;
            r2 = true;
        L54:
            if (r2 == false) goto L59;
            if (r13 == null) goto L57;
            int r16 = -(r11 - (r13.getLeft() - r14));
            AbsHListView r17 = this.d;
            AbsHListView.z(r17, r16, 0, r17.getScrollX(), 0, 0, 0, this.d.P0, 0, false);
        L57:
            if (r5 == false) goto L71;
            c(r11);
            return;
        L71:
            return;
        L59:
            if (r5 == true) goto L60;
        L30:
            d();
            return;
        L60:
            if (r2 == true) goto L30;
            if (r15 == false) goto L63;
            this.d.invalidate();
        L63:
            this.b = r6;
        L64:
            this.d.postOnAnimation(this);
            return;
        L49:
            r14 = 0;
            goto L50
        L45:
            int r18 = r8.getChildCount() - 1;
            AbsHListView r19 = this.d;
            r19.d0 = r19.a + r18;
            View r20 = r19.getChildAt(r18);
            AbsHListView r21 = this.d;
            r21.e0 = r20.getLeft();
            r11 = Math.max(-(((this.d.getWidth() - this.d.getPaddingRight()) - this.d.getPaddingLeft()) - 1), r7);
            goto L46
        L7:
            if (r0 == 6) goto L10;
            d();
            return;
        L10:
            OverScroller r22 = this.a;
            if (r22.computeScrollOffset() == false) goto L30;
            int r23 = this.d.getScrollX();
            int r110 = r22.getCurrX();
            AbsHListView r24 = this.d;
            if (AbsHListView.B(r24, r110 - r23, 0, r23, 0, 0, 0, r24.P0, 0, false) == false) goto L29;
            if (r23 > 0) goto L17;
            if (r110 <= 0) goto L17;
            boolean r25 = true;
        L18:
            if (r23 < 0) goto L21;
            if (r110 >= 0) goto L21;
            r2 = true;
        L21:
            if (r25 == true) goto L25;
            if (r2 == true) goto L25;
            k();
            return;
        L25:
            int r26 = (int) r22.getCurrVelocity();
            if (r2 == false) goto L28;
            r26 = -r26;
        L28:
            r22.abortAnimation();
            h(r26);
            return;
        L17:
            r25 = false;
            goto L18
        L29:
            this.d.invalidate();
            goto L64
        L32:
            if (this.a.isFinished() == false) goto L34;
        }
    }

    @TargetApi(14)
    class h extends androidx.core.view.a {
        final /* synthetic */ AbsHListView a;

        h(AbsHListView r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View r3, androidx.core.view.accessibility.j r4) {
            super.onInitializeAccessibilityNodeInfo(r3, r4);
            int r5 = this.a.j(r3);
            ListAdapter r0 = this.a.getAdapter();
            if (r5 == (-1)) goto L22;
            if (r0 != null) goto L7;
            return;
        L7:
            if (this.a.isEnabled() == true) goto L9;
            return;
        L9:
            if (r0.isEnabled(r5) == true) goto L12;
            return;
        L12:
            if (r5 != this.a.getSelectedItemPosition()) goto L14;
            r4.A0(true);
            int r6 = 8;
        L15:
            r4.a(r6);
            if (this.a.isClickable() == false) goto L19;
            r4.a(16);
            r4.e0(true);
        L19:
            if (this.a.isLongClickable() == false) goto L24;
            r4.a(32);
            r4.p0(true);
            return;
        L24:
            return;
        L14:
            r6 = 4;
            goto L15
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View r7, int r8, Bundle r9) {
            if (super.performAccessibilityAction(r7, r8, r9) == false) goto L5;
            return true;
        L5:
            int r10 = this.a.j(r7);
            ListAdapter r1 = this.a.getAdapter();
            if (r10 == (-1)) goto L42;
            if (r1 == null) goto L42;
            if (this.a.isEnabled() == false) goto L42;
            if (r1.isEnabled(r10) == false) goto L42;
            long r4 = this.a.i(r10);
            if (r8 == 4) goto L39;
            if (r8 == 8) goto L34;
            if (r8 == 16) goto L29;
            if (r8 == 32) goto L24;
            return false;
        L24:
            if (this.a.isLongClickable() == true) goto L26;
            return false;
        L26:
            return this.a.o0(r7, r10, r4);
        L29:
            if (this.a.isClickable() == true) goto L31;
            return false;
        L31:
            return this.a.o(r7, r10, r4);
        L34:
            if (this.a.getSelectedItemPosition() != r10) goto L37;
            this.a.setSelection(-1);
            return true;
        L37:
            return false;
        L39:
            if (this.a.getSelectedItemPosition() == r10) goto L42;
            this.a.setSelection(r10);
            return true;
        L42:
            return false;
        }
    }

    public interface i {
        void a(AbsHListView r1, int r2);

        void b(AbsHListView r1, int r2, int r3, int r4);
    }

    private class j extends n implements Runnable {
        int c;
        final /* synthetic */ AbsHListView d;

        private j(AbsHListView r2) {
            this.d = r2;
            super(r2, null);
        }

        /* synthetic */ j(AbsHListView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsHListView r0 = this.d;
            if (r0.n == false) goto L5;
            return;
        L5:
            ListAdapter r1 = r0.f881J;
            int r2 = this.c;
            if (r1 != null) goto L8;
            return;
        L8:
            if (r0.t > 0) goto L10;
            return;
        L10:
            if (r2 != (-1)) goto L12;
            return;
        L12:
            if (r2 < r1.getCount()) goto L14;
            return;
        L14:
            if (b() == false) goto L23;
            AbsHListView r3 = this.d;
            View r4 = r3.getChildAt(r2 - r3.a);
            if (r4 == null) goto L24;
            this.d.o(r4, r2, r1.getItemId(r2));
            return;
        L24:
            return;
        }
    }

    public class k {
        private l a;
        private int b;
        private View[] c;
        private ArrayList<View>[] d;
        private int e;
        private ArrayList<View> f;
        private ArrayList<View> g;
        private androidx.collection.i<View> h;
        final /* synthetic */ AbsHListView i;

        public k(AbsHListView r1) {
            this.i = r1;
            this.c = new View[0];
        }

        static /* synthetic */ l a(k r0, l r1) {
            r0.a = r1;
            return r1;
        }

        @SuppressLint({"NewApi"})
        private void j() {
            int r0 = this.c.length;
            int r1 = this.e;
            ArrayList<View>[] r2 = this.d;
            int r3 = 0;
            int r4 = 0;
        L3:
            if (r4 >= r1) goto L9;
            ArrayList<View> r5 = r2[r4];
            int r6 = r5.size();
            int r7 = r6 - r0;
            int r8 = r6 - 1;
            int r9 = 0;
        L5:
            if (r9 >= r7) goto L7;
            AbsHListView.I(this.i, r5.remove(r8), false);
            r9 = r9 + 1;
            r8 = r8 - 1;
            goto L5
        L7:
            r4 = r4 + 1;
            goto L3
        L9:
            if (this.h != null) goto L11;
            return;
        L11:
            if (r3 >= this.h.o()) goto L22;
            if (this.h.p(r3).hasTransientState() == true) goto L15;
            this.h.n(r3);
            r3 = r3 - 1;
        L15:
            r3 = r3 + 1;
            goto L11
        }

        @SuppressLint({"NewApi"})
        public void b(View r4, int r5) {
            LayoutParams r0 = (LayoutParams) r4.getLayoutParams();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.d = r5;
            int r1 = r0.a;
            boolean r2 = r4.hasTransientState();
            if (o(r1) == false) goto L18;
            if (r2 == true) goto L18;
            r4.onStartTemporaryDetach();
            if (this.e != 1) goto L12;
            ArrayList<View> r6 = this.f;
        L13:
            r6.add(r4);
            r4.setAccessibilityDelegate(null);
            l r7 = this.a;
            if (r7 == null) goto L30;
            r7.onMovedToScrapHeap(r4);
            return;
        L30:
            return;
        L12:
            r6 = this.d[r1];
        L18:
            if (r1 != (-2)) goto L21;
            if (r2 == true) goto L21;
        L24:
            if (r2 == true) goto L26;
            return;
        L26:
            if (this.h != null) goto L28;
            this.h = new androidx.collection.i();
        L28:
            r4.onStartTemporaryDetach();
            this.h.l(r5, r4);
            return;
        L21:
            if (this.g != null) goto L23;
            this.g = new ArrayList();
        L23:
            this.g.add(r4);
            goto L24
        }

        public void c() {
            int r0 = this.e;
            if (r0 != 1) goto L7;
            ArrayList<View> r1 = this.f;
            int r2 = r1.size();
            int r3 = 0;
        L5:
            if (r3 >= r2) goto L13;
            AbsHListView.E(this.i, r1.remove((r2 - 1) - r3), false);
            r3 = r3 + 1;
        L13:
            androidx.collection.i<View> r4 = this.h;
            if (r4 == null) goto L20;
            r4.c();
            return;
        L20:
            return;
        L7:
            int r5 = 0;
        L8:
            if (r5 >= r0) goto L13;
            ArrayList<View> r6 = this.d[r5];
            int r7 = r6.size();
            int r8 = 0;
        L10:
            if (r8 >= r7) goto L12;
            AbsHListView.F(this.i, r6.remove((r7 - 1) - r8), false);
            r8 = r8 + 1;
            goto L10
        L12:
            r5 = r5 + 1;
            goto L8
        }

        void d() {
            androidx.collection.i<View> r0 = this.h;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        public void e(int r5, int r6) {
            if (this.c.length >= r5) goto L5;
            this.c = new View[r5];
        L5:
            this.b = r6;
            View[] r7 = this.c;
            int r0 = 0;
        L6:
            if (r0 >= r5) goto L13;
            View r1 = this.i.getChildAt(r0);
            LayoutParams r2 = (LayoutParams) r1.getLayoutParams();
            if (r2 == null) goto L12;
            if (r2.a == (-2)) goto L12;
            r7[r0] = r1;
        L12:
            r0 = r0 + 1;
            goto L6
        }

        public View f(int r4) {
            int r5 = r4 - this.b;
            View[] r0 = this.c;
            if (r5 >= 0) goto L5;
        L8:
            return null;
        L5:
            if (r5 >= r0.length) goto L8;
            View r2 = r0[r5];
            r0[r5] = null;
            return r2;
        }

        View g(int r4) {
            if (this.e != 1) goto L7;
            ArrayList<View> r0 = this.f;
        L6:
            return AbsHListView.z0(r0, r4);
        L7:
            int r1 = this.i.f881J.getItemViewType(r4);
            if (r1 < 0) goto L12;
            ArrayList<View>[] r2 = this.d;
            if (r1 >= r2.length) goto L14;
            r0 = r2[r1];
            goto L6
        L14:
            return null;
        L12:
            return null;
        }

        View h(int r3) {
            androidx.collection.i<View> r0 = this.h;
            if (r0 != null) goto L5;
            return null;
        L5:
            int r4 = r0.i(r3);
            if (r4 >= 0) goto L8;
            return null;
        L8:
            View r1 = this.h.p(r4);
            this.h.n(r4);
            return r1;
        }

        public void i() {
            int r0 = this.e;
            int r1 = 0;
            if (r0 != 1) goto L7;
            ArrayList<View> r2 = this.f;
            int r3 = r2.size();
            int r4 = 0;
        L5:
            if (r4 >= r3) goto L13;
            r2.get(r4).forceLayout();
            r4 = r4 + 1;
        L13:
            androidx.collection.i<View> r5 = this.h;
            if (r5 == null) goto L18;
            int r6 = r5.o();
        L16:
            if (r1 >= r6) goto L23;
            this.h.p(r1).forceLayout();
            r1 = r1 + 1;
            goto L16
        L23:
            return;
        L18:
            return;
        L7:
            int r7 = 0;
        L8:
            if (r7 >= r0) goto L13;
            ArrayList<View> r8 = this.d[r7];
            int r9 = r8.size();
            int r10 = 0;
        L10:
            if (r10 >= r9) goto L12;
            r8.get(r10).forceLayout();
            r10 = r10 + 1;
            goto L10
        L12:
            r7 = r7 + 1;
            goto L8
        }

        public void k() {
            ArrayList<View> r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = r0.size();
            int r2 = 0;
        L6:
            if (r2 >= r1) goto L8;
            AbsHListView.G(this.i, this.g.get(r2), false);
            r2 = r2 + 1;
            goto L6
        L8:
            this.g.clear();
        }

        @SuppressLint({"NewApi"})
        public void l() {
            View[] r0 = this.c;
            if (this.a == null) goto L5;
            boolean r1 = true;
        L7:
            if (this.e <= 1) goto L9;
            boolean r4 = true;
        L10:
            ArrayList<View> r5 = this.f;
            int r6 = r0.length - 1;
        L11:
            if (r6 < 0) goto L33;
            View r3 = r0[r6];
            if (r3 == null) goto L32;
            LayoutParams r7 = (LayoutParams) r3.getLayoutParams();
            int r8 = r7.a;
            r0[r6] = null;
            boolean r10 = r3.hasTransientState();
            if (o(r8) == false) goto L24;
            if (r10 == true) goto L24;
            if (r4 == false) goto L20;
            r5 = this.d[r8];
        L20:
            r3.onStartTemporaryDetach();
            r7.d = this.b + r6;
            r5.add(r3);
            r3.setAccessibilityDelegate(null);
            if (r1 == false) goto L32;
            this.a.onMovedToScrapHeap(r3);
        L24:
            if (r8 != (-2)) goto L26;
            if (r10 == true) goto L26;
        L27:
            if (r10 == false) goto L32;
            if (this.h != null) goto L31;
            this.h = new androidx.collection.i();
        L31:
            this.h.l(this.b + r6, r3);
        L26:
            AbsHListView.H(this.i, r3, false);
        L32:
            r6 = r6 - 1;
            goto L11
        L33:
            j();
            return;
        L9:
            r4 = false;
            goto L10
        L5:
            r1 = false;
            goto L7
        }

        void m(int r8) {
            int r0 = this.e;
            int r1 = 0;
            if (r0 != 1) goto L7;
            ArrayList<View> r2 = this.f;
            int r3 = r2.size();
            int r4 = 0;
        L5:
            if (r4 >= r3) goto L13;
            r2.get(r4).setDrawingCacheBackgroundColor(r8);
            r4 = r4 + 1;
        L13:
            View[] r5 = this.c;
            int r6 = r5.length;
        L14:
            if (r1 >= r6) goto L19;
            View r7 = r5[r1];
            if (r7 == null) goto L18;
            r7.setDrawingCacheBackgroundColor(r8);
        L18:
            r1 = r1 + 1;
            goto L14
        L19:
            return;
        L7:
            int r9 = 0;
        L8:
            if (r9 >= r0) goto L13;
            ArrayList<View> r10 = this.d[r9];
            int r11 = r10.size();
            int r12 = 0;
        L10:
            if (r12 >= r11) goto L12;
            r10.get(r12).setDrawingCacheBackgroundColor(r8);
            r12 = r12 + 1;
            goto L10
        L12:
            r9 = r9 + 1;
            goto L8
        }

        public void n(int r5) {
            if (r5 < 1) goto L10;
            ArrayList<View>[] r0 = new ArrayList[r5];
            int r2 = 0;
        L5:
            if (r2 >= r5) goto L7;
            r0[r2] = new ArrayList();
            r2 = r2 + 1;
            goto L5
        L7:
            this.e = r5;
            this.f = r0[0];
            this.d = r0;
            return;
        L10:
            throw new IllegalArgumentException("Can't have a viewTypeCount < 1");
        }

        public boolean o(int r1) {
            if (r1 < 0) goto L4;
            return true;
        L4:
            return false;
        }
    }

    public interface l {
        void onMovedToScrapHeap(View r1);
    }

    public interface m {
        void adjustListItemSelectionBounds(Rect r1);
    }

    private class n {
        private int a;
        final /* synthetic */ AbsHListView b;

        private n(AbsHListView r1) {
            this.b = r1;
        }

        /* synthetic */ n(AbsHListView r1, a r2) {
            this(r1);
        }

        public void a() {
            this.a = AbsHListView.A(this.b);
        }

        public boolean b() {
            if (this.b.hasWindowFocus() == true) goto L5;
        L7:
            return false;
        L5:
            if (AbsHListView.J(this.b) != this.a) goto L7;
            return true;
        }
    }

    static {
        f1 = new LinearInterpolator();
        g1 = new int[]{0};
    }

    public AbsHListView(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.hlv_absHListViewStyle);
    }

    public AbsHListView(Context r8, AttributeSet r9, int r10) {
        super(r8, r9, r10);
        this.N = -1;
        this.O = new Rect();
        this.P = new k(this);
        boolean r1 = false;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = new Rect();
        this.V = 0;
        this.i0 = -1;
        this.n0 = 0;
        boolean r2 = true;
        this.r0 = true;
        this.t0 = -1;
        Drawable r3 = null;
        this.u0 = null;
        this.w0 = -1;
        this.F0 = 0;
        this.L0 = 1.0f;
        this.M0 = new boolean[1];
        this.N0 = -1;
        this.U0 = 0;
        d0();
        TypedArray r11 = r8.getTheme().obtainStyledAttributes(r9, new int[]{android.R.attr.listSelector, android.R.attr.drawSelectorOnTop, android.R.attr.scrollingCache, android.R.attr.cacheColorHint, android.R.attr.choiceMode, android.R.attr.smoothScrollbar, R.attr.hlv_stackFromRight, R.attr.hlv_transcriptMode}, r10, 0);
        if (r11 == null) goto L5;
        r3 = r11.getDrawable(0);
        boolean r12 = r11.getBoolean(1, false);
        boolean r13 = r11.getBoolean(6, false);
        boolean r0 = r11.getBoolean(2, true);
        int r4 = r11.getInt(7, 0);
        int r5 = r11.getColor(3, 0);
        boolean r6 = r11.getBoolean(5, true);
        int r7 = r11.getInt(4, 0);
        r11.recycle();
        int r14 = r7;
        r1 = r12;
        boolean r15 = r6;
        r2 = r0;
    L6:
        if (r3 == null) goto L8;
        setSelector(r3);
    L8:
        this.L = r1;
        setStackFromRight(r13);
        setScrollingCacheEnabled(r2);
        setTranscriptMode(r4);
        setCacheColorHint(r5);
        setSmoothScrollbarEnabled(r15);
        setChoiceMode(r14);
        return;
    L5:
        r14 = 0;
        r15 = true;
        r13 = false;
        r4 = 0;
        r5 = 0;
        goto L6
    }

    static /* synthetic */ int A(AbsHListView r0) {
        return r0.getWindowAttachCount();
    }

    private void A0(int r21) {
        int r12 = r21 - this.g0;
        int r0 = r12 - this.k0;
        int r1 = this.j0;
        if (r1 == Integer.MIN_VALUE) goto L5;
        int r2 = r21 - r1;
    L6:
        int r3 = this.i0;
        if (r3 != 3) goto L53;
        if (r21 != r1) goto L10;
        return;
    L10:
        if (Math.abs(r12) <= this.G0) goto L14;
        ViewParent r4 = getParent();
        if (r4 == null) goto L14;
        r4.requestDisallowInterceptTouchEvent(true);
    L14:
        int r5 = this.d0;
        if (r5 < 0) goto L17;
        int r6 = r5 - this.a;
    L18:
        View r7 = getChildAt(r6);
        if (r7 == null) goto L21;
        int r8 = r7.getLeft();
    L22:
        if (r2 == 0) goto L24;
        boolean r9 = I0(r0, r2);
    L25:
        View r10 = getChildAt(r6);
        if (r10 == null) goto L51;
        int r11 = r10.getLeft();
        if (r9 == false) goto L50;
        int r14 = (-r2) - (r11 - r8);
        overScrollBy(r14, 0, getScrollX(), 0, 0, 0, this.O0, 0, true);
        if (Math.abs(this.O0) != Math.abs(getScrollX())) goto L34;
        VelocityTracker r13 = this.l0;
        if (r13 == null) goto L34;
        r13.clear();
    L34:
        int r15 = getOverScrollMode();
        if (r15 == 0) goto L39;
        if (r15 != 1) goto L50;
        if (R() == true) goto L50;
    L39:
        this.U0 = 0;
        this.i0 = 5;
        if (r12 <= 0) goto L46;
        this.Q0.h(r14 / getWidth());
        if (this.R0.e() == true) goto L45;
        androidx.core.widget.h r16 = this.R0;
    L44:
        r16.j();
    L45:
        invalidate();
        goto L50
    L46:
        if (r12 >= 0) goto L50;
        this.R0.h(r14 / getWidth());
        if (this.Q0.e() == true) goto L45;
        r16 = this.Q0;
    L50:
        this.g0 = r21;
    L51:
        this.j0 = r21;
        return;
    L24:
        r9 = false;
        goto L25
    L21:
        r8 = 0;
        goto L22
    L17:
        r6 = getChildCount() / 2;
        goto L18
    L53:
        if (r3 != 5) goto L100;
        if (r21 == r1) goto L101;
        int r17 = getScrollX();
        int r18 = r17 - r2;
        if (r21 <= this.j0) goto L58;
        int r19 = 1;
    L60:
        if (this.U0 != 0) goto L62;
        this.U0 = r19;
    L62:
        int r20 = -r2;
        if (r18 >= 0) goto L65;
        if (r17 < 0) goto L65;
    L67:
        int r22 = -r17;
        int r23 = r2 + r22;
        int r24 = r22;
    L69:
        if (r24 == 0) goto L85;
        int r110 = r23;
        int r111 = r24;
        int r112 = r19;
        overScrollBy(r24, 0, getScrollX(), 0, 0, 0, this.O0, 0, true);
        int r25 = getOverScrollMode();
        if (r25 == 0) goto L75;
        if (r25 == 1) goto L74;
    L86:
        if (r110 != 0) goto L88;
    L96:
        this.j0 = r21;
        this.U0 = r112;
        return;
    L88:
        if (getScrollX() == 0) goto L90;
        int r26 = 0;
        setScrollX(0);
        g0();
    L91:
        I0(r110, r110);
        this.i0 = 3;
        int r27 = W(r21);
        this.k0 = r26;
        View r28 = getChildAt(r27 - this.a);
        if (r28 == null) goto L94;
        int r29 = r28.getLeft();
    L95:
        this.e0 = r29;
        this.g0 = r21;
        this.d0 = r27;
        goto L96
    L94:
        r29 = 0;
        goto L95
    L90:
        r26 = 0;
        goto L91
    L74:
        if (R() == true) goto L86;
    L75:
        if (r12 <= 0) goto L81;
        this.Q0.h(r111 / getWidth());
        if (this.R0.e() == true) goto L80;
        androidx.core.widget.h r30 = this.R0;
    L79:
        r30.j();
    L80:
        invalidate();
        goto L86
    L81:
        if (r12 >= 0) goto L86;
        this.R0.h(r111 / getWidth());
        if (this.Q0.e() == true) goto L80;
        r30 = this.Q0;
        goto L79
    L85:
        r110 = r23;
        r112 = r19;
    L65:
        if (r18 <= 0) goto L68;
        if (r17 <= 0) goto L67;
    L68:
        r24 = r20;
        r23 = 0;
        goto L69
    L58:
        r19 = -1;
        goto L60
    L101:
        return;
    L100:
        return;
    L5:
        r2 = r0;
        goto L6
    }

    static /* synthetic */ boolean B(AbsHListView r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9) {
        return r0.overScrollBy(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ void C(AbsHListView r0, boolean r1) {
        r0.setChildrenDrawnWithCacheEnabled(r1);
    }

    static /* synthetic */ void D(AbsHListView r0, boolean r1) {
        r0.setChildrenDrawingCacheEnabled(r1);
    }

    static /* synthetic */ void E(AbsHListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    static /* synthetic */ void F(AbsHListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    static /* synthetic */ void G(AbsHListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    private boolean G0(int r7) {
        int r0 = r7 - this.g0;
        int r1 = Math.abs(r0);
        if (getScrollX() == 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
    L11:
        T();
        if (r2 == false) goto L14;
        this.i0 = 5;
        this.k0 = 0;
    L19:
        Handler r3 = getHandler();
        if (r3 == null) goto L22;
        r3.removeCallbacks(this.x0);
    L22:
        setPressed(false);
        View r4 = getChildAt(this.d0 - this.a);
        if (r4 == null) goto L25;
        r4.setPressed(false);
    L25:
        u0(1);
        ViewParent r5 = getParent();
        if (r5 == null) goto L28;
        r5.requestDisallowInterceptTouchEvent(true);
    L28:
        A0(r7);
        return true;
    L14:
        this.i0 = 3;
        if (r0 <= 0) goto L17;
        int r6 = this.G0;
    L18:
        this.k0 = r6;
        goto L19
    L17:
        r6 = -this.G0;
        goto L18
    L8:
        if (r1 > this.G0) goto L11;
        return false;
    L5:
        r2 = false;
        goto L6
    }

    static /* synthetic */ void H(AbsHListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    static /* synthetic */ void I(AbsHListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    static /* synthetic */ int J(AbsHListView r0) {
        return r0.getWindowAttachCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void J0() {
        int r0 = this.a;
        int r1 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        View r3 = getChildAt(r2);
        int r4 = r0 + r2;
        if ((r3 instanceof Checkable) == false) goto L7;
        ((Checkable) r3).setChecked(this.F.h(r4, Boolean.FALSE).booleanValue());
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        r3.setActivated(this.F.h(r4, Boolean.FALSE).booleanValue());
        goto L8
    }

    static /* synthetic */ e K(AbsHListView r0) {
        return r0.x0;
    }

    static /* synthetic */ e L(AbsHListView r0, e r1) {
        r0.x0 = r1;
        return r1;
    }

    static /* synthetic */ int M(AbsHListView r0) {
        return r0.N0;
    }

    private void M0() {
        setSelector(getResources().getDrawable(android.R.drawable.list_selector_background));
    }

    static /* synthetic */ VelocityTracker N(AbsHListView r0) {
        return r0.l0;
    }

    private void P() {
        if (isHardwareAccelerated() == false) goto L5;
        return;
    L5:
        if (this.H0 != null) goto L7;
        this.H0 = new b(this);
    L7:
        post(this.H0);
    }

    private boolean R() {
        int r0 = getChildCount();
        if (r0 != 0) goto L6;
        return true;
    L6:
        if (r0 == this.t) goto L9;
        return false;
    L9:
        if (getChildAt(0).getLeft() >= this.U.left) goto L11;
    L13:
        return false;
    L11:
        if (getChildAt(r0 - 1).getRight() > (getWidth() - this.U.right)) goto L13;
        return true;
    }

    private void T() {
        if (this.p0 == true) goto L5;
        return;
    L5:
        if (this.b0 == false) goto L7;
        return;
    L7:
        if (isHardwareAccelerated() == true) goto L12;
        setChildrenDrawnWithCacheEnabled(true);
        setChildrenDrawingCacheEnabled(true);
        this.c0 = true;
        this.b0 = true;
        return;
    }

    private void U(Canvas r3) {
        if (this.O.isEmpty() == true) goto L6;
        Drawable r0 = this.M;
        r0.setBounds(this.O);
        r0.draw(r3);
        return;
    }

    private void Y() {
        androidx.core.widget.h r0 = this.Q0;
        if (r0 == null) goto L6;
        r0.c();
        this.R0.c();
        return;
    }

    public static int a0(Rect r3, Rect r4, int r5) {
        if (r5 == 1) goto L19;
        if (r5 == 2) goto L19;
        if (r5 != 17) goto L8;
        int r6 = r3.left;
        int r0 = r3.top;
        int r7 = (r3.height() / 2) + r0;
        int r1 = r4.right;
    L20:
        int r2 = r4.top;
        int r8 = (r4.height() / 2) + r2;
    L21:
        int r9 = r1 - r6;
        int r10 = r8 - r7;
        return (r10 * r10) + (r9 * r9);
    L8:
        if (r5 != 33) goto L10;
        r6 = r3.left + (r3.width() / 2);
        r7 = r3.top;
        r1 = r4.left + (r4.width() / 2);
        r8 = r4.bottom;
        goto L21
    L10:
        if (r5 != 66) goto L12;
        r6 = r3.right;
        int r11 = r3.top;
        r7 = (r3.height() / 2) + r11;
        r1 = r4.left;
        goto L20
    L12:
        if (r5 != 130) goto L15;
        r6 = r3.left + (r3.width() / 2);
        r7 = r3.bottom;
        r1 = r4.left + (r4.width() / 2);
        r8 = r4.top;
        goto L21
    L15:
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT, FOCUS_FORWARD, FOCUS_BACKWARD}.");
    L19:
        r6 = r3.right + (r3.width() / 2);
        int r12 = r3.top;
        r7 = (r3.height() / 2) + r12;
        r1 = r4.left + (r4.width() / 2);
        goto L20
    }

    private void d0() {
        setClickable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setAlwaysDrawnWithCacheEnabled(false);
        setScrollingCacheEnabled(true);
        ViewConfiguration r0 = ViewConfiguration.get(getContext());
        this.G0 = r0.getScaledTouchSlop();
        this.J0 = r0.getScaledMinimumFlingVelocity();
        this.K0 = r0.getScaledMaximumFlingVelocity();
        this.O0 = r0.getScaledOverscrollDistance();
        this.P0 = r0.getScaledOverflingDistance();
    }

    private void e0() {
        VelocityTracker r0 = this.l0;
        if (r0 != null) goto L5;
        this.l0 = VelocityTracker.obtain();
        return;
    L5:
        r0.clear();
    }

    private void f0() {
        if (this.l0 != null) goto L6;
        this.l0 = VelocityTracker.obtain();
        return;
    }

    private void m0(MotionEvent r4) {
        int r0 = (r4.getAction() & 65280) >> 8;
        if (r4.getPointerId(r0) == this.N0) goto L5;
        return;
    L5:
        if (r0 != 0) goto L7;
        int r1 = 1;
    L8:
        this.g0 = (int) r4.getX(r1);
        this.h0 = (int) r4.getY(r1);
        this.k0 = 0;
        this.N0 = r4.getPointerId(r1);
        return;
    L7:
        r1 = 0;
        goto L8
    }

    private void q0(int r3, int r4, int r5, int r6) {
        this.O.set(r3 - this.Q, r4 - this.R, r5 + this.S, r6 + this.T);
    }

    static /* synthetic */ int s(AbsHListView r0) {
        return r0.K0;
    }

    static /* synthetic */ int t(AbsHListView r0) {
        return r0.J0;
    }

    private void t0() {
        VelocityTracker r0 = this.l0;
        if (r0 == null) goto L6;
        r0.recycle();
        this.l0 = null;
        return;
    }

    static /* synthetic */ boolean u(AbsHListView r0) {
        return r0.R();
    }

    static /* synthetic */ androidx.core.widget.h v(AbsHListView r0) {
        return r0.Q0;
    }

    static /* synthetic */ androidx.core.widget.h w(AbsHListView r0) {
        return r0.R0;
    }

    static /* synthetic */ void x(AbsHListView r0) {
        r0.P();
    }

    static /* synthetic */ boolean y(AbsHListView r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9) {
        return r0.overScrollBy(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ boolean z(AbsHListView r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9) {
        return r0.overScrollBy(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static View z0(ArrayList<View> r4, int r5) {
        int r0 = r4.size();
        if (r0 <= 0) goto L13;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L12;
        View r2 = r4.get(r1);
        if (((LayoutParams) r2.getLayoutParams()).d == r5) goto L8;
        r1 = r1 + 1;
        goto L5
    L8:
        r4.remove(r1);
        return r2;
    L12:
        return r4.remove(r0 - 1);
    L13:
        return null;
    }

    protected void B0(int r1, int r2) {
    }

    protected boolean C0() {
        if (hasFocus() == false) goto L7;
        if (isInTouchMode() == true) goto L7;
    L8:
        return true;
    L7:
        if (H0() == true) goto L8;
        return false;
    }

    public boolean D0(float r5, float r6, int r7) {
        int r0 = p0((int) r5, (int) r6);
        if (r0 == (-1)) goto L9;
        long r1 = this.f881J.getItemId(r0);
        View r3 = getChildAt(r0 - this.a);
        if (r3 == null) goto L9;
        this.u0 = S(r3, r0, r1);
        return super.showContextMenuForChild(this);
    L9:
        return D0(r5, r6, r7);
    }

    public void E0(int r2, int r3) {
        F0(r2, r3, false);
    }

    public void F0(int r7, int r8, boolean r9) {
        if (this.m0 != null) goto L5;
        this.m0 = new g(this);
    L5:
        int r0 = this.a;
        int r1 = getChildCount();
        int r2 = r0 + r1;
        int r3 = getPaddingLeft();
        int r4 = getWidth() - getPaddingRight();
        if (r7 != 0) goto L8;
    L21:
        this.m0.d();
        return;
    L8:
        if (this.t == 0) goto L21;
        if (r1 == 0) goto L21;
        if (r0 != 0) goto L15;
        if (getChildAt(0).getLeft() != r3) goto L15;
        if (r7 < 0) goto L21;
    L15:
        if (r2 == this.t) goto L17;
    L20:
        u0(2);
        this.m0.j(r7, r8, r9);
        return;
    L17:
        if (getChildAt(r1 - 1).getRight() != r4) goto L20;
        if (r7 <= 0) goto L20;
        goto L20
    }

    boolean H0() {
        int r0 = this.i0;
        if (r0 != 1) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 2) goto L8;
        return false;
    }

    boolean I0(int r19, int r20) {
        int r3 = getChildCount();
        if (r3 != 0) goto L5;
        return true;
    L5:
        int r6 = getChildAt(0).getLeft();
        int r7 = r3 - 1;
        int r8 = getChildAt(r7).getRight();
        Rect r9 = this.U;
        int r10 = 0 - r6;
        int r11 = r8 - (getWidth() - 0);
        int r12 = (getWidth() - getPaddingRight()) - getPaddingLeft();
        int r13 = r12 - 1;
        if (r19 >= 0) goto L8;
        int r1 = Math.max(-r13, r19);
    L9:
        int r14 = r12 - 1;
        if (r20 >= 0) goto L12;
        int r2 = Math.max(-r14, r20);
    L13:
        int r15 = this.a;
        if (r15 != 0) goto L16;
        int r16 = r6 - r9.left;
    L17:
        this.S0 = r16;
        int r17 = r15 + r3;
        int r18 = this.t;
        if (r17 != r18) goto L20;
        int r110 = r9.right + r8;
    L21:
        this.T0 = r110;
        if (r15 == 0) goto L24;
    L27:
        boolean r21 = false;
    L28:
        if (r17 == r18) goto L30;
    L33:
        boolean r22 = false;
    L34:
        if (r21 == true) goto L101;
        if (r22 == true) goto L101;
        if (r2 >= 0) goto L39;
        boolean r23 = true;
    L40:
        boolean r24 = isInTouchMode();
        if (r24 == false) goto L43;
        c0();
    L43:
        int r25 = getHeaderViewsCount();
        int r111 = this.t - getFooterViewsCount();
        if (r23 == false) goto L57;
        int r26 = -r2;
        int r112 = 0;
        int r113 = 0;
    L46:
        if (r112 >= r3) goto L56;
        View r5 = getChildAt(r112);
        if (r5.getRight() >= r26) goto L56;
        r113 = r113 + 1;
        int r4 = r15 + r112;
        if (r4 < r25) goto L55;
        if (r4 >= r111) goto L55;
        this.P.b(r5, r4);
    L55:
        r112 = r112 + 1;
        r3 = r3;
    L56:
        int r27 = 0;
    L67:
        this.f0 = this.e0 + r1;
        this.B = true;
        if (r113 <= 0) goto L71;
        detachViewsFromParent(r27, r113);
        this.P.k();
    L71:
        if (awakenScrollBars() == true) goto L73;
        invalidate();
    L73:
        l0(r2);
        if (r23 == false) goto L76;
        this.a += r113;
    L76:
        int r28 = Math.abs(r2);
        if (r10 < r28) goto L79;
        if (r11 < r28) goto L79;
    L80:
        int r29 = -1;
        if (r24 == true) goto L90;
        int r30 = this.q;
        if (r30 == (-1)) goto L90;
        int r31 = r30 - this.a;
        if (r31 >= 0) goto L87;
    L98:
        this.B = false;
        h0();
        return false;
    L87:
        if (r31 >= getChildCount()) goto L98;
        r29 = this.q;
    L89:
        r0(r29, getChildAt(r31));
    L90:
        int r32 = this.N;
        if (r32 == (-1)) goto L97;
        r31 = r32 - this.a;
        if (r31 < 0) goto L98;
        if (r31 >= getChildCount()) goto L98;
    L97:
        this.O.setEmpty();
    L79:
        V(r23);
        goto L80
    L57:
        int r33 = getWidth() - r2;
        r27 = 0;
        r113 = 0;
    L58:
        if (r7 < 0) goto L67;
        View r34 = getChildAt(r7);
        if (r34.getLeft() <= r33) goto L67;
        r113 = r113 + 1;
        int r35 = r15 + r7;
        if (r35 < r25) goto L66;
        if (r35 >= r111) goto L66;
        this.P.b(r34, r35);
    L66:
        int r114 = r7;
        r7 = r7 - 1;
        r27 = r114;
        goto L58
    L39:
        r23 = false;
    L101:
        if (r2 == 0) goto L103;
        return true;
    L103:
        return false;
    L30:
        if (r8 > (getWidth() - r9.right)) goto L33;
        if (r2 > 0) goto L33;
        r22 = true;
        goto L34
    L24:
        if (r6 < r9.left) goto L27;
        if (r2 < 0) goto L27;
        r21 = true;
        goto L28
    L20:
        r110 = this.T0 + r2;
        goto L21
    L16:
        r16 = this.S0 + r2;
        goto L17
    L12:
        r2 = Math.min(r14, r20);
        goto L13
    L8:
        r1 = Math.min(r13, r19);
        goto L9
    }

    protected void K0() {
        int r1 = 4;
        boolean r2 = true;
        if (this.W == null) goto L21;
        if (this.a <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
    L15:
        View r4 = this.W;
        if (r0 == false) goto L18;
        int r3 = 0;
    L19:
        r4.setVisibility(r3);
        goto L21
    L18:
        r3 = 4;
        goto L19
    L10:
        if (getChildCount() <= 0) goto L15;
        if (getChildAt(0).getLeft() >= this.U.left) goto L14;
        r0 = true;
        goto L15
    L14:
        r0 = false;
        goto L15
    L7:
        r0 = false;
    L21:
        if (this.a0 == null) goto L38;
        int r5 = getChildCount();
        if ((this.a + r5) >= this.t) goto L25;
        boolean r6 = true;
    L26:
        if (r6 == true) goto L33;
        if (r5 <= 0) goto L33;
        if (getChildAt(r5 - 1).getRight() > (getRight() - this.U.right)) goto L32;
        r2 = false;
    L32:
        r6 = r2;
    L33:
        View r7 = this.a0;
        if (r6 == false) goto L36;
        r1 = 0;
    L36:
        r7.setVisibility(r1);
        return;
    L25:
        r6 = false;
        goto L26
    }

    void L0() {
        if (this.M != null) goto L5;
        return;
    L5:
        if (C0() == false) goto L7;
        this.M.setState(getDrawableState());
        return;
    L7:
        this.M.setState(g1);
    }

    public void O() {
        androidx.collection.i<Boolean> r0 = this.F;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        androidx.collection.e<Integer> r1 = this.G;
        if (r1 == null) goto L8;
        r1.c();
    L8:
        this.E = 0;
    }

    void Q() {
        this.F.c();
        int r1 = 0;
        boolean r2 = false;
    L4:
        if (r1 >= this.G.q()) goto L18;
        long r3 = this.G.l(r1);
        int r5 = this.G.r(r1).intValue();
        if (r3 == this.f881J.getItemId(r5)) goto L16;
        int r6 = Math.max(0, r5 - 20);
        int r7 = Math.min(r5 + 20, this.t);
    L8:
        if (r6 >= r7) goto L13;
        if (r3 == this.f881J.getItemId(r6)) goto L11;
        r6 = r6 + 1;
        goto L8
    L11:
        this.F.l(r6, Boolean.TRUE);
        this.G.p(r1, Integer.valueOf(r6));
        boolean r8 = true;
    L14:
        if (r8 == true) goto L17;
        this.G.g(r3);
        r1 = r1 - 1;
        this.E--;
        r2 = true;
    L17:
        r1 = r1 + 1;
        goto L4
    L13:
        r8 = false;
        goto L14
    L16:
        this.F.l(r5, Boolean.TRUE);
        goto L17
    L18:
        if (r2 == false) goto L29;
        Object r0 = this.D;
        if (r0 == null) goto L30;
        ((ActionMode) r0).invalidate();
        return;
    L30:
        return;
    }

    ContextMenu.ContextMenuInfo S(View r2, int r3, long r4) {
        return new AdapterView.b(r2, r3, r4);
    }

    protected abstract void V(boolean r1);

    protected int W(int r3) {
        int r0 = getChildCount();
        if (r0 != 0) goto L5;
        return -1;
    L5:
        int r4 = X(r3);
        if (r4 == (-1)) goto L9;
        return r4;
    L9:
        return (this.a + r0) - 1;
    }

    protected abstract int X(int r1);

    public LayoutParams Z(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> r7) {
        int r0 = getChildCount();
        int r1 = this.a;
        ListAdapter r2 = this.f881J;
        if (r2 != null) goto L5;
        return;
    L5:
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L11;
        View r4 = getChildAt(r3);
        if (r2.isEnabled(r1 + r3) == false) goto L10;
        r7.add(r4);
    L10:
        r4.addTouchables(r7);
        r3 = r3 + 1;
        goto L6
    }

    protected void b0() {
        int r0 = this.t;
        int r1 = this.c1;
        this.c1 = r0;
        if (this.C == 0) goto L9;
        ListAdapter r2 = this.f881J;
        if (r2 == null) goto L9;
        if (r2.hasStableIds() == false) goto L9;
        Q();
    L9:
        this.P.d();
        int r3 = 3;
        if (r0 <= 0) goto L71;
        if (this.g == false) goto L53;
        this.g = false;
        this.d1 = null;
        int r6 = this.C0;
        if (r6 != 2) goto L17;
        this.H = 3;
        return;
    L17:
        if (r6 == 1) goto L19;
    L32:
        int r4 = this.h;
        if (r4 == 0) goto L39;
        if (r4 != 1) goto L53;
        this.H = 5;
        this.c = Math.min(Math.max(0, this.c), r0 - 1);
        return;
    L39:
        if (isInTouchMode() == false) goto L42;
        this.H = 5;
        this.c = Math.min(Math.max(0, this.c), r0 - 1);
        return;
    L42:
        int r5 = g();
        if (r5 < 0) goto L53;
        if (m(r5, true) != r5) goto L53;
        this.c = r5;
        if (this.f != getWidth()) goto L49;
        this.H = 5;
    L50:
        setNextSelectedPositionInt(r5);
        return;
    L49:
        this.H = 2;
        goto L50
    L19:
        if (this.V0 == false) goto L22;
        this.V0 = false;
        this.H = 3;
        return;
    L22:
        int r7 = getChildCount();
        int r8 = getWidth() - getPaddingRight();
        View r9 = getChildAt(r7 - 1);
        if (r9 == null) goto L25;
        int r10 = r9.getBottom();
    L27:
        if ((this.a + r7) < r1) goto L31;
        if (r10 > r8) goto L31;
        this.H = 3;
        return;
    L31:
        awakenScrollBars();
        goto L32
    L25:
        r10 = r8;
    L53:
        if (isInTouchMode() == true) goto L68;
        int r11 = getSelectedItemPosition();
        if (r11 < r0) goto L57;
        r11 = r0 - 1;
    L57:
        if (r11 >= 0) goto L59;
        r11 = 0;
    L59:
        int r12 = m(r11, true);
        if (r12 < 0) goto L63;
        setNextSelectedPositionInt(r12);
        return;
    L63:
        int r13 = m(r11, false);
        if (r13 < 0) goto L71;
        setNextSelectedPositionInt(r13);
        return;
    L68:
        if (this.t0 < 0) goto L71;
        return;
    L71:
        if (this.o0 == true) goto L74;
        r3 = 1;
    L74:
        this.H = r3;
        this.q = -1;
        this.r = Long.MIN_VALUE;
        this.o = -1;
        this.p = Long.MIN_VALUE;
        this.g = false;
        this.d1 = null;
        this.N = -1;
        f();
    }

    protected void c0() {
        int r0 = this.q;
        if (r0 != (-1)) goto L5;
        return;
    L5:
        if (this.H == 4) goto L7;
        this.t0 = r0;
    L7:
        int r2 = this.o;
        if (r2 < 0) goto L11;
        if (r2 == r0) goto L11;
        this.t0 = r2;
    L11:
        setSelectedPositionInt(-1);
        setNextSelectedPositionInt(-1);
        this.n0 = 0;
    }

    @Override // android.view.View
    public boolean checkInputConnectionProxy(View r1) {
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // android.view.View
    protected int computeHorizontalScrollExtent() {
        int r0 = getChildCount();
        if (r0 > 0) goto L5;
        return 0;
    L5:
        if (this.r0 == false) goto L13;
        int r2 = r0 * 100;
        View r1 = getChildAt(0);
        int r4 = r1.getLeft();
        int r3 = r1.getWidth();
        if (r3 <= 0) goto L9;
        r2 = r2 + ((r4 * 100) / r3);
    L9:
        View r5 = getChildAt(r0 - 1);
        int r6 = r5.getRight();
        int r7 = r5.getWidth();
        if (r7 > 0) goto L12;
        return r2;
    L12:
        return r2 - (((r6 - getWidth()) * 100) / r7);
    L13:
        return 1;
    }

    @Override // android.view.View
    protected int computeHorizontalScrollOffset() {
        int r0 = this.a;
        int r1 = getChildCount();
        int r2 = 0;
        if (r0 < 0) goto L20;
        if (r1 <= 0) goto L20;
        if (this.r0 == false) goto L11;
        View r3 = getChildAt(0);
        int r4 = r3.getLeft();
        int r5 = r3.getWidth();
        if (r5 <= 0) goto L20;
        return Math.max(((r0 * 100) - ((r4 * 100) / r5)) + ((int) (((getScrollX() / getWidth()) * this.t) * 100.0f)), 0);
    L11:
        int r6 = this.t;
        if (r0 == 0) goto L19;
        if ((r0 + r1) != r6) goto L17;
        r2 = r6;
        goto L19
    L17:
        r2 = (r1 / 2) + r0;
    L19:
        return (int) (r0 + (r1 * (r2 / r6)));
    L20:
        return 0;
    }

    @Override // android.view.View
    protected int computeHorizontalScrollRange() {
        if (this.r0 == false) goto L8;
        int r0 = Math.max(this.t * 100, 0);
        if (getScrollX() != 0) goto L10;
        return r0;
    L10:
        return r0 + Math.abs((int) (((getScrollX() / getWidth()) * this.t) * 100.0f));
    L8:
        return this.t;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r2) {
        boolean r0 = this.L;
        if (r0 == true) goto L5;
        U(r2);
    L5:
        super.dispatchDraw(r2);
        if (r0 == false) goto L9;
        U(r2);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean r1) {
    }

    @Override // android.view.View
    public void draw(Canvas r7) {
        super.draw(r7);
        if (this.Q0 == null) goto L17;
        int r0 = getScrollX();
        if (this.Q0.e() == true) goto L11;
        int r1 = r7.save();
        Rect r2 = this.U;
        int r3 = r2.top + this.W0;
        int r4 = (getHeight() - r3) - (r2.bottom + this.X0);
        int r5 = Math.min(0, this.S0 + r0);
        r7.rotate(-90.0f);
        r7.translate((-getHeight()) + r3, r5);
        this.Q0.k(r4, r4);
        if (this.Q0.b(r7) == false) goto L9;
        invalidate();
    L9:
        r7.restoreToCount(r1);
    L11:
        if (this.R0.e() == true) goto L18;
        int r6 = r7.save();
        Rect r8 = this.U;
        int r9 = r8.left + this.W0;
        int r10 = (getHeight() - r9) - (r8.right + this.X0);
        int r11 = Math.max(getWidth(), r0 + this.T0);
        r7.rotate(90.0f);
        r7.translate(-r9, -r11);
        this.R0.k(r10, r10);
        if (this.R0.b(r7) == false) goto L15;
        invalidate();
    L15:
        r7.restoreToCount(r6);
        return;
    L18:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        L0();
    }

    @TargetApi(11)
    protected void g0() {
        if (isHardwareAccelerated() == true) goto L5;
        return;
    L5:
        if ((getParent() instanceof View) == false) goto L9;
        ((View) getParent()).invalidate();
        return;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -1, 0);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return Z(r1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new LayoutParams(r2);
    }

    @ViewDebug.ExportedProperty(category = "drawing")
    public int getCacheColorHint() {
        return this.D0;
    }

    public int getCheckedItemCount() {
        return this.E;
    }

    public long[] getCheckedItemIds() {
        int r1 = 0;
        if (this.C == 0) goto L14;
        androidx.collection.e<Integer> r0 = this.G;
        if (r0 == null) goto L14;
        if (this.f881J == null) goto L14;
        int r2 = r0.q();
        long[] r3 = new long[r2];
    L10:
        if (r1 >= r2) goto L12;
        r3[r1] = r0.l(r1);
        r1 = r1 + 1;
        goto L10
    L12:
        return r3;
    L14:
        return new long[0];
    }

    public int getCheckedItemPosition() {
        if (this.C != 1) goto L10;
        androidx.collection.i<Boolean> r0 = this.F;
        if (r0 != null) goto L7;
        return -1;
    L7:
        if (r0.o() == 1) goto L9;
        return -1;
    L9:
        return this.F.k(0);
    L10:
        return -1;
    }

    public androidx.collection.i<Boolean> getCheckedItemPositions() {
        if (this.C != 0) goto L5;
        return null;
    L5:
        return this.F;
    }

    public int getChoiceMode() {
        return this.C;
    }

    @Override // android.view.View
    protected ContextMenu.ContextMenuInfo getContextMenuInfo() {
        return this.u0;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect r3) {
        View r0 = getSelectedView();
        if (r0 != null) goto L5;
    L7:
        super.getFocusedRect(r3);
        return;
    L5:
        if (r0.getParent() != this) goto L7;
        r0.getFocusedRect(r3);
        offsetDescendantRectToMyCoords(r0, r3);
    }

    protected int getFooterViewsCount() {
        return 0;
    }

    protected int getHeaderViewsCount() {
        return 0;
    }

    protected float getHorizontalScrollFactor() {
        if (this.e1 != 0.0f) goto L10;
        TypedValue r0 = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R.attr.hlv_listPreferredItemWidth, r0, true) == false) goto L8;
        this.e1 = r0.getDimension(getContext().getResources().getDisplayMetrics());
        goto L10
    L8:
        throw new IllegalStateException("Expected theme to define hlv_listPreferredItemWidth.");
    L10:
        return this.e1;
    }

    @Override // android.view.View
    protected int getHorizontalScrollbarHeight() {
        return super.getHorizontalScrollbarHeight();
    }

    @Override // android.view.View
    protected float getLeftFadingEdgeStrength() {
        int r0 = getChildCount();
        float r1 = super.getLeftFadingEdgeStrength();
        if (r0 != 0) goto L6;
        return r1;
    L6:
        if (this.a <= 0) goto L9;
        return 1.0f;
    L9:
        int r2 = getChildAt(0).getLeft();
        float r3 = getHorizontalFadingEdgeLength();
        if (r2 < getPaddingLeft()) goto L12;
        return r1;
    L12:
        return (-(r2 - getPaddingLeft())) / r3;
    }

    public int getListPaddingBottom() {
        return this.U.bottom;
    }

    public int getListPaddingLeft() {
        return this.U.left;
    }

    public int getListPaddingRight() {
        return this.U.right;
    }

    public int getListPaddingTop() {
        return this.U.top;
    }

    @Override // android.view.View
    protected float getRightFadingEdgeStrength() {
        int r0 = getChildCount();
        float r1 = super.getRightFadingEdgeStrength();
        if (r0 != 0) goto L6;
        return r1;
    L6:
        if (((this.a + r0) - 1) >= (this.t - 1)) goto L9;
        return 1.0f;
    L9:
        int r2 = getChildAt(r0 - 1).getRight();
        int r3 = getWidth();
        float r4 = getHorizontalFadingEdgeLength();
        if (r2 > (r3 - getPaddingRight())) goto L12;
        return r1;
    L12:
        return ((r2 - r3) + getPaddingRight()) / r4;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView
    @ViewDebug.ExportedProperty
    public View getSelectedView() {
        if (this.t <= 0) goto L8;
        int r0 = this.q;
        if (r0 >= 0) goto L7;
        return null;
    L7:
        return getChildAt(r0 - this.a);
    L8:
        return null;
    }

    public Drawable getSelector() {
        return this.M;
    }

    @Override // android.view.View
    public int getSolidColor() {
        return this.D0;
    }

    public int getTranscriptMode() {
        return this.C0;
    }

    protected void h0() {
        i r0 = this.q0;
        if (r0 == null) goto L5;
        r0.b(this, this.a, getChildCount(), this.t);
    L5:
        onScrollChanged(0, 0, 0, 0);
    }

    protected void i0() {
        if (isEnabled() == true) goto L5;
        return;
    L5:
        if (isClickable() == false) goto L43;
        Drawable r0 = this.M;
        Rect r1 = this.O;
        if (r0 != null) goto L10;
        return;
    L10:
        if (isFocused() == true) goto L14;
        if (H0() == true) goto L14;
        return;
    L14:
        if (r1.isEmpty() == true) goto L40;
        View r2 = getChildAt(this.q - this.a);
        if (r2 != null) goto L18;
    L21:
        setPressed(true);
        boolean r3 = isLongClickable();
        Drawable r4 = r0.getCurrent();
        if (r4 != null) goto L24;
    L29:
        if (r3 == true) goto L31;
        return;
    L31:
        if (this.n == false) goto L33;
        return;
    L33:
        if (this.z0 != null) goto L35;
        this.z0 = new d(this, null);
    L35:
        this.z0.a();
        postDelayed(this.z0, ViewConfiguration.getLongPressTimeout());
        return;
    L24:
        if ((r4 instanceof TransitionDrawable) == false) goto L29;
        TransitionDrawable r5 = (TransitionDrawable) r4;
        if (r3 == false) goto L28;
        r5.startTransition(ViewConfiguration.getLongPressTimeout());
        goto L29
    L28:
        r5.resetTransition();
        goto L29
    L18:
        if (r2.hasFocusable() == false) goto L20;
        return;
    L20:
        r2.setPressed(true);
        goto L21
    L40:
        return;
    }

    protected void j0() {
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(11)
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r0 = this.M;
        if (r0 == null) goto L6;
        r0.jumpToCurrentState();
        return;
    }

    @SuppressLint({"NewApi"})
    protected View k0(int r6, boolean[] r7) {
        r7[0] = false;
        View r1 = this.P.h(r6);
        if (r1 == null) goto L5;
        return r1;
    L5:
        View r2 = this.P.g(r6);
        if (r2 == null) goto L15;
        View r3 = this.f881J.getView(r6, r2, this);
        if (r3.getImportantForAccessibility() != 0) goto L10;
        r3.setImportantForAccessibility(1);
    L10:
        if (r3 == r2) goto L14;
        this.P.b(r2, r6);
        int r8 = this.D0;
        if (r8 == 0) goto L22;
    L13:
        r3.setDrawingCacheBackgroundColor(r8);
    L22:
        if (this.K == false) goto L32;
        ViewGroup.LayoutParams r9 = r3.getLayoutParams();
        if (r9 != null) goto L28;
        r9 = generateDefaultLayoutParams();
    L26:
        LayoutParams r10 = (LayoutParams) r9;
        r10.e = this.f881J.getItemId(r6);
        r3.setLayoutParams(r10);
        goto L32
    L28:
        if (checkLayoutParams(r9) == true) goto L26;
        r9 = generateLayoutParams(r9);
    L32:
        if (this.v.isEnabled() == true) goto L34;
    L36:
        return r3;
    L34:
        if (this.Y0 != null) goto L36;
        this.Y0 = new h(this);
        goto L36
    L14:
        r7[0] = true;
        r3.onFinishTemporaryDetach();
        goto L22
    L15:
        r3 = this.f881J.getView(r6, null, this);
        if (r3.getImportantForAccessibility() != 0) goto L18;
        r3.setImportantForAccessibility(1);
    L18:
        r8 = this.D0;
        if (r8 == 0) goto L22;
        goto L13
    }

    public void l0(int r4) {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        getChildAt(r1).offsetLeftAndRight(r4);
        r1 = r1 + 1;
        goto L3
    }

    @TargetApi(14)
    protected boolean n0(MotionEvent r3) {
        if ((r3.getButtonState() & 2) != 0) goto L5;
        return false;
    L5:
        if (D0(r3.getX(), r3.getY(), r3.getMetaState()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView
    public boolean o(View r7, int r8, long r9) {
        int r0 = this.C;
        boolean r1 = false;
        if (r0 == 0) goto L42;
        if (r0 != 2) goto L7;
    L25:
        boolean r2 = !this.F.h(r8, Boolean.FALSE).booleanValue();
        this.F.l(r8, Boolean.valueOf(r2));
        if (this.G != null) goto L28;
    L33:
        if (r2 == false) goto L35;
        int r3 = this.E + 1;
    L36:
        this.E = r3;
    L37:
        r1 = true;
    L38:
        if (r1 == false) goto L40;
        J0();
    L40:
        r1 = true;
        goto L42
    L35:
        r3 = this.E - 1;
        goto L36
    L28:
        if (this.f881J.hasStableIds() == false) goto L33;
        androidx.collection.e<Integer> r4 = this.G;
        long r5 = this.f881J.getItemId(r8);
        if (r2 == false) goto L32;
        r4.m(r5, Integer.valueOf(r8));
        goto L33
    L32:
        r4.g(r5);
        goto L33
    L7:
        if (r0 == 3) goto L9;
    L11:
        if (r0 != 1) goto L38;
        if ((!this.F.h(r8, Boolean.FALSE).booleanValue()) == false) goto L21;
        this.F.c();
        this.F.l(r8, Boolean.TRUE);
        if (this.G != null) goto L17;
    L19:
        this.E = 1;
        goto L37
    L17:
        if (this.f881J.hasStableIds() == false) goto L19;
        this.G.c();
        this.G.m(this.f881J.getItemId(r8), Integer.valueOf(r8));
        goto L19
    L21:
        if (this.F.o() != 0) goto L23;
    L24:
        this.E = 0;
        goto L37
    L23:
        if (this.F.p(0).booleanValue() == true) goto L37;
    L9:
        if (this.D == null) goto L11;
    L42:
        return super.o(r7, r8, r9) | r1;
    }

    boolean o0(View r8, int r9, long r10) {
        AdapterView.e r0 = this.m;
        if (r0 == null) goto L5;
        boolean r1 = r0.a(this, r8, r9, r10);
    L6:
        if (r1 == true) goto L8;
        this.u0 = S(r8, r9, r10);
        r1 = super.showContextMenuForChild(this);
    L8:
        if (r1 == false) goto L10;
        performHapticFeedback(0);
    L10:
        return r1;
    L5:
        r1 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (this.f881J != null) goto L5;
    L7:
        this.b1 = true;
        return;
    L5:
        if (this.I != null) goto L7;
        c r0 = new c(this);
        this.I = r0;
        this.f881J.registerDataSetObserver(r0);
        this.n = true;
        this.u = this.t;
        this.t = this.f881J.getCount();
        goto L7
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"Override"})
    protected int[] onCreateDrawableState(int r4) {
        if (this.E0 == true) goto L5;
        int r0 = View.ENABLED_STATE_SET[0];
        int[] r5 = super.onCreateDrawableState(r4 + 1);
        int r1 = r5.length - 1;
    L7:
        if (r1 < 0) goto L12;
        if (r5[r1] == r0) goto L13;
        r1 = r1 - 1;
    L13:
        if (r1 < 0) goto L15;
        System.arraycopy(r5, r1 + 1, r5, r1, (r5.length - r1) - 1);
    L15:
        return r5;
    L12:
        r1 = -1;
        goto L13
    L5:
        return super.onCreateDrawableState(r4);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo r1) {
        return null;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P.c();
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        ListAdapter r0 = this.f881J;
        if (r0 == null) goto L7;
        c r2 = this.I;
        if (r2 == null) goto L7;
        r0.unregisterDataSetObserver(r2);
        this.I = null;
    L7:
        g r1 = this.m0;
        if (r1 == null) goto L10;
        removeCallbacks(r1);
    L10:
        Runnable r3 = this.H0;
        if (r3 == null) goto L13;
        removeCallbacks(r3);
    L13:
        j r4 = this.A0;
        if (r4 == null) goto L16;
        removeCallbacks(r4);
    L16:
        Runnable r5 = this.B0;
        if (r5 == null) goto L19;
        removeCallbacks(r5);
        this.B0 = null;
    L19:
        this.b1 = false;
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
        super.onFocusChanged(r1, r2, r3);
        if (r1 == true) goto L5;
        return;
    L5:
        if (this.q < 0) goto L7;
        return;
    L7:
        if (isInTouchMode() == false) goto L9;
        return;
    L9:
        if (this.b1 == true) goto L13;
        ListAdapter r4 = this.f881J;
        if (r4 == null) goto L13;
        this.n = true;
        this.u = this.t;
        this.t = r4.getCount();
    L13:
        x0();
    }

    @Override // android.view.View
    @TargetApi(12)
    public boolean onGenericMotionEvent(MotionEvent r3) {
        if ((r3.getSource() & 2) == 0) goto L16;
        if (r3.getAction() != 8) goto L16;
        if (this.i0 != (-1)) goto L16;
        float r0 = r3.getAxisValue(10);
        if (r0 == 0.0f) goto L16;
        int r1 = (int) (r0 * getHorizontalScrollFactor());
        if (I0(r1, r1) == true) goto L16;
        return true;
    L16:
        return super.onGenericMotionEvent(r3);
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView, android.view.View
    @TargetApi(14)
    public void onInitializeAccessibilityEvent(AccessibilityEvent r2) {
        super.onInitializeAccessibilityEvent(r2);
        r2.setClassName(AbsHListView.class.getName());
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView, android.view.View
    @SuppressLint({"Override"})
    @TargetApi(14)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r3) {
        super.onInitializeAccessibilityNodeInfo(r3);
        r3.setClassName(AbsHListView.class.getName());
        if (isEnabled() == true) goto L5;
        return;
    L5:
        if (getFirstVisiblePosition() <= 0) goto L8;
        r3.addAction(Segment.SIZE);
    L8:
        if (getLastVisiblePosition() >= (getCount() - 1)) goto L12;
        r3.addAction(4096);
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r9) {
        int r0 = r9.getAction();
        if (this.b1 == true) goto L5;
        return false;
    L5:
        int r1 = r0 & 255;
        if (r1 != 0) goto L8;
        int r2 = this.i0;
        if (r2 != 6) goto L29;
    L39:
        this.k0 = 0;
        return true;
    L29:
        if (r2 == 5) goto L39;
        int r3 = (int) r9.getX();
        int r4 = (int) r9.getY();
        this.N0 = r9.getPointerId(0);
        int r5 = X(r3);
        if (r2 == 4) goto L35;
        if (r5 < 0) goto L35;
        this.e0 = getChildAt(r5 - this.a).getLeft();
        this.g0 = r3;
        this.h0 = r4;
        this.d0 = r5;
        this.i0 = 0;
        P();
    L35:
        this.j0 = Integer.MIN_VALUE;
        e0();
        this.l0.addMovement(r9);
        if (r2 != 4) goto L38;
        return true;
    L38:
        return false;
    L8:
        if (r1 != 1) goto L10;
    L25:
        this.i0 = -1;
        this.N0 = -1;
        t0();
        u0(0);
        goto L38
    L10:
        if (r1 == 2) goto L17;
        if (r1 == 3) goto L25;
        if (r1 != 6) goto L38;
        m0(r9);
        goto L38
    L17:
        if (this.i0 != 0) goto L38;
        int r6 = r9.findPointerIndex(this.N0);
        if (r6 != (-1)) goto L22;
        this.N0 = r9.getPointerId(0);
        r6 = 0;
    L22:
        int r7 = (int) r9.getX(r6);
        f0();
        this.l0.addMovement(r9);
        if (G0(r7) == false) goto L38;
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r1, KeyEvent r2) {
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r5, KeyEvent r6) {
        if (r5 == 23) goto L8;
        if (r5 == 66) goto L8;
    L26:
        return super.onKeyUp(r5, r6);
    L8:
        if (isEnabled() == true) goto L11;
        return true;
    L11:
        if (isClickable() == false) goto L26;
        if (isPressed() == false) goto L26;
        int r0 = this.q;
        if (r0 < 0) goto L26;
        ListAdapter r2 = this.f881J;
        if (r2 == null) goto L26;
        if (r0 >= r2.getCount()) goto L26;
        View r7 = getChildAt(this.q - this.a);
        if (r7 == null) goto L23;
        o(r7, this.q, this.r);
        r7.setPressed(false);
    L23:
        setPressed(false);
        return true;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        super.onLayout(r2, r3, r4, r5, r6);
        this.j = true;
        if (r2 == false) goto L8;
        int r7 = getChildCount();
        int r8 = 0;
    L5:
        if (r8 >= r7) goto L7;
        getChildAt(r8).forceLayout();
        r8 = r8 + 1;
        goto L5
    L7:
        this.P.i();
    L8:
        j0();
        this.j = false;
        this.v0 = (r5 - r3) / 3;
    }

    @Override // android.view.View
    protected void onMeasure(int r4, int r5) {
        if (this.M != null) goto L5;
        M0();
    L5:
        Rect r6 = this.U;
        r6.left = this.Q + getPaddingLeft();
        r6.top = this.R + getPaddingTop();
        r6.right = this.S + getPaddingRight();
        r6.bottom = this.T + getPaddingBottom();
        boolean r7 = true;
        if (this.C0 != 1) goto L18;
        int r8 = getChildCount();
        int r0 = getWidth() - getPaddingRight();
        View r1 = getChildAt(r8 - 1);
        if (r1 == null) goto L10;
        int r2 = r1.getRight();
    L12:
        if ((this.a + r8) < this.c1) goto L15;
        if (r2 > r0) goto L15;
    L16:
        this.V0 = r7;
        return;
    L15:
        r7 = false;
        goto L16
    L10:
        r2 = r0;
        goto L12
    }

    @Override // android.view.View
    protected void onOverScrolled(int r1, int r2, boolean r3, boolean r4) {
        if (getScrollX() == r1) goto L6;
        onScrollChanged(r1, getScrollY(), getScrollX(), getScrollY());
        setScrollX(r1);
        g0();
        awakenScrollBars();
        return;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r7) {
        SavedState r8 = (SavedState) r7;
        super.onRestoreInstanceState(r8.getSuperState());
        int r0 = 1;
        this.n = true;
        this.f = r8.width;
        long r1 = r8.selectedId;
        if (r1 < 0) goto L7;
        this.g = true;
        this.d1 = r8;
        this.d = r1;
        this.c = r8.position;
        this.b = r8.viewLeft;
        r0 = 0;
    L5:
        this.h = r0;
    L9:
        androidx.collection.i<Boolean> r2 = r8.checkState;
        if (r2 == null) goto L12;
        this.F = r2;
    L12:
        androidx.collection.e<Integer> r3 = r8.checkIdState;
        if (r3 == null) goto L15;
        this.G = r3;
    L15:
        this.E = r8.checkedItemCount;
        requestLayout();
        return;
    L7:
        if (r8.firstId < 0) goto L9;
        setSelectedPositionInt(-1);
        setNextSelectedPositionInt(-1);
        this.N = -1;
        this.g = true;
        this.d1 = r8;
        this.d = r8.firstId;
        this.c = r8.position;
        this.b = r8.viewLeft;
        goto L5
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        SavedState r0 = this.d1;
        if (r0 == null) goto L6;
        r1.selectedId = r0.selectedId;
        r1.firstId = r0.firstId;
        r1.viewLeft = r0.viewLeft;
        r1.position = r0.position;
        r1.width = r0.width;
        r1.filter = r0.filter;
        r1.inActionMode = r0.inActionMode;
        r1.checkedItemCount = r0.checkedItemCount;
        r1.checkState = r0.checkState;
        r1.checkIdState = r0.checkIdState;
        return r1;
    L6:
        boolean r2 = true;
        int r3 = 0;
        if (getChildCount() > 0) goto L9;
    L11:
        boolean r4 = false;
    L12:
        long r5 = getSelectedItemId();
        r1.selectedId = r5;
        r1.width = getWidth();
        if (r5 < 0) goto L15;
        r1.viewLeft = this.n0;
        r1.position = getSelectedItemPosition();
        r1.firstId = -1;
    L23:
        r1.filter = null;
        if (this.C == 3) goto L26;
    L28:
        r2 = false;
    L29:
        r1.inActionMode = r2;
        androidx.collection.i<Boolean> r6 = this.F;
        if (r6 == null) goto L36;
        r1.checkState = r6.e();     // Catch: NoSuchMethodError -> L33
    L33:
        e = move-exception;
        Log.e("AbsHListView", "printStackTrace", e);
        r1.checkState = new androidx.collection.i();
    L36:
        if (this.G == null) goto L41;
        androidx.collection.e<Integer> r7 = new androidx.collection.e();
        int r8 = this.G.q();
    L38:
        if (r3 >= r8) goto L40;
        r7.m(this.G.l(r3), this.G.r(r3));
        r3 = r3 + 1;
        goto L38
    L40:
        r1.checkIdState = r7;
    L41:
        r1.checkedItemCount = this.E;
        return r1;
    L26:
        if (this.D == null) goto L28;
    L15:
        if (r4 == true) goto L17;
    L22:
        r1.viewLeft = 0;
        r1.firstId = -1;
        r1.position = 0;
        goto L23
    L17:
        if (this.a <= 0) goto L22;
        r1.viewLeft = getChildAt(0).getLeft();
        int r9 = this.a;
        int r10 = this.t;
        if (r9 < r10) goto L21;
        r9 = r10 - 1;
    L21:
        r1.position = r9;
        r1.firstId = this.f881J.getItemId(r9);
        goto L23
    L9:
        if (this.t <= 0) goto L11;
        r4 = true;
        goto L12
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        if (getChildCount() <= 0) goto L6;
        this.n = true;
        p();
        return;
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public boolean onTouchEvent(MotionEvent r12) {
        int r2 = 0;
        if (isEnabled() == true) goto L12;
        if (isClickable() == false) goto L7;
        return true;
    L7:
        if (isLongClickable() == true) goto L192;
        return false;
    L192:
        return true;
    L12:
        if (this.b1 == true) goto L14;
        return false;
    L14:
        int r0 = r12.getAction();
        f0();
        this.l0.addMovement(r12);
        int r1 = r0 & 255;
        if (r1 == 0) goto L166;
        if (r1 == 1) goto L64;
        if (r1 == 2) goto L48;
        if (r1 == 3) goto L31;
        if (r1 == 5) goto L27;
        if (r1 != 6) goto L190;
        m0(r12);
        int r13 = this.g0;
        int r3 = p0(r13, this.h0);
        if (r3 < 0) goto L26;
        this.e0 = getChildAt(r3 - this.a).getLeft();
        this.d0 = r3;
    L26:
        this.j0 = r13;
    L190:
        return true;
    L27:
        int r4 = r12.getActionIndex();
        int r5 = r12.getPointerId(r4);
        int r6 = (int) r12.getX(r4);
        int r14 = (int) r12.getY(r4);
        this.k0 = 0;
        this.N0 = r5;
        this.g0 = r6;
        this.h0 = r14;
        int r15 = p0(r6, r14);
        if (r15 < 0) goto L30;
        this.e0 = getChildAt(r15 - this.a).getLeft();
        this.d0 = r15;
    L30:
        this.j0 = r6;
        goto L190
    L31:
        int r16 = this.i0;
        if (r16 == 5) goto L42;
        if (r16 == 6) goto L45;
        this.i0 = -1;
        setPressed(false);
        View r17 = getChildAt(this.d0 - this.a);
        if (r17 == null) goto L37;
        r17.setPressed(false);
    L37:
        P();
        Handler r18 = getHandler();
        if (r18 == null) goto L40;
        r18.removeCallbacks(this.x0);
    L40:
        t0();
    L45:
        androidx.core.widget.h r19 = this.Q0;
        if (r19 == null) goto L164;
        r19.j();
        this.R0.j();
    L164:
        this.N0 = -1;
        goto L190
    L42:
        if (this.m0 != null) goto L44;
        this.m0 = new g(this);
    L44:
        this.m0.k();
        goto L45
    L48:
        int r7 = r12.findPointerIndex(this.N0);
        if (r7 != (-1)) goto L51;
        this.N0 = r12.getPointerId(0);
    L52:
        int r110 = (int) r12.getX(r2);
        if (this.n == false) goto L55;
        j0();
    L55:
        int r8 = this.i0;
        if (r8 == 0) goto L63;
        if (r8 == 1) goto L63;
        if (r8 == 2) goto L63;
        if (r8 == 3) goto L62;
        if (r8 != 5) goto L190;
    L62:
        A0(r110);
    L63:
        G0(r110);
        goto L190
    L51:
        r2 = r7;
        goto L52
    L64:
        int r9 = this.i0;
        if (r9 == 0) goto L107;
        if (r9 == 1) goto L107;
        if (r9 == 2) goto L107;
        if (r9 == 3) goto L79;
        if (r9 == 5) goto L73;
    L157:
        setPressed(false);
        androidx.core.widget.h r111 = this.Q0;
        if (r111 == null) goto L160;
        r111.j();
        this.R0.j();
    L160:
        invalidate();
        Handler r112 = getHandler();
        if (r112 == null) goto L163;
        r112.removeCallbacks(this.x0);
    L163:
        t0();
        goto L164
    L73:
        if (this.m0 != null) goto L75;
        this.m0 = new g(this);
    L75:
        VelocityTracker r10 = this.l0;
        r10.computeCurrentVelocity(1000, this.K0);
        int r113 = (int) r10.getXVelocity(this.N0);
        u0(2);
        if (Math.abs(r113) <= this.J0) goto L78;
        this.m0.i(-r113);
        goto L157
    L78:
        this.m0.k();
        goto L157
    L79:
        int r11 = getChildCount();
        if (r11 <= 0) goto L106;
        int r20 = getChildAt(0).getLeft();
        int r21 = getChildAt(r11 - 1).getRight();
        int r22 = this.U.left;
        int r23 = getWidth() - this.U.right;
        int r24 = this.a;
        if (r24 != 0) goto L89;
        if (r20 < r22) goto L89;
        if ((r24 + r11) >= this.t) goto L89;
        if (r21 <= (getWidth() - r23)) goto L106;
    L89:
        VelocityTracker r25 = this.l0;
        r25.computeCurrentVelocity(1000, this.K0);
        int r114 = (int) (r25.getXVelocity(this.N0) * this.L0);
        if (Math.abs(r114) <= this.J0) goto L103;
        int r26 = this.a;
        if (r26 != 0) goto L96;
        if (r20 == (r22 - this.O0)) goto L103;
    L96:
        if ((r26 + r11) != this.t) goto L100;
        if (r21 == (r23 + this.O0)) goto L103;
    L100:
        if (this.m0 != null) goto L102;
        this.m0 = new g(this);
    L102:
        u0(2);
        this.m0.h(-r114);
    L103:
        this.i0 = -1;
        u0(0);
        g r115 = this.m0;
        if (r115 == null) goto L157;
        r115.d();
    L106:
        this.i0 = -1;
        u0(0);
    L107:
        int r27 = this.d0;
        View r28 = getChildAt(r27 - this.a);
        float r116 = r12.getX();
        if (r116 > this.U.left) goto L110;
    L112:
        boolean r117 = false;
    L113:
        if (r28 != null) goto L115;
    L156:
        this.i0 = -1;
        L0();
        goto L157
    L115:
        if (r28.hasFocusable() == true) goto L156;
        if (r117 == false) goto L156;
        if (this.i0 == 0) goto L121;
        r28.setPressed(false);
    L121:
        if (this.A0 != null) goto L123;
        this.A0 = new j(this, null);
    L123:
        j r118 = this.A0;
        r118.c = r27;
        r118.a();
        this.t0 = r27;
        int r29 = this.i0;
        if (r29 == 0) goto L132;
        if (r29 == 1) goto L132;
        if (this.n == true) goto L156;
        if (this.f881J.isEnabled(r27) == false) goto L156;
        r118.run();
    L132:
        Handler r30 = getHandler();
        if (r30 != null) goto L135;
    L139:
        this.H = 0;
        if (this.n == false) goto L142;
    L154:
        this.i0 = -1;
        L0();
    L155:
        return true;
    L142:
        if (this.f881J.isEnabled(r27) == false) goto L154;
        this.i0 = 1;
        setSelectedPositionInt(this.d0);
        j0();
        r28.setPressed(true);
        r0(this.d0, r28);
        setPressed(true);
        Drawable r31 = this.M;
        if (r31 == null) goto L150;
        Drawable r32 = r31.getCurrent();
        if (r32 == null) goto L150;
        if ((r32 instanceof TransitionDrawable) == false) goto L150;
        ((TransitionDrawable) r32).resetTransition();
    L150:
        Runnable r33 = this.B0;
        if (r33 == null) goto L153;
        removeCallbacks(r33);
    L153:
        a r34 = new a(this, r28, r118);
        this.B0 = r34;
        postDelayed(r34, ViewConfiguration.getPressedStateDuration());
        goto L155
    L135:
        if (this.i0 != 0) goto L137;
        Runnable r35 = this.y0;
    L138:
        r30.removeCallbacks(r35);
        goto L139
    L137:
        r35 = this.x0;
        goto L138
    L110:
        if (r116 >= (getWidth() - this.U.right)) goto L112;
        r117 = true;
        goto L113
    L166:
        if (this.i0 == 6) goto L184;
        this.N0 = r12.getPointerId(0);
        int r36 = (int) r12.getX();
        int r37 = (int) r12.getY();
        int r38 = p0(r36, r37);
        if (this.n == false) goto L170;
    L181:
        if (r38 < 0) goto L183;
        this.e0 = getChildAt(r38 - this.a).getLeft();
    L183:
        this.g0 = r36;
        this.h0 = r37;
        this.d0 = r38;
        this.j0 = Integer.MIN_VALUE;
    L186:
        if (n0(r12) == false) goto L190;
        if (this.i0 != 0) goto L190;
        removeCallbacks(this.y0);
        goto L190
    L170:
        if (this.i0 == 4) goto L179;
        if (r38 < 0) goto L179;
        if (getAdapter().isEnabled(r38) == false) goto L179;
        this.i0 = 0;
        if (this.y0 != null) goto L177;
        this.y0 = new f(this);
    L177:
        postDelayed(this.y0, ViewConfiguration.getTapTimeout());
    L179:
        if (this.i0 != 4) goto L181;
        T();
        this.i0 = 3;
        this.k0 = 0;
        r38 = X(r36);
        this.m0.e();
        goto L181
    L184:
        this.m0.d();
        this.i0 = 5;
        this.h0 = (int) r12.getY();
        int r39 = (int) r12.getX();
        this.j0 = r39;
        this.g0 = r39;
        this.k0 = 0;
        this.N0 = r12.getPointerId(0);
        this.U0 = 0;
        goto L186
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public void onTouchModeChanged(boolean r2) {
        if (r2 == false) goto L9;
        c0();
        if (getWidth() > 0) goto L6;
    L8:
        L0();
        return;
    L6:
        if (getChildCount() <= 0) goto L8;
        j0();
        goto L8
    L9:
        int r3 = this.i0;
        if (r3 != 5) goto L12;
    L13:
        g r4 = this.m0;
        if (r4 == null) goto L17;
        r4.d();
    L17:
        if (getScrollX() == 0) goto L22;
        setScrollX(0);
        Y();
        invalidate();
        return;
    L22:
        return;
    L12:
        if (r3 == 6) goto L13;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r5) {
        super.onWindowFocusChanged(r5);
        int r0 = !isInTouchMode() ? 1 : 0;
        if (r5 == true) goto L11;
        setChildrenDrawingCacheEnabled(false);
        g r6 = this.m0;
        if (r6 == null) goto L9;
        removeCallbacks(r6);
        this.m0.d();
        if (getScrollX() == 0) goto L9;
        setScrollX(0);
        Y();
        invalidate();
    L9:
        if (r0 != 1) goto L18;
        this.t0 = this.q;
    L18:
        this.w0 = r0;
        return;
    L11:
        int r7 = this.w0;
        if (r0 == r7) goto L18;
        if (r7 == (-1)) goto L18;
        if (r0 != 1) goto L17;
        x0();
        goto L18
    L17:
        c0();
        this.H = 0;
        j0();
        goto L18
    }

    public int p0(int r5, int r6) {
        Rect r0 = this.s0;
        if (r0 != null) goto L5;
        r0 = new Rect();
        this.s0 = r0;
    L5:
        int r1 = getChildCount() - 1;
    L6:
        if (r1 < 0) goto L14;
        View r2 = getChildAt(r1);
        if (r2.getVisibility() != 0) goto L13;
        r2.getHitRect(r0);
        if (r0.contains(r5, r6) == false) goto L13;
        return this.a + r1;
    L13:
        r1 = r1 - 1;
        goto L6
    L14:
        return -1;
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int r4, Bundle r5) {
        if (super.performAccessibilityAction(r4, r5) == false) goto L6;
        return true;
    L6:
        if (r4 == 4096) goto L19;
        if (r4 == 8192) goto L11;
        return false;
    L11:
        if (isEnabled() == true) goto L13;
    L17:
        return false;
    L13:
        if (this.a <= 0) goto L17;
        int r6 = getWidth();
        Rect r7 = this.U;
        int r8 = -((r6 - r7.left) - r7.right);
    L15:
        E0(r8, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        return true;
    L19:
        if (isEnabled() == true) goto L21;
    L23:
        return false;
    L21:
        if (getLastVisiblePosition() >= (getCount() - 1)) goto L23;
        int r9 = getWidth();
        Rect r10 = this.U;
        r8 = (r9 - r10.left) - r10.right;
        goto L15
    }

    @Override // android.view.View
    public void postOnAnimation(Runnable r1) {
        super.postOnAnimation(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void r0(int r6, View r7) {
        if (r6 == (-1)) goto L5;
        this.N = r6;
    L5:
        Rect r8 = this.O;
        r8.set(r7.getLeft(), r7.getTop(), r7.getRight(), r7.getBottom());
        if ((r7 instanceof m) == false) goto L8;
        ((m) r7).adjustListItemSelectionBounds(r8);
    L8:
        q0(r8.left, r8.top, r8.right, r8.bottom);
        boolean r9 = this.E0;
        if (r7.isEnabled() == r9) goto L14;
        this.E0 = !r9;
        if (getSelectedItemPosition() == (-1)) goto L15;
        refreshDrawableState();
        return;
    L15:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r1) {
        if (r1 == false) goto L4;
        t0();
    L4:
        super.requestDisallowInterceptTouchEvent(r1);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.B == false) goto L5;
        return;
    L5:
        if (this.j == true) goto L9;
        super.requestLayout();
        return;
    }

    protected int s0() {
        int r0 = this.q;
        if (r0 >= 0) goto L6;
        r0 = this.t0;
    L6:
        return Math.min(Math.max(0, r0), this.t - 1);
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEvent(int r4) {
        if (r4 != 4096) goto L10;
        int r0 = getFirstVisiblePosition();
        int r1 = getLastVisiblePosition();
        if (this.Z0 == r0) goto L7;
    L9:
        this.Z0 = r0;
        this.a1 = r1;
        goto L10
    L7:
        if (this.a1 != r1) goto L9;
        return;
    L10:
        super.sendAccessibilityEvent(r4);
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter r1) {
        setAdapter((ListAdapter) r1);
    }

    public void setAdapter(ListAdapter r2) {
        if (r2 == null) goto L9;
        boolean r3 = this.f881J.hasStableIds();
        this.K = r3;
        if (this.C == 0) goto L9;
        if (r3 == false) goto L9;
        if (this.G != null) goto L9;
        this.G = new androidx.collection.e();
    L9:
        androidx.collection.i<Boolean> r4 = this.F;
        if (r4 == null) goto L12;
        r4.c();
    L12:
        androidx.collection.e<Integer> r5 = this.G;
        if (r5 == null) goto L16;
        r5.c();
        return;
    }

    public void setCacheColorHint(int r4) {
        if (r4 == this.D0) goto L10;
        this.D0 = r4;
        int r0 = getChildCount();
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L7;
        getChildAt(r1).setDrawingCacheBackgroundColor(r4);
        r1 = r1 + 1;
        goto L5
    L7:
        this.P.m(r4);
        return;
    }

    @TargetApi(11)
    public void setChoiceMode(int r2) {
        this.C = r2;
        Object r3 = this.D;
        if (r3 == null) goto L6;
        ((ActionMode) r3).finish();
        this.D = null;
    L6:
        if (this.C != 0) goto L8;
        return;
    L8:
        if (this.F != null) goto L11;
        this.F = new androidx.collection.i();
    L11:
        if (this.G != null) goto L18;
        ListAdapter r4 = this.f881J;
        if (r4 == null) goto L18;
        if (r4.hasStableIds() == false) goto L18;
        this.G = new androidx.collection.e();
    L18:
        if (this.C != 3) goto L22;
        O();
        setLongClickable(true);
        return;
    }

    public void setDrawSelectorOnTop(boolean r1) {
        this.L = r1;
    }

    public void setFriction(float r2) {
        if (this.m0 != null) goto L5;
        this.m0 = new g(this);
    L5:
        g.a(this.m0).setFriction(r2);
    }

    public void setOnScrollListener(i r1) {
        this.q0 = r1;
        h0();
    }

    @Override // android.view.View
    public void setOverScrollMode(int r3) {
        if (r3 != 2) goto L5;
        this.Q0 = null;
        this.R0 = null;
    L8:
        super.setOverScrollMode(r3);
        return;
    L5:
        if (this.Q0 != null) goto L8;
        Context r0 = getContext();
        this.Q0 = new androidx.core.widget.h(r0);
        this.R0 = new androidx.core.widget.h(r0);
        goto L8
    }

    public void setRecyclerListener(l r2) {
        k.a(this.P, r2);
    }

    public void setScrollingCacheEnabled(boolean r2) {
        if (this.p0 == false) goto L6;
        if (r2 == true) goto L6;
        P();
    L6:
        this.p0 = r2;
    }

    public abstract void setSelectionInt(int r1);

    public void setSelector(int r2) {
        setSelector(getResources().getDrawable(r2));
    }

    public void setSelector(Drawable r3) {
        Drawable r0 = this.M;
        if (r0 == null) goto L5;
        r0.setCallback(null);
        unscheduleDrawable(this.M);
    L5:
        this.M = r3;
        Rect r1 = new Rect();
        r3.getPadding(r1);
        this.Q = r1.left;
        this.R = r1.top;
        this.S = r1.right;
        this.T = r1.bottom;
        r3.setCallback(this);
        L0();
    }

    public void setSmoothScrollbarEnabled(boolean r1) {
        this.r0 = r1;
    }

    public void setStackFromRight(boolean r2) {
        if (this.o0 == r2) goto L6;
        this.o0 = r2;
        v0();
        return;
    }

    public void setTranscriptMode(int r1) {
        this.C0 = r1;
    }

    public void setVelocityScale(float r1) {
        this.L0 = r1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean showContextMenuForChild(View r10) {
        int r6 = j(r10);
        boolean r0 = false;
        if (r6 < 0) goto L10;
        long r7 = this.f881J.getItemId(r6);
        AdapterView.e r1 = this.m;
        if (r1 == null) goto L7;
        r0 = r1.a(this, r10, r6, r7);
    L7:
        if (r0 == true) goto L11;
        this.u0 = S(getChildAt(r6 - this.a), r6, r7);
        return super.showContextMenuForChild(r10);
    L11:
        return r0;
    L10:
        return false;
    }

    void u0(int r2) {
        if (r2 == this.F0) goto L8;
        i r0 = this.q0;
        if (r0 == null) goto L9;
        this.F0 = r2;
        r0.a(this, r2);
        return;
    L9:
        return;
    }

    void v0() {
        if (getChildCount() <= 0) goto L6;
        w0();
        requestLayout();
        invalidate();
        return;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable r2) {
        if (this.M != r2) goto L5;
    L8:
        return true;
    L5:
        if (super.verifyDrawable(r2) == true) goto L8;
        return false;
    }

    protected void w0() {
        removeAllViewsInLayout();
        this.a = 0;
        this.n = false;
        this.I0 = null;
        this.g = false;
        this.d1 = null;
        this.w = -1;
        this.x = Long.MIN_VALUE;
        setSelectedPositionInt(-1);
        setNextSelectedPositionInt(-1);
        this.n0 = 0;
        this.N = -1;
        this.O.setEmpty();
        invalidate();
    }

    boolean x0() {
        int r0 = getChildCount();
        if (r0 > 0) goto L5;
        return false;
    L5:
        int r2 = this.U.left;
        int r3 = (getRight() - getLeft()) - this.U.right;
        int r4 = this.a;
        int r5 = this.t0;
        if (r5 >= r4) goto L8;
    L14:
        if (r5 >= r4) goto L28;
        int r6 = 0;
        int r7 = 0;
    L16:
        if (r6 >= r0) goto L26;
        int r8 = getChildAt(r6).getLeft();
        if (r6 != 0) goto L23;
        if (r4 > 0) goto L21;
        if (r8 < r2) goto L21;
    L22:
        r7 = r8;
    L21:
        r2 = r2 + getHorizontalFadingEdgeLength();
    L23:
        if (r8 >= r2) goto L24;
        r6 = r6 + 1;
        goto L16
    L24:
        r5 = r6 + r4;
    L27:
        boolean r1 = true;
    L41:
        int r9 = -1;
        this.t0 = -1;
        removeCallbacks(this.m0);
        this.i0 = -1;
        P();
        this.b = r8;
        int r10 = m(r5, r1);
        if (r10 >= r4) goto L44;
    L46:
        u0(0);
        if (r9 < 0) goto L54;
        return true;
    L54:
        return false;
    L44:
        if (r10 > getLastVisiblePosition()) goto L46;
        this.H = 4;
        L0();
        setSelectionInt(r10);
        h0();
        r9 = r10;
        goto L46
    L26:
        r8 = r7;
        r5 = r4;
        goto L27
    L28:
        int r11 = this.t;
        int r12 = r4 + r0;
        int r13 = r12 - 1;
        int r14 = r0 - 1;
        int r15 = r14;
        int r16 = 0;
    L29:
        if (r15 < 0) goto L39;
        View r17 = getChildAt(r15);
        int r18 = r17.getLeft();
        int r19 = r17.getRight();
        if (r15 != r14) goto L36;
        if (r12 < r11) goto L34;
        if (r19 > r3) goto L34;
    L35:
        r16 = r18;
    L34:
        r3 = r3 - getHorizontalFadingEdgeLength();
    L36:
        if (r19 <= r3) goto L37;
        r15 = r15 - 1;
        goto L29
    L37:
        r5 = r4 + r15;
        r8 = r18;
    L40:
        r1 = false;
        goto L41
    L39:
        r5 = r13;
        r8 = r16;
        goto L40
    L8:
        if (r5 >= (r4 + r0)) goto L14;
        View r20 = getChildAt(r5 - r4);
        r8 = r20.getLeft();
        int r21 = r20.getRight();
        if (r8 >= r2) goto L12;
        r8 = r2 + getHorizontalFadingEdgeLength();
        goto L27
    L12:
        if (r21 <= r3) goto L27;
        r8 = (r3 - r20.getMeasuredWidth()) - getHorizontalFadingEdgeLength();
        goto L27
    }

    protected boolean y0() {
        if (this.q < 0) goto L5;
        return false;
    L5:
        if (x0() == false) goto L10;
        L0();
        return true;
    L10:
        return false;
    }
}
