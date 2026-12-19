package com.handmark.pulltorefresh.library.extras_view;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.collection.i;
import androidx.core.view.ViewCompat;
import androidx.core.view.n0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ExtendableListView extends AbsListView {
    private boolean A;
    private int B;
    private int C;
    private g D;
    private b E;
    private int F;
    private e G;
    private f H;
    private Runnable I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private c f844J;
    private ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> K;
    private ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> L;
    private AbsListView.OnScrollListener M;
    private ListSavedState N;
    final boolean[] a;
    protected int b;
    protected boolean c;
    protected int d;
    protected int f;
    ListAdapter g;
    long h;
    long i;
    boolean j;
    private int k;
    private int l;
    private int m;
    private VelocityTracker n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private boolean y;
    private boolean z;

    public static class LayoutParams extends AbsListView.LayoutParams {
        boolean a;
        int b;
        long c;
        int d;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
            this.c = -1;
        }

        public LayoutParams(int r1, int r2, int r3) {
            super(r1, r2);
            this.c = -1;
            this.d = r3;
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
            this.c = -1;
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
            this.c = -1;
        }
    }

    public static class ListSavedState extends ClassLoaderSavedState {
        public static final Parcelable.Creator<ListSavedState> CREATOR = null;
        protected long firstId;
        protected int height;
        protected int position;
        protected long selectedId;
        protected int viewTop;

        class a implements Parcelable.Creator<ListSavedState> {
            a() {
            }

            public ListSavedState a(Parcel r2) {
                return new ListSavedState(r2);
            }

            public ListSavedState[] b(int r1) {
                return new ListSavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ ListSavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ ListSavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        public ListSavedState(Parcel r3) {
            super(r3);
            this.selectedId = r3.readLong();
            this.firstId = r3.readLong();
            this.viewTop = r3.readInt();
            this.position = r3.readInt();
            this.height = r3.readInt();
        }

        public ListSavedState(Parcelable r2) {
            super(r2, AbsListView.class.getClassLoader());
        }

        public String toString() {
            return "ExtendableListView.ListSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " selectedId=" + this.selectedId + " firstId=" + this.firstId + " viewTop=" + this.viewTop + " position=" + this.position + " height=" + this.height + "}";
        }

        @Override // com.handmark.pulltorefresh.library.extras_view.ClassLoaderSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeLong(this.selectedId);
            r3.writeLong(this.firstId);
            r3.writeInt(this.viewTop);
            r3.writeInt(this.position);
            r3.writeInt(this.height);
        }
    }

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ f b;
        final /* synthetic */ ExtendableListView c;

        a(ExtendableListView r1, View r2, f r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setPressed(false);
            this.c.setPressed(false);
            if (ExtendableListView.a(this.c) == true) goto L5;
            this.c.post(this.b);
        L5:
            ExtendableListView.q(this.c, 0);
        }
    }

    class b extends DataSetObserver {
        private Parcelable a;
        final /* synthetic */ ExtendableListView b;

        b(ExtendableListView r1) {
            this.b = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ExtendableListView.c(this.b, true);
            ExtendableListView r0 = this.b;
            ExtendableListView.h(r0, ExtendableListView.d(r0));
            ExtendableListView r1 = this.b;
            ExtendableListView.e(r1, r1.getAdapter().getCount());
            ExtendableListView.i(this.b).c();
            if (this.b.getAdapter().hasStableIds() == true) goto L5;
        L11:
            this.b.v0();
        L12:
            ExtendableListView.j(this.b);
            this.b.requestLayout();
            return;
        L5:
            if (this.a == null) goto L11;
            if (ExtendableListView.g(this.b) != 0) goto L11;
            if (ExtendableListView.d(this.b) <= 0) goto L11;
            this.b.onRestoreInstanceState(this.a);
            this.a = null;
            goto L12
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ExtendableListView.c(this.b, true);
            if (this.b.getAdapter().hasStableIds() == false) goto L5;
            this.a = this.b.onSaveInstanceState();
        L5:
            ExtendableListView r0 = this.b;
            ExtendableListView.h(r0, ExtendableListView.d(r0));
            ExtendableListView.e(this.b, 0);
            ExtendableListView r1 = this.b;
            r1.j = false;
            ExtendableListView.j(r1);
            this.b.requestLayout();
        }
    }

    private class c extends h implements Runnable {
        final /* synthetic */ ExtendableListView c;

        private c(ExtendableListView r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ c(ExtendableListView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = ExtendableListView.t(this.c);
            View r1 = this.c.getChildAt(r0);
            if (r1 == null) goto L14;
            int r2 = ExtendableListView.t(this.c);
            ExtendableListView r3 = this.c;
            long r4 = r3.g.getItemId(ExtendableListView.t(r3) + this.c.b);
            if (b() == true) goto L7;
        L9:
            boolean r5 = false;
        L10:
            if (r5 == false) goto L12;
            ExtendableListView.q(this.c, 0);
            this.c.setPressed(false);
            r1.setPressed(false);
            return;
        L12:
            ExtendableListView.q(this.c, 5);
            return;
        L7:
            if (ExtendableListView.a(this.c) == true) goto L9;
            ExtendableListView r6 = this.c;
            r5 = ExtendableListView.v(r6, r1, r2 + r6.b, r4);
            goto L10
        }
    }

    final class d implements Runnable {
        final /* synthetic */ ExtendableListView a;

        d(ExtendableListView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ExtendableListView.o(this.a) != 3) goto L18;
            ExtendableListView.q(this.a, 4);
            ExtendableListView r0 = this.a;
            View r1 = r0.getChildAt(ExtendableListView.t(r0));
            if (r1 != null) goto L7;
            return;
        L7:
            if (r1.hasFocusable() == true) goto L20;
            ExtendableListView.w(this.a, 0);
            if (ExtendableListView.a(this.a) == true) goto L16;
            this.a.layoutChildren();
            r1.setPressed(true);
            this.a.setPressed(true);
            int r2 = ViewConfiguration.getLongPressTimeout();
            if (this.a.isLongClickable() == false) goto L16;
            if (ExtendableListView.x(this.a) != null) goto L15;
            ExtendableListView r3 = this.a;
            ExtendableListView.y(r3, new c(r3, null));
        L15:
            ExtendableListView.x(this.a).a();
            ExtendableListView r4 = this.a;
            r4.postDelayed(ExtendableListView.x(r4), r2);
            return;
        L16:
            ExtendableListView.q(this.a, 5);
            return;
        L20:
            return;
        }
    }

    private class e implements Runnable {
        private final Scroller a;
        private int b;
        final /* synthetic */ ExtendableListView c;

        e(ExtendableListView r2) {
            this.c = r2;
            this.a = new Scroller(r2.getContext());
        }

        static /* synthetic */ void a(e r0) {
            r0.b();
        }

        private void b() {
            this.b = 0;
            ExtendableListView.q(this.c, 0);
            this.c.w0(0);
            this.c.removeCallbacks(this);
            this.a.forceFinished(true);
        }

        void c(int r11) {
            if (r11 >= 0) goto L4;
            int r3 = Integer.MAX_VALUE;
        L5:
            this.b = r3;
            this.a.forceFinished(true);
            this.a.fling(0, r3, 0, r11, 0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
            ExtendableListView.q(this.c, 2);
            ExtendableListView.b(this.c, this);
            return;
        L4:
            r3 = 0;
            goto L5
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ExtendableListView.o(this.c) == 2) goto L6;
            return;
        L6:
            if (ExtendableListView.d(this.c) != 0) goto L8;
        L20:
            b();
            return;
        L8:
            if (this.c.getChildCount() == 0) goto L20;
            Scroller r0 = this.a;
            boolean r1 = r0.computeScrollOffset();
            int r2 = r0.getCurrY();
            int r3 = this.b - r2;
            ExtendableListView r4 = this.c;
            if (r3 <= 0) goto L13;
            ExtendableListView.u(r4, r4.b);
            int r5 = Math.min(((this.c.getHeight() - this.c.getPaddingBottom()) - this.c.getPaddingTop()) - 1, r3);
        L14:
            boolean r6 = ExtendableListView.f(this.c, r5, r5);
            if (r1 == false) goto L18;
            if (r6 == true) goto L18;
            this.c.invalidate();
            this.b = r2;
            ExtendableListView.b(this.c, this);
            return;
        L18:
            b();
            return;
        L13:
            int r7 = r4.getChildCount() - 1;
            ExtendableListView r8 = this.c;
            ExtendableListView.u(r8, r8.b + r7);
            r5 = Math.max(-(((this.c.getHeight() - this.c.getPaddingBottom()) - this.c.getPaddingTop()) - 1), r3);
            goto L14
        }
    }

    private class f extends h implements Runnable {
        int c;
        final /* synthetic */ ExtendableListView d;

        private f(ExtendableListView r2) {
            this.d = r2;
            super(r2, null);
        }

        /* synthetic */ f(ExtendableListView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ExtendableListView.a(this.d) == false) goto L5;
            return;
        L5:
            ExtendableListView r0 = this.d;
            ListAdapter r1 = r0.g;
            int r2 = this.c;
            if (r1 != null) goto L8;
            return;
        L8:
            if (ExtendableListView.d(r0) > 0) goto L10;
            return;
        L10:
            if (r2 != (-1)) goto L12;
            return;
        L12:
            if (r2 < r1.getCount()) goto L14;
            return;
        L14:
            if (b() == false) goto L23;
            View r3 = this.d.getChildAt(r2);
            if (r3 == null) goto L24;
            ExtendableListView r4 = this.d;
            int r5 = r2 + r4.b;
            r4.performItemClick(r3, r5, r1.getItemId(r5));
            return;
        L24:
            return;
        }
    }

    class g {
        private int a;
        private View[] b;
        private ArrayList<View>[] c;
        private int d;
        private ArrayList<View> e;
        private ArrayList<View> f;
        private i<View> g;
        final /* synthetic */ ExtendableListView h;

        g(ExtendableListView r1) {
            this.h = r1;
            this.b = new View[0];
        }

        private void h() {
            int r0 = this.b.length;
            int r1 = this.d;
            ArrayList<View>[] r2 = this.c;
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
            ExtendableListView.p(this.h, r5.remove(r8), false);
            r9 = r9 + 1;
            r8 = r8 - 1;
            goto L5
        L7:
            r4 = r4 + 1;
            goto L3
        L9:
            if (this.g != null) goto L11;
            return;
        L11:
            if (r3 >= this.g.o()) goto L22;
            if (ViewCompat.Y(this.g.p(r3)) == true) goto L15;
            this.g.n(r3);
            r3 = r3 - 1;
        L15:
            r3 = r3 + 1;
            goto L11
        }

        void a(View r4, int r5) {
            LayoutParams r0 = (LayoutParams) r4.getLayoutParams();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.b = r5;
            int r1 = r0.d;
            boolean r2 = ViewCompat.Y(r4);
            if (l(r1) == false) goto L16;
            if (r2 == true) goto L16;
            if (this.d != 1) goto L12;
            ArrayList<View> r6 = this.e;
        L13:
            r6.add(r4);
            return;
        L12:
            r6 = this.c[r1];
        L16:
            if (r1 != (-2)) goto L19;
            if (r2 == true) goto L19;
        L22:
            if (r2 == true) goto L24;
            return;
        L24:
            if (this.g != null) goto L26;
            this.g = new i();
        L26:
            this.g.l(r5, r4);
            return;
        L19:
            if (this.f != null) goto L21;
            this.f = new ArrayList();
        L21:
            this.f.add(r4);
            goto L22
        }

        void b() {
            int r0 = this.d;
            if (r0 != 1) goto L7;
            ArrayList<View> r1 = this.e;
            int r2 = r1.size();
            int r3 = 0;
        L5:
            if (r3 >= r2) goto L13;
            ExtendableListView.k(this.h, r1.remove((r2 - 1) - r3), false);
            r3 = r3 + 1;
        L13:
            i<View> r4 = this.g;
            if (r4 == null) goto L20;
            r4.c();
            return;
        L20:
            return;
        L7:
            int r5 = 0;
        L8:
            if (r5 >= r0) goto L13;
            ArrayList<View> r6 = this.c[r5];
            int r7 = r6.size();
            int r8 = 0;
        L10:
            if (r8 >= r7) goto L12;
            ExtendableListView.l(this.h, r6.remove((r7 - 1) - r8), false);
            r8 = r8 + 1;
            goto L10
        L12:
            r5 = r5 + 1;
            goto L8
        }

        void c() {
            i<View> r0 = this.g;
            if (r0 == null) goto L6;
            r0.c();
            return;
        }

        void d(int r5, int r6) {
            if (this.b.length >= r5) goto L5;
            this.b = new View[r5];
        L5:
            this.a = r6;
            View[] r7 = this.b;
            int r0 = 0;
        L6:
            if (r0 >= r5) goto L13;
            View r1 = this.h.getChildAt(r0);
            LayoutParams r2 = (LayoutParams) r1.getLayoutParams();
            if (r2 == null) goto L12;
            if (r2.d == (-2)) goto L12;
            r7[r0] = r1;
        L12:
            r0 = r0 + 1;
            goto L6
        }

        View e(int r4) {
            int r5 = r4 - this.a;
            View[] r0 = this.b;
            if (r5 >= 0) goto L5;
        L8:
            return null;
        L5:
            if (r5 >= r0.length) goto L8;
            View r2 = r0[r5];
            r0[r5] = null;
            return r2;
        }

        View f(int r4) {
            if (this.d != 1) goto L7;
            ArrayList<View> r0 = this.e;
        L6:
            return ExtendableListView.y0(r0, r4);
        L7:
            int r1 = this.h.g.getItemViewType(r4);
            if (r1 < 0) goto L12;
            ArrayList<View>[] r2 = this.c;
            if (r1 >= r2.length) goto L14;
            r0 = r2[r1];
            goto L6
        L14:
            return null;
        L12:
            return null;
        }

        public void g() {
            int r0 = this.d;
            int r1 = 0;
            if (r0 != 1) goto L7;
            ArrayList<View> r2 = this.e;
            int r3 = r2.size();
            int r4 = 0;
        L5:
            if (r4 >= r3) goto L13;
            r2.get(r4).forceLayout();
            r4 = r4 + 1;
        L13:
            i<View> r5 = this.g;
            if (r5 == null) goto L18;
            int r6 = r5.o();
        L16:
            if (r1 >= r6) goto L23;
            this.g.p(r1).forceLayout();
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
            ArrayList<View> r8 = this.c[r7];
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

        void i() {
            ArrayList<View> r0 = this.f;
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = r0.size();
            int r2 = 0;
        L6:
            if (r2 >= r1) goto L8;
            ExtendableListView.m(this.h, this.f.get(r2), false);
            r2 = r2 + 1;
            goto L6
        L8:
            this.f.clear();
        }

        void j() {
            View[] r0 = this.b;
            if (this.d <= 1) goto L5;
            boolean r1 = true;
        L6:
            ArrayList<View> r4 = this.e;
            int r5 = r0.length - 1;
        L7:
            if (r5 < 0) goto L27;
            View r3 = r0[r5];
            if (r3 == null) goto L26;
            LayoutParams r6 = (LayoutParams) r3.getLayoutParams();
            r0[r5] = null;
            boolean r7 = ViewCompat.Y(r3);
            int r8 = r6.d;
            if (l(r8) == false) goto L18;
            if (r7 == true) goto L18;
            if (r1 == false) goto L16;
            r4 = this.c[r8];
        L16:
            r6.b = this.a + r5;
            r4.add(r3);
        L18:
            if (r8 != (-2)) goto L20;
            if (r7 == true) goto L20;
        L21:
            if (r7 == false) goto L26;
            if (this.g != null) goto L25;
            this.g = new i();
        L25:
            this.g.l(this.a + r5, r3);
        L20:
            ExtendableListView.n(this.h, r3, false);
        L26:
            r5 = r5 - 1;
            goto L7
        L27:
            h();
            return;
        L5:
            r1 = false;
            goto L6
        }

        public void k(int r5) {
            if (r5 < 1) goto L10;
            ArrayList<View>[] r0 = new ArrayList[r5];
            int r2 = 0;
        L5:
            if (r2 >= r5) goto L7;
            r0[r2] = new ArrayList();
            r2 = r2 + 1;
            goto L5
        L7:
            this.d = r5;
            this.e = r0[0];
            this.c = r0;
            return;
        L10:
            throw new IllegalArgumentException("Can't have a viewTypeCount < 1");
        }

        public boolean l(int r1) {
            if (r1 < 0) goto L4;
            return true;
        L4:
            return false;
        }
    }

    private class h {
        private int a;
        final /* synthetic */ ExtendableListView b;

        private h(ExtendableListView r1) {
            this.b = r1;
        }

        /* synthetic */ h(ExtendableListView r1, a r2) {
            this(r1);
        }

        public void a() {
            this.a = ExtendableListView.r(this.b);
        }

        public boolean b() {
            if (this.b.hasWindowFocus() == true) goto L5;
        L7:
            return false;
        L5:
            if (ExtendableListView.s(this.b) != this.a) goto L7;
            return true;
        }
    }

    public ExtendableListView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new boolean[1];
        this.h = Long.MIN_VALUE;
        this.x = -1;
        setWillNotDraw(false);
        setClipToPadding(false);
        setFocusableInTouchMode(false);
        ViewConfiguration r4 = ViewConfiguration.get(r1);
        this.o = r4.getScaledTouchSlop();
        this.p = r4.getScaledMaximumFlingVelocity();
        this.q = r4.getScaledMinimumFlingVelocity();
        this.D = new g(this);
        this.E = new b(this);
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.k = 0;
    }

    private void A() {
        if (getChildCount() <= 0) goto L10;
        int r0 = getHighestChildTop() - getListPaddingTop();
        if (r0 >= 0) goto L7;
        r0 = 0;
    L7:
        if (r0 == 0) goto L11;
        d0(-r0);
        return;
    L11:
        return;
    }

    private void A0(View r15, int r16, int r17, boolean r18, boolean r19, boolean r20) {
        boolean r0 = r15.isSelected();
        int r3 = this.l;
        if (r3 <= 3) goto L8;
        if (r3 >= 1) goto L8;
        if (this.v != r16) goto L8;
        boolean r4 = true;
    L10:
        if (r4 == r15.isPressed()) goto L12;
        boolean r5 = true;
    L13:
        if (r20 == false) goto L19;
        if (r0 == true) goto L19;
        if (r15.isLayoutRequested() == true) goto L19;
        boolean r7 = false;
    L20:
        int r9 = this.g.getItemViewType(r16);
        if (r9 != (-2)) goto L23;
        LayoutParams r11 = N(r15);
    L24:
        r11.d = r9;
        r11.b = r16;
        int r12 = -1;
        if (r20 == false) goto L27;
    L36:
        if (r18 == true) goto L39;
        r12 = 0;
    L39:
        attachViewToParent(r15, r12, r11);
    L40:
        if (r0 == false) goto L42;
        r15.setSelected(false);
    L42:
        if (r5 == false) goto L44;
        r15.setPressed(r4);
    L44:
        if (r7 == false) goto L46;
        h0(r15, r11);
    L47:
        int r1 = r15.getMeasuredWidth();
        int r6 = r15.getMeasuredHeight();
        if (r18 == false) goto L50;
        int r8 = r17;
    L51:
        int r10 = P(r16);
        if (r7 == false) goto L54;
        g0(r15, r16, r18, r10, r8, r10 + r1, r8 + r6);
        return;
    L54:
        i0(r15, r16, r18, r10, r8);
        return;
    L50:
        r8 = r17 - r6;
        goto L51
    L46:
        cleanupLayoutState(r15);
        goto L47
    L27:
        if (r11.a == false) goto L30;
        if (r9 == (-2)) goto L36;
    L30:
        if (r9 != (-2)) goto L32;
        r11.a = true;
    L32:
        if (r18 == true) goto L35;
        r12 = 0;
    L35:
        addViewInLayout(r15, r12, r11, true);
        goto L40
    L23:
        r11 = L(r15);
    L19:
        r7 = true;
        goto L20
    L12:
        r5 = false;
    L8:
        r4 = false;
        goto L10
    }

    private void B(ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<com.handmark.pulltorefresh.library.extras_view.a.C0411a> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        ViewGroup.LayoutParams r0 = r4.next().a.getLayoutParams();
        if ((r0 instanceof LayoutParams) == false) goto L6;
        ((LayoutParams) r0).a = false;
        goto L6
    }

    private void B0(float r2) {
        if (this.G != null) goto L5;
        this.G = new e(this);
    L5:
        this.G.c((int) (-r2));
    }

    private void C() {
        B(this.K);
        B(this.L);
        removeAllViewsInLayout();
        this.b = 0;
        this.A = false;
        this.D.b();
        this.j = false;
        this.N = null;
        this.k = 0;
        invalidate();
    }

    private boolean C0(int r5) {
        int r0 = r5 - this.s;
        int r1 = Math.abs(r0);
        int r2 = this.o;
        if (r1 <= r2) goto L19;
        this.l = 1;
        if (r0 > 0) goto L8;
        r2 = -r2;
    L8:
        this.u = r2;
        Handler r3 = getHandler();
        if (r3 == null) goto L11;
        r3.removeCallbacks(this.f844J);
    L11:
        setPressed(false);
        View r4 = getChildAt(this.v);
        if (r4 == null) goto L14;
        r4.setPressed(false);
    L14:
        ViewParent r6 = getParent();
        if (r6 == null) goto L17;
        r6.requestDisallowInterceptTouchEvent(true);
    L17:
        z0(r5);
        return true;
    L19:
        return false;
    }

    private void D(int r3) {
        if (((this.b + r3) - 1) != (this.B - 1)) goto L18;
        if (r3 <= 0) goto L19;
        int r0 = ((getBottom() - getTop()) - getListPaddingBottom()) - getLowestChildBottom();
        int r4 = getHighestChildTop();
        if (r0 > 0) goto L8;
        return;
    L8:
        if (this.b > 0) goto L12;
        if (r4 < getListPaddingTop()) goto L12;
        return;
    L12:
        if (this.b != 0) goto L14;
        r0 = Math.min(r0, getListPaddingTop() - r4);
    L14:
        d0(r0);
        int r5 = this.b;
        if (r5 <= 0) goto L22;
        int r6 = r5 - 1;
        J(r6, S(r6));
        A();
        return;
    L22:
        return;
    L19:
        return;
    }

    private void D0() {
        e r0 = this.G;
        if (r0 == null) goto L6;
        e.a(r0);
        return;
    }

    private void E(int r6) {
        if (this.b != 0) goto L22;
        if (r6 <= 0) goto L23;
        int r0 = getHighestChildTop();
        int r1 = getListPaddingTop();
        int r2 = (getTop() - getBottom()) - getListPaddingBottom();
        int r3 = r0 - r1;
        int r4 = getLowestChildBottom();
        int r5 = (this.b + r6) - 1;
        if (r3 <= 0) goto L24;
        int r7 = this.B;
        if (r5 < (r7 - 1)) goto L15;
        if (r4 > r2) goto L15;
        if (r5 != (r7 - 1)) goto L25;
    L20:
        A();
        return;
    L25:
        return;
    L15:
        if (r5 != (r7 - 1)) goto L17;
        r3 = Math.min(r3, r4 - r2);
    L17:
        d0(-r3);
        if (r5 >= (this.B - 1)) goto L26;
        int r8 = r5 + 1;
        F(r8, R(r8));
        goto L20
    L26:
        return;
    L24:
        return;
    L23:
        return;
    }

    private void E0() {
        if (getAdapter() != null) goto L5;
    L8:
        boolean r0 = true;
    L10:
        if (isInFilterMode() == false) goto L12;
        r0 = false;
    L12:
        View r2 = getEmptyView();
        if (r0 == false) goto L20;
        if (r2 == null) goto L16;
        r2.setVisibility(0);
        setVisibility(8);
    L18:
        if (this.A == false) goto L24;
        onLayout(false, getLeft(), getTop(), getRight(), getBottom());
        return;
    L24:
        return;
    L16:
        setVisibility(0);
        goto L18
    L20:
        if (r2 == null) goto L22;
        r2.setVisibility(8);
    L22:
        setVisibility(0);
        return;
    L5:
        if (getAdapter().isEmpty() == true) goto L8;
        r0 = false;
        goto L10
    }

    private View F(int r4, int r5) {
        int r0 = getHeight();
        if (this.c == false) goto L5;
        r0 = r0 - getListPaddingBottom();
    L5:
        if (r5 < r0) goto L9;
        if (U() == true) goto L9;
        return null;
    L9:
        if (r4 >= this.B) goto L16;
        Z(r4, r5, true, false);
        r4 = r4 + 1;
        r5 = R(r4);
        goto L5
    L16:
        return null;
    }

    private View G(int r3) {
        int r0 = Math.min(this.b, this.B - 1);
        this.b = r0;
        if (r0 >= 0) goto L6;
        this.b = 0;
    L6:
        return F(this.b, r3);
    }

    private View I(int r3, int r4) {
        Z(r3, r4, true, false);
        this.b = r3;
        int r5 = r3 - 1;
        int r1 = S(r5);
        int r6 = r3 + 1;
        int r0 = R(r6);
        View r7 = J(r5, r1);
        A();
        View r8 = F(r6, r0);
        int r2 = getChildCount();
        if (r2 <= 0) goto L5;
        D(r2);
    L5:
        if (r7 == null) goto L7;
        return r7;
    L7:
        return r8;
    }

    private View J(int r4, int r5) {
        if (this.c == false) goto L5;
        int r0 = getListPaddingTop();
    L6:
        if (r5 <= r0) goto L8;
    L9:
        if (r4 < 0) goto L11;
        Z(r4, r5, false, false);
        r4 = r4 - 1;
        r5 = S(r4);
    L11:
        this.b = r4 + 1;
        return null;
    L8:
        if (V() == false) goto L11;
    L5:
        r0 = 0;
        goto L6
    }

    private int K(int r4) {
        int r0 = getChildCount();
        if (r0 <= 0) goto L11;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L15;
        if (r4 <= getChildAt(r1).getBottom()) goto L9;
        r1 = r1 + 1;
        goto L5
    L9:
        return this.b + r1;
    L15:
        return -1;
    L11:
        return -1;
    }

    private void W() {
        VelocityTracker r0 = this.n;
        if (r0 != null) goto L5;
        this.n = VelocityTracker.obtain();
        return;
    L5:
        r0.clear();
    }

    private void X() {
        if (this.n != null) goto L6;
        this.n = VelocityTracker.obtain();
        return;
    }

    private View Z(int r9, int r10, boolean r11, boolean r12) {
        e0(r9, r11);
        if (this.A == true) goto L8;
        View r0 = this.D.e(r9);
        if (r0 == null) goto L8;
        A0(r0, r9, r10, r11, r12, true);
        return r0;
    L8:
        View r1 = c0(r9, this.a);
        if (r1 == null) goto L11;
        A0(r1, r9, r10, r11, r12, this.a[0]);
    L11:
        return r1;
    }

    static /* synthetic */ boolean a(ExtendableListView r0) {
        return r0.A;
    }

    private boolean a0(int r18, int r19) {
        if (T() == true) goto L5;
        return true;
    L5:
        int r2 = getHighestChildTop();
        int r4 = getLowestChildBottom();
        if (this.c == false) goto L8;
        int r5 = getListPaddingTop();
        int r7 = getListPaddingBottom();
    L9:
        int r8 = getHeight();
        int r6 = r5 - getFirstChildTop();
        int r9 = getLastChildBottom() - (r8 - r7);
        int r10 = ((r8 - getListPaddingBottom()) - getListPaddingTop()) - 1;
        if (r19 >= 0) goto L12;
        int r1 = Math.max(-r10, r19);
    L13:
        int r11 = this.b;
        int r12 = getListPaddingTop();
        int r13 = r8 - getListPaddingBottom();
        int r14 = getChildCount();
        if (r11 != 0) goto L18;
        if (r2 < r12) goto L18;
        if (r1 < 0) goto L18;
        boolean r3 = true;
    L20:
        if ((r11 + r14) != this.B) goto L24;
        if (r4 > r13) goto L24;
        if (r1 > 0) goto L24;
        boolean r15 = true;
    L25:
        if (r3 == false) goto L30;
        if (r1 != 0) goto L92;
        return false;
    L92:
        return true;
    L30:
        if (r15 == false) goto L35;
        if (r1 != 0) goto L93;
        return false;
    L93:
        return true;
    L35:
        if (r1 >= 0) goto L37;
        boolean r16 = true;
    L38:
        int r17 = getHeaderViewsCount();
        int r110 = this.B - getFooterViewsCount();
        if (r16 == false) goto L54;
        int r20 = -r1;
        if (this.c == false) goto L43;
        r20 = r20 + getListPaddingTop();
    L43:
        int r111 = 0;
        int r112 = 0;
    L44:
        if (r111 >= r14) goto L53;
        View r113 = getChildAt(r111);
        if (r113.getBottom() >= r20) goto L53;
        r112 = r112 + 1;
        int r114 = r11 + r111;
        if (r114 < r17) goto L52;
        if (r114 >= r110) goto L52;
        this.D.a(r113, r114);
    L52:
        r111 = r111 + 1;
    L53:
        int r21 = 0;
    L67:
        this.z = true;
        if (r112 <= 0) goto L71;
        detachViewsFromParent(r21, r112);
        this.D.i();
        f0(r21, r112);
    L71:
        if (awakenScrollBars() == true) goto L73;
        invalidate();
    L73:
        d0(r1);
        if (r16 == false) goto L76;
        this.b += r112;
    L76:
        int r22 = Math.abs(r1);
        if (r6 < r22) goto L79;
        if (r9 < r22) goto L79;
    L80:
        this.z = false;
        Y();
        return false;
    L79:
        H(r16);
        goto L80
    L54:
        int r23 = r8 - r1;
        if (this.c == false) goto L57;
        r23 = r23 - getListPaddingBottom();
    L57:
        int r115 = r14 - 1;
        r21 = 0;
        r112 = 0;
    L58:
        if (r115 < 0) goto L67;
        View r116 = getChildAt(r115);
        if (r116.getTop() <= r23) goto L67;
        r112 = r112 + 1;
        int r24 = r11 + r115;
        if (r24 < r17) goto L66;
        if (r24 >= r110) goto L66;
        this.D.a(r116, r24);
    L66:
        int r117 = r115;
        r115 = r115 - 1;
        r21 = r117;
        goto L58
    L37:
        r16 = false;
    L24:
        r15 = false;
    L18:
        r3 = false;
        goto L20
    L12:
        r1 = Math.min(r10, r19);
        goto L13
    L8:
        r5 = 0;
        r7 = 0;
        goto L9
    }

    static /* synthetic */ void b(ExtendableListView r0, Runnable r1) {
        r0.t0(r1);
    }

    static /* synthetic */ boolean c(ExtendableListView r0, boolean r1) {
        r0.A = r1;
        return r1;
    }

    private View c0(int r4, boolean[] r5) {
        r5[0] = false;
        View r1 = this.D.f(r4);
        if (r1 == null) goto L9;
        View r2 = this.g.getView(r4, r1, this);
        if (r2 == r1) goto L7;
        this.D.a(r1, r4);
        return r2;
    L7:
        r5[0] = true;
        return r2;
    L9:
        return this.g.getView(r4, null, this);
    }

    static /* synthetic */ int d(ExtendableListView r0) {
        return r0.B;
    }

    static /* synthetic */ int e(ExtendableListView r0, int r1) {
        r0.B = r1;
        return r1;
    }

    static /* synthetic */ boolean f(ExtendableListView r0, int r1, int r2) {
        return r0.a0(r1, r2);
    }

    static /* synthetic */ int g(ExtendableListView r0) {
        return r0.C;
    }

    static /* synthetic */ int h(ExtendableListView r0, int r1) {
        r0.C = r1;
        return r1;
    }

    static /* synthetic */ g i(ExtendableListView r0) {
        return r0.D;
    }

    static /* synthetic */ void j(ExtendableListView r0) {
        r0.E0();
    }

    private void j0(MotionEvent r4) {
        int r0 = (r4.getAction() & 65280) >> 8;
        if (r4.getPointerId(r0) != this.x) goto L9;
        if (r0 != 0) goto L6;
        int r1 = 1;
    L7:
        this.t = (int) r4.getX(r1);
        this.s = (int) r4.getY(r1);
        this.x = r4.getPointerId(r1);
        u0();
        return;
    L6:
        r1 = 0;
        goto L7
    }

    static /* synthetic */ void k(ExtendableListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    static /* synthetic */ void l(ExtendableListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    private boolean l0(MotionEvent r2) {
        this.l = 0;
        setPressed(false);
        View r0 = getChildAt(this.v);
        if (r0 == null) goto L5;
        r0.setPressed(false);
    L5:
        invalidate();
        Handler r3 = getHandler();
        if (r3 == null) goto L8;
        r3.removeCallbacks(this.f844J);
    L8:
        u0();
        this.x = -1;
        return true;
    }

    static /* synthetic */ void m(ExtendableListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    private boolean m0(MotionEvent r9) {
        int r0 = (int) r9.getX();
        int r1 = (int) r9.getY();
        int r2 = pointToPosition(r0, r1);
        this.n.clear();
        this.x = n0.d(r9, 0);
        if (this.l == 2) goto L17;
        if (this.A == true) goto L17;
        if (r2 < 0) goto L17;
        if (getAdapter().isEnabled(this.b + r2) == false) goto L17;
        this.l = 3;
        if (this.I != null) goto L12;
        this.I = new d(this);
    L12:
        postDelayed(this.I, ViewConfiguration.getTapTimeout());
        if (r9.getEdgeFlags() == 0) goto L19;
        if (r2 >= 0) goto L19;
        return false;
    L19:
        this.t = r0;
        this.s = r1;
        this.v = r2;
        this.w = Integer.MIN_VALUE;
        return true;
    L17:
        if (this.l != 2) goto L19;
        this.l = 1;
        this.u = 0;
        r2 = K(r1);
        goto L19
    }

    static /* synthetic */ void n(ExtendableListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    private boolean n0(MotionEvent r4) {
        int r0 = n0.a(r4, this.x);
        if (r0 >= 0) goto L6;
        Log.e("ExtendableListView", "onTouchMove could not find pointer with id " + this.x + " - did ExtendableListView receive an inconsistent event stream?");
        return false;
    L6:
        int r5 = (int) n0.f(r4, r0);
        if (this.A == false) goto L9;
        layoutChildren();
    L9:
        int r1 = this.l;
        if (r1 != 1) goto L12;
        z0(r5);
    L20:
        return true;
    L12:
        if (r1 != 3) goto L14;
    L18:
        C0(r5);
        goto L20
    L14:
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L18;
        goto L18
    }

    static /* synthetic */ int o(ExtendableListView r0) {
        return r0.l;
    }

    private boolean o0(MotionEvent r2) {
        j0(r2);
        int r3 = this.t;
        int r0 = this.s;
        int r4 = pointToPosition(r3, r0);
        if (r4 < 0) goto L5;
        this.v = r4;
    L5:
        this.w = r0;
        return true;
    }

    static /* synthetic */ void p(ExtendableListView r0, View r1, boolean r2) {
        r0.removeDetachedView(r1, r2);
    }

    private boolean p0(MotionEvent r4) {
        int r0 = this.l;
        if (r0 == 1) goto L18;
        if (r0 == 3) goto L16;
        if (r0 == 4) goto L16;
        if (r0 == 5) goto L16;
        setPressed(false);
        invalidate();
        Handler r5 = getHandler();
        if (r5 == null) goto L13;
        r5.removeCallbacks(this.f844J);
    L13:
        u0();
        this.x = -1;
        return true;
    L16:
        return r0(r4);
    L18:
        return q0(r4);
    }

    static /* synthetic */ int q(ExtendableListView r0, int r1) {
        r0.l = r1;
        return r1;
    }

    private boolean q0(MotionEvent r5) {
        if (T() == false) goto L19;
        int r6 = getFirstChildTop();
        int r2 = getLastChildBottom();
        if (this.b == 0) goto L7;
    L13:
        boolean r7 = false;
    L14:
        if (r7 == true) goto L19;
        this.n.computeCurrentVelocity(1000, this.p);
        float r8 = this.n.getYVelocity(this.x);
        if (Math.abs(r8) <= this.q) goto L19;
        B0(r8);
        this.l = 2;
        this.s = 0;
        invalidate();
        return true;
    L7:
        if (r6 < getListPaddingTop()) goto L13;
        if ((this.b + getChildCount()) >= this.B) goto L13;
        if (r2 > (getHeight() - getListPaddingBottom())) goto L13;
        r7 = true;
    L19:
        D0();
        u0();
        this.l = 0;
        return true;
    }

    static /* synthetic */ int r(ExtendableListView r0) {
        return r0.getWindowAttachCount();
    }

    private boolean r0(MotionEvent r9) {
        int r10 = this.v;
        if (r10 < 0) goto L39;
        View r2 = getChildAt(r10);
        if (r2 == null) goto L39;
        if (r2.hasFocusable() == true) goto L39;
        if (this.l == 3) goto L12;
        r2.setPressed(false);
    L12:
        if (this.H != null) goto L14;
        invalidate();
        this.H = new f(this, null);
    L14:
        f r3 = this.H;
        r3.c = r10;
        r3.a();
        int r5 = this.l;
        if (r5 == 3) goto L24;
        if (r5 == 4) goto L24;
        if (this.A == true) goto L39;
        if (r10 < 0) goto L39;
        if (this.g.isEnabled(r10 + this.b) == false) goto L39;
        post(r3);
    L24:
        Handler r6 = getHandler();
        if (r6 != null) goto L27;
    L31:
        this.k = 0;
        if (this.A == true) goto L37;
        if (r10 < 0) goto L37;
        if (this.g.isEnabled(r10 + this.b) == false) goto L37;
        this.l = 4;
        layoutChildren();
        r2.setPressed(true);
        setPressed(true);
        postDelayed(new a(this, r2, r3), ViewConfiguration.getPressedStateDuration());
    L38:
        return true;
    L37:
        this.l = 0;
        goto L38
    L27:
        if (this.l != 3) goto L29;
        Runnable r4 = this.I;
    L30:
        r6.removeCallbacks(r4);
        goto L31
    L29:
        r4 = this.f844J;
    L39:
        this.l = 0;
        return true;
    }

    static /* synthetic */ int s(ExtendableListView r0) {
        return r0.getWindowAttachCount();
    }

    private boolean s0(View r8, int r9, long r10) {
        AdapterView.OnItemLongClickListener r0 = getOnItemLongClickListener();
        if (r0 == null) goto L5;
        boolean r11 = r0.onItemLongClick(this, r8, r9, r10);
    L6:
        if (r11 == false) goto L8;
        performHapticFeedback(0);
    L8:
        return r11;
    L5:
        r11 = false;
        goto L6
    }

    static /* synthetic */ int t(ExtendableListView r0) {
        return r0.v;
    }

    private void t0(Runnable r1) {
        ViewCompat.p0(this, r1);
    }

    static /* synthetic */ int u(ExtendableListView r0, int r1) {
        r0.v = r1;
        return r1;
    }

    private void u0() {
        VelocityTracker r0 = this.n;
        if (r0 == null) goto L6;
        r0.recycle();
        this.n = null;
        return;
    }

    static /* synthetic */ boolean v(ExtendableListView r0, View r1, int r2, long r3) {
        return r0.s0(r1, r2, r3);
    }

    static /* synthetic */ int w(ExtendableListView r0, int r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ c x(ExtendableListView r0) {
        return r0.f844J;
    }

    static /* synthetic */ c y(ExtendableListView r0, c r1) {
        r0.f844J = r1;
        return r1;
    }

    static View y0(ArrayList<View> r4, int r5) {
        int r0 = r4.size();
        if (r0 <= 0) goto L13;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L12;
        View r2 = r4.get(r1);
        if (((LayoutParams) r2.getLayoutParams()).b == r5) goto L8;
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

    private void z0(int r7) {
        int r0 = r7 - this.s;
        int r1 = r0 - this.u;
        int r2 = this.w;
        if (r2 == Integer.MIN_VALUE) goto L5;
        int r3 = r7 - r2;
    L7:
        if (this.l != 1) goto L25;
        if (r7 != r2) goto L10;
        return;
    L10:
        if (Math.abs(r0) <= this.o) goto L14;
        ViewParent r4 = getParent();
        if (r4 == null) goto L14;
        r4.requestDisallowInterceptTouchEvent(true);
    L14:
        int r5 = this.v;
        if (r5 < 0) goto L17;
        int r6 = r5 - this.b;
    L18:
        if (r3 == 0) goto L21;
        a0(r1, r3);
    L21:
        if (getChildAt(r6) == null) goto L23;
        this.s = r7;
    L23:
        this.w = r7;
        return;
    L17:
        r6 = getChildCount() / 2;
        goto L18
    L25:
        return;
    L5:
        r3 = r1;
        goto L7
    }

    protected void H(boolean r3) {
        int r0 = getChildCount();
        if (r3 == false) goto L5;
        int r1 = this.b + r0;
        F(r1, Q(r1));
    L6:
        z(r3);
        return;
    L5:
        int r2 = this.b - 1;
        J(r2, O(r2));
        goto L6
    }

    protected LayoutParams L(View r1) {
        return N(r1);
    }

    protected LayoutParams M() {
        return new LayoutParams(-1, -2, 0);
    }

    protected LayoutParams N(View r2) {
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if (r3 != null) goto L5;
        LayoutParams r4 = null;
    L9:
        if (r4 == null) goto L11;
        return r4;
    L11:
        return M();
    L5:
        if ((r3 instanceof LayoutParams) == false) goto L7;
        r4 = (LayoutParams) r3;
        goto L9
    L7:
        r4 = new LayoutParams(r3);
        goto L9
    }

    protected int O(int r3) {
        int r4 = getChildCount();
        if (this.c == false) goto L5;
        int r0 = getListPaddingBottom();
    L6:
        if (r4 <= 0) goto L9;
        return getChildAt(0).getTop();
    L9:
        return getHeight() - r0;
    L5:
        r0 = 0;
        goto L6
    }

    protected int P(int r1) {
        return getListPaddingLeft();
    }

    protected int Q(int r2) {
        int r3 = getChildCount();
        if (this.c == false) goto L5;
        int r0 = getListPaddingTop();
    L6:
        if (r3 > 0) goto L8;
        return r0;
    L8:
        return getChildAt(r3 - 1).getBottom();
    L5:
        r0 = 0;
        goto L6
    }

    protected int R(int r1) {
        int r2 = getChildCount();
        if (r2 > 0) goto L7;
        return 0;
    L7:
        return getChildAt(r2 - 1).getBottom();
    }

    protected int S(int r2) {
        int r3 = getChildCount();
        if (r3 != 0) goto L5;
        return 0;
    L5:
        if (r3 > 0) goto L7;
        return 0;
    L7:
        return getChildAt(0).getTop();
    }

    protected boolean T() {
        if (getChildCount() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    protected boolean U() {
        return false;
    }

    protected boolean V() {
        return false;
    }

    void Y() {
        AbsListView.OnScrollListener r0 = this.M;
        if (r0 == null) goto L6;
        r0.onScroll(this, this.b, getChildCount(), this.B);
        return;
    }

    public void b0() {
        int r0 = this.l;
        if (r0 == 0) goto L10;
        int r1 = 1;
        if (r0 == 1) goto L9;
        r1 = 2;
        if (r0 == 2) goto L9;
        return;
    L9:
        w0(r1);
        return;
    L10:
        w0(0);
    }

    protected void d0(int r4) {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        getChildAt(r1).offsetTopAndBottom(r4);
        r1 = r1 + 1;
        goto L3
    }

    protected void e0(int r1, boolean r2) {
    }

    protected void f0(int r1, int r2) {
    }

    protected void g0(View r1, int r2, boolean r3, int r4, int r5, int r6, int r7) {
        r1.layout(r4, r5, r6, r7);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return M();
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ Adapter getAdapter() {
        return getAdapter();
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.g;
    }

    @Override // android.widget.AdapterView
    public int getCount() {
        return this.B;
    }

    protected int getFirstChildTop() {
        if (T() == true) goto L5;
        return 0;
    L5:
        return getChildAt(0).getTop();
    }

    @Override // android.widget.AdapterView
    public int getFirstVisiblePosition() {
        return Math.max(0, this.b - getHeaderViewsCount());
    }

    public int getFooterViewsCount() {
        return this.L.size();
    }

    public int getHeaderViewsCount() {
        return this.K.size();
    }

    protected int getHighestChildTop() {
        if (T() == true) goto L5;
        return 0;
    L5:
        return getChildAt(0).getTop();
    }

    protected int getLastChildBottom() {
        if (T() == true) goto L7;
        return 0;
    L7:
        return getChildAt(getChildCount() - 1).getBottom();
    }

    @Override // android.widget.AdapterView
    public int getLastVisiblePosition() {
        int r0 = (this.b + getChildCount()) - 1;
        ListAdapter r1 = this.g;
        if (r1 == null) goto L5;
        int r2 = r1.getCount() - 1;
    L7:
        return Math.min(r0, r2);
    L5:
        r2 = 0;
        goto L7
    }

    protected int getLowestChildBottom() {
        if (T() == true) goto L7;
        return 0;
    L7:
        return getChildAt(getChildCount() - 1).getBottom();
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    protected void h0(View r4, LayoutParams r5) {
        int r0 = ViewGroup.getChildMeasureSpec(this.F, getListPaddingLeft() + getListPaddingRight(), ((AbsListView.LayoutParams) r5).width);
        int r6 = ((AbsListView.LayoutParams) r5).height;
        if (r6 <= 0) goto L5;
        int r7 = View.MeasureSpec.makeMeasureSpec(r6, 1073741824);
    L6:
        r4.measure(r0, r7);
        return;
    L5:
        r7 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L6
    }

    @Override // android.widget.AbsListView
    protected void handleDataChanged() {
        super.handleDataChanged();
        int r0 = this.B;
        if (r0 > 0) goto L5;
    L8:
        this.k = 1;
        this.j = false;
        this.N = null;
        return;
    L5:
        if (this.j == false) goto L8;
        this.j = false;
        this.N = null;
        this.k = 2;
        this.d = Math.min(Math.max(0, this.d), r0 - 1);
    }

    protected void i0(View r1, int r2, boolean r3, int r4, int r5) {
        r1.offsetLeftAndRight(r4 - r1.getLeft());
        r1.offsetTopAndBottom(r5 - r1.getTop());
    }

    protected void k0(int r1, int r2) {
        if (getChildCount() <= 0) goto L6;
        D0();
        this.D.b();
        this.A = true;
        v0();
        return;
    }

    @Override // android.widget.AbsListView
    protected void layoutChildren() {
        if (this.z == false) goto L5;
        return;
    L5:
        this.z = true;
        super.layoutChildren();     // Catch: Throwable -> L50
        invalidate();     // Catch: Throwable -> L50
        if (this.g != null) goto L11;
        C();     // Catch: Throwable -> L50
        Y();     // Catch: Throwable -> L50
        this.z = false;
        return;
    L11:
        int r2 = getListPaddingTop();     // Catch: Throwable -> L50
        int r3 = getChildCount();     // Catch: Throwable -> L50
        View r4 = null;
        if (this.k != 0) goto L14;
        r4 = getChildAt(0);     // Catch: Throwable -> L50
    L14:
        boolean r5 = this.A;     // Catch: Throwable -> L50
        if (r5 == false) goto L17;
        handleDataChanged();     // Catch: Throwable -> L50
    L17:
        int r6 = this.B;     // Catch: Throwable -> L50
        if (r6 != 0) goto L23;
        C();     // Catch: Throwable -> L50
        Y();     // Catch: Throwable -> L50
        this.z = false;
        return;
    L23:
        if (r6 != this.g.getCount()) goto L49;
        int r7 = this.b;     // Catch: Throwable -> L50
        g r8 = this.D;     // Catch: Throwable -> L50
        if (r5 == false) goto L29;
        int r9 = 0;
    L27:
        if (r9 >= r3) goto L30;
        r8.a(getChildAt(r9), r7 + r9);     // Catch: Throwable -> L50
        r9 = r9 + 1;     // Catch: Throwable -> L50
    L30:
        detachAllViewsFromParent();     // Catch: Throwable -> L50
        r8.i();     // Catch: Throwable -> L50
        int r10 = this.k;     // Catch: Throwable -> L50
        if (r10 != 1) goto L33;
        this.b = 0;     // Catch: Throwable -> L50
        x0();     // Catch: Throwable -> L50
        A();     // Catch: Throwable -> L50
        G(r2);     // Catch: Throwable -> L50
        A();     // Catch: Throwable -> L50
    L45:
        r8.j();     // Catch: Throwable -> L50
        this.A = false;     // Catch: Throwable -> L50
        this.j = false;     // Catch: Throwable -> L50
        this.k = 0;     // Catch: Throwable -> L50
        Y();     // Catch: Throwable -> L50
        this.z = false;
        return;
    L33:
        if (r10 == 2) goto L43;
        if (r3 != 0) goto L36;
        G(r2);     // Catch: Throwable -> L50
        goto L45
    L36:
        int r0 = this.b;     // Catch: Throwable -> L50
        if (r0 >= this.B) goto L42;
        if (r4 == null) goto L41;
        r2 = r4.getTop();     // Catch: Throwable -> L50
    L41:
        I(r0, r2);     // Catch: Throwable -> L50
        goto L45
    L42:
        I(0, r2);     // Catch: Throwable -> L50
        goto L45
    L43:
        r0 = this.d;     // Catch: Throwable -> L50
        r2 = this.f;     // Catch: Throwable -> L50
        goto L41
    L29:
        r8.d(r3, r7);     // Catch: Throwable -> L50
        goto L30
    L49:
        throw new IllegalStateException("The content of the adapter has changed but ExtendableListView did not receive a notification. Make sure the content of your adapter is not modified from a background thread, but only from the UI thread. [in ExtendableListView(" + getId() + ", " + getClass() + ") with Adapter(" + this.g.getClass() + ")]");     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        this.z = false;
        throw th;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ListAdapter r0 = this.g;
        if (r0 == null) goto L5;
        this.A = true;
        this.C = this.B;
        this.B = r0.getCount();
    L5:
        this.y = true;
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D.b();
        e r0 = this.G;
        if (r0 == null) goto L5;
        removeCallbacks(r0);
    L5:
        this.y = false;
    }

    @Override // android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r9) {
        int r0 = r9.getAction();
        if (this.y == true) goto L5;
        return false;
    L5:
        int r1 = r0 & 255;
        if (r1 != 0) goto L8;
        int r2 = this.l;
        int r5 = (int) r9.getX();
        int r6 = (int) r9.getY();
        this.x = r9.getPointerId(0);
        int r7 = K(r6);
        if (r2 == 2) goto L29;
        if (r7 < 0) goto L29;
        this.t = r5;
        this.s = r6;
        this.v = r7;
        this.l = 3;
    L29:
        this.w = Integer.MIN_VALUE;
        W();
        this.n.addMovement(r9);
        if (r2 != 2) goto L32;
        return true;
    L32:
        return false;
    L8:
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L24;
        if (r1 != 6) goto L32;
        j0(r9);
        goto L32
    L16:
        if (this.l != 3) goto L32;
        int r3 = r9.findPointerIndex(this.x);
        if (r3 != (-1)) goto L21;
        this.x = r9.getPointerId(0);
        r3 = 0;
    L21:
        int r4 = (int) r9.getY(r3);
        X();
        this.n.addMovement(r9);
        if (C0(r4) == false) goto L32;
        return true;
    L24:
        this.l = 0;
        this.x = -1;
        u0();
        w0(0);
        goto L32
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        if (this.g != null) goto L6;
        return;
    L6:
        if (r1 == false) goto L11;
        int r6 = getChildCount();
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L10;
        getChildAt(r7).forceLayout();
        r7 = r7 + 1;
        goto L8
    L10:
        this.D.g();
    L11:
        this.r = true;
        layoutChildren();
        this.r = false;
    }

    @Override // android.widget.AbsListView, android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        setMeasuredDimension(View.MeasureSpec.getSize(r2), View.MeasureSpec.getSize(r3));
        this.F = r2;
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable r7) {
        ListSavedState r8 = (ListSavedState) r7;
        super.onRestoreInstanceState(r8.getSuperState());
        this.A = true;
        this.i = r8.height;
        long r1 = r8.firstId;
        if (r1 < 0) goto L5;
        this.j = true;
        this.N = r8;
        this.h = r1;
        this.d = r8.position;
        this.f = r8.viewTop;
    L5:
        requestLayout();
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        ListSavedState r1 = new ListSavedState(super.onSaveInstanceState());
        ListSavedState r0 = this.N;
        if (r0 == null) goto L7;
        r1.selectedId = r0.selectedId;
        r1.firstId = r0.firstId;
        r1.viewTop = r0.viewTop;
        r1.position = r0.position;
        r1.height = r0.height;
        return r1;
    L7:
        if (getChildCount() > 0) goto L9;
    L11:
        boolean r2 = false;
    L12:
        r1.selectedId = getSelectedItemId();
        r1.height = getHeight();
        if (r2 == true) goto L15;
    L20:
        r1.viewTop = 0;
        r1.firstId = -1;
        r1.position = 0;
    L21:
        return r1;
    L15:
        if (this.b <= 0) goto L20;
        r1.viewTop = getChildAt(0).getTop();
        int r3 = this.b;
        int r4 = this.B;
        if (r3 < r4) goto L19;
        r3 = r4 - 1;
    L19:
        r1.position = r3;
        r1.firstId = this.g.getItemId(r3);
        goto L21
    L9:
        if (this.B <= 0) goto L11;
        r2 = true;
        goto L12
    }

    @Override // android.widget.AbsListView, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        k0(r1, r2);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        boolean r2 = false;
        if (isEnabled() == false) goto L5;
        X();
        this.n.addMovement(r4);
        if (T() == true) goto L14;
        return false;
    L14:
        int r0 = r4.getAction() & 255;
        if (r0 == 0) goto L28;
        if (r0 != 1) goto L18;
        r2 = p0(r4);
    L29:
        b0();
        return r2;
    L18:
        if (r0 != 2) goto L20;
        r2 = n0(r4);
        goto L29
    L20:
        if (r0 != 3) goto L22;
        r2 = l0(r4);
        goto L29
    L22:
        if (r0 != 6) goto L29;
        r2 = o0(r4);
        goto L29
    L28:
        r2 = m0(r4);
        goto L29
    L5:
        if (isClickable() == false) goto L7;
        return true;
    L7:
        if (isLongClickable() == true) goto L32;
        return false;
    L32:
        return true;
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onWindowFocusChanged(boolean r1) {
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r1) {
        if (r1 == false) goto L4;
        u0();
    L4:
        super.requestDisallowInterceptTouchEvent(r1);
    }

    @Override // android.widget.AbsListView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.z == false) goto L5;
        return;
    L5:
        if (this.r == true) goto L9;
        super.requestLayout();
        return;
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter r1) {
        setAdapter((ListAdapter) r1);
    }

    @Override // android.widget.AbsListView
    public void setAdapter(ListAdapter r4) {
        ListAdapter r0 = this.g;
        if (r0 == null) goto L6;
        r0.unregisterDataSetObserver(this.E);
    L6:
        if (this.K.size() <= 0) goto L8;
    L11:
        this.g = new com.handmark.pulltorefresh.library.extras_view.a(this.K, this.L, r4);
    L12:
        this.A = true;
        ListAdapter r5 = this.g;
        if (r5 == null) goto L15;
        int r6 = r5.getCount();
    L16:
        this.B = r6;
        ListAdapter r7 = this.g;
        if (r7 == null) goto L19;
        r7.registerDataSetObserver(this.E);
        this.D.k(this.g.getViewTypeCount());
    L19:
        requestLayout();
        return;
    L15:
        r6 = 0;
        goto L16
    L8:
        if (this.L.size() > 0) goto L11;
        this.g = r4;
        goto L12
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean r1) {
        super.setClipToPadding(r1);
        this.c = r1;
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener r1) {
        super.setOnScrollListener(r1);
        this.M = r1;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int r3) {
        if (r3 < 0) goto L8;
        this.k = 2;
        this.f = getListPaddingTop();
        this.b = 0;
        if (this.j == false) goto L6;
        this.d = r3;
        this.h = this.g.getItemId(r3);
    L6:
        requestLayout();
        return;
    }

    void v0() {
        if (getChildCount() <= 0) goto L15;
        this.j = true;
        this.i = getHeight();
        View r0 = getChildAt(0);
        ListAdapter r1 = getAdapter();
        int r2 = this.b;
        if (r2 >= 0) goto L7;
    L9:
        long r3 = -1;
    L10:
        this.h = r3;
        if (r0 == null) goto L13;
        this.f = r0.getTop();
    L13:
        this.d = this.b;
        return;
    L7:
        if (r2 >= r1.getCount()) goto L9;
        r3 = r1.getItemId(this.b);
        goto L10
    }

    void w0(int r2) {
        if (r2 == this.m) goto L8;
        this.m = r2;
        AbsListView.OnScrollListener r0 = this.M;
        if (r0 == null) goto L9;
        r0.onScrollStateChanged(this, r2);
        return;
    L9:
        return;
    }

    public void x0() {
    }

    protected void z(boolean r1) {
        if (r1 == false) goto L4;
        D(getChildCount());
        return;
    L4:
        E(getChildCount());
    }
}
