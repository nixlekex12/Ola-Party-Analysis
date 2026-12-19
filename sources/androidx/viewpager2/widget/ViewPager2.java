package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    static boolean v = true;
    private final Rect a;
    private final Rect b;
    private androidx.viewpager2.widget.b c;
    int d;
    boolean f;
    private RecyclerView.i g;
    private LinearLayoutManager h;
    private int i;
    private Parcelable j;
    RecyclerView k;
    private v l;
    androidx.viewpager2.widget.e m;
    private androidx.viewpager2.widget.b n;
    private androidx.viewpager2.widget.c o;
    private androidx.viewpager2.widget.d p;
    private RecyclerView.ItemAnimator q;
    private boolean r;
    private boolean s;
    private int t;
    e u;

    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface OffscreenPageLimit {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Orientation {
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        Parcelable mAdapterState;
        int mCurrentItem;
        int mRecyclerViewId;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r2) {
                return b(r2, null);
            }

            public SavedState b(Parcel r3, ClassLoader r4) {
                if (Build.VERSION.SDK_INT < 24) goto L6;
                return new SavedState(r3, r4);
            L6:
                return new SavedState(r3);
            }

            public SavedState[] c(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1, ClassLoader r2) {
                return b(r1, r2);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object[] newArray(int r1) {
                return c(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        SavedState(Parcel r2) {
            super(r2);
            readValues(r2, null);
        }

        @RequiresApi
        SavedState(Parcel r1, ClassLoader r2) {
            super(r1, r2);
            readValues(r1, r2);
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        private void readValues(Parcel r2, ClassLoader r3) {
            this.mRecyclerViewId = r2.readInt();
            this.mCurrentItem = r2.readInt();
            this.mAdapterState = r2.readParcelable(r3);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            super.writeToParcel(r2, r3);
            r2.writeInt(this.mRecyclerViewId);
            r2.writeInt(this.mCurrentItem);
            r2.writeParcelable(this.mAdapterState, r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ScrollState {
    }

    class a extends g {
        final /* synthetic */ ViewPager2 b;

        a(ViewPager2 r1) {
            this.b = r1;
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            ViewPager2 r0 = this.b;
            r0.f = true;
            r0.m.m();
        }
    }

    class b extends i {
        final /* synthetic */ ViewPager2 a;

        b(ViewPager2 r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int r1) {
            if (r1 != 0) goto L5;
            this.a.o();
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int r3) {
            ViewPager2 r0 = this.a;
            if (r0.d == r3) goto L6;
            r0.d = r3;
            r0.u.q();
            return;
        }
    }

    class c extends i {
        final /* synthetic */ ViewPager2 a;

        c(ViewPager2 r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int r2) {
            this.a.clearFocus();
            if (this.a.hasFocus() == false) goto L6;
            this.a.k.requestFocus(2);
            return;
        }
    }

    class d implements RecyclerView.n {
        final /* synthetic */ ViewPager2 a;

        d(ViewPager2 r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void a(@NonNull View r1) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void c(@NonNull View r3) {
            RecyclerView.LayoutParams r4 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) r4).width != (-1)) goto L8;
            if (((ViewGroup.MarginLayoutParams) r4).height != (-1)) goto L8;
            return;
        L8:
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    private abstract class e {
        final /* synthetic */ ViewPager2 a;

        private e(ViewPager2 r1) {
            this.a = r1;
        }

        /* synthetic */ e(ViewPager2 r1, a r2) {
            this(r1);
        }

        boolean a() {
            return false;
        }

        boolean b(int r1) {
            return false;
        }

        boolean c(int r1, Bundle r2) {
            return false;
        }

        boolean d() {
            return false;
        }

        void e(@Nullable RecyclerView.Adapter<?> r1) {
        }

        void f(@Nullable RecyclerView.Adapter<?> r1) {
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        void h(@NonNull androidx.viewpager2.widget.b r1, @NonNull RecyclerView r2) {
        }

        void i(AccessibilityNodeInfo r1) {
        }

        void j(@NonNull androidx.core.view.accessibility.j r1) {
        }

        boolean k(int r2) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean l(int r1, Bundle r2) {
            throw new IllegalStateException("Not implemented.");
        }

        void m() {
        }

        CharSequence n() {
            throw new IllegalStateException("Not implemented.");
        }

        void o(@NonNull AccessibilityEvent r1) {
        }

        void p() {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }
    }

    class f extends e {
        final /* synthetic */ ViewPager2 b;

        f(ViewPager2 r2) {
            this.b = r2;
            super(r2, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean b(int r2) {
            if (r2 == 8192) goto L7;
            if (r2 == 4096) goto L7;
        L9:
            return false;
        L7:
            if (this.b.e() == true) goto L9;
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void j(@NonNull androidx.core.view.accessibility.j r2) {
            if (this.b.e() == true) goto L6;
            r2.U(androidx.core.view.accessibility.j.a.r);
            r2.U(androidx.core.view.accessibility.j.a.q);
            r2.z0(false);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean k(int r1) {
            if (b(r1) == false) goto L7;
            return false;
        L7:
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence n() {
            if (d() == false) goto L7;
            return "androidx.viewpager.widget.ViewPager";
        L7:
            throw new IllegalStateException();
        }
    }

    private static abstract class g extends RecyclerView.i {
        private g() {
        }

        /* synthetic */ g(a r1) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeChanged(int r1, int r2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeChanged(int r1, int r2, @Nullable Object r3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeInserted(int r1, int r2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeMoved(int r1, int r2, int r3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeRemoved(int r1, int r2) {
            onChanged();
        }
    }

    private class h extends LinearLayoutManager {
        final /* synthetic */ ViewPager2 a;

        h(ViewPager2 r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void calculateExtraLayoutSpace(@NonNull RecyclerView.x r3, @NonNull int[] r4) {
            int r0 = this.a.getOffscreenPageLimit();
            if (r0 != (-1)) goto L6;
            super.calculateExtraLayoutSpace(r3, r4);
            return;
        L6:
            int r5 = this.a.getPageSize() * r0;
            r4[0] = r5;
            r4[1] = r5;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.s r1, @NonNull RecyclerView.x r2, @NonNull androidx.core.view.accessibility.j r3) {
            super.onInitializeAccessibilityNodeInfo(r1, r2, r3);
            this.a.u.j(r3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public boolean performAccessibilityAction(@NonNull RecyclerView.s r2, @NonNull RecyclerView.x r3, int r4, @Nullable Bundle r5) {
            if (this.a.u.b(r4) == false) goto L7;
            return this.a.u.k(r4);
        L7:
            return super.performAccessibilityAction(r2, r3, r4, r5);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView r1, @NonNull View r2, @NonNull Rect r3, boolean r4, boolean r5) {
            return false;
        }
    }

    public static abstract class i {
        public i() {
        }

        public void onPageScrollStateChanged(int r1) {
        }

        public void onPageScrolled(int r1, float r2, @Px int r3) {
        }

        public void onPageSelected(int r1) {
        }
    }

    class j extends e {
        private final androidx.core.view.accessibility.m b;
        private final androidx.core.view.accessibility.m c;
        private RecyclerView.i d;
        final /* synthetic */ ViewPager2 e;

        class a implements androidx.core.view.accessibility.m {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // androidx.core.view.accessibility.m
            public boolean perform(@NonNull View r2, @Nullable androidx.core.view.accessibility.m.a r3) {
                this.a.v(((ViewPager2) r2).getCurrentItem() + 1);
                return true;
            }
        }

        class b implements androidx.core.view.accessibility.m {
            final /* synthetic */ j a;

            b(j r1) {
                this.a = r1;
            }

            @Override // androidx.core.view.accessibility.m
            public boolean perform(@NonNull View r2, @Nullable androidx.core.view.accessibility.m.a r3) {
                this.a.v(((ViewPager2) r2).getCurrentItem() - 1);
                return true;
            }
        }

        class c extends g {
            final /* synthetic */ j b;

            c(j r1) {
                this.b = r1;
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
            public void onChanged() {
                this.b.w();
            }
        }

        j(ViewPager2 r2) {
            this.e = r2;
            super(r2, null);
            this.b = new a(this);
            this.c = new b(this);
        }

        private void t(AccessibilityNodeInfo r4) {
            if (this.e.getAdapter() != null) goto L5;
            int r0 = 0;
        L9:
            int r2 = 0;
        L10:
            androidx.core.view.accessibility.j.J0(r4).f0(androidx.core.view.accessibility.j.b.b(r0, r2, false, 0));
            return;
        L5:
            if (this.e.getOrientation() != 1) goto L7;
            r0 = this.e.getAdapter().getItemCount();
            goto L9
        L7:
            r2 = this.e.getAdapter().getItemCount();
            r0 = 0;
            goto L10
        }

        private void u(AccessibilityNodeInfo r4) {
            RecyclerView.Adapter r0 = this.e.getAdapter();
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = r0.getItemCount();
            if (r1 != 0) goto L8;
            return;
        L8:
            if (this.e.e() == true) goto L11;
            return;
        L11:
            if (this.e.d <= 0) goto L14;
            r4.addAction(Segment.SIZE);
        L14:
            if (this.e.d >= (r1 - 1)) goto L16;
            r4.addAction(4096);
        L16:
            r4.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean c(int r1, Bundle r2) {
            if (r1 != 8192) goto L5;
        L8:
            return true;
        L5:
            if (r1 == 4096) goto L8;
            return false;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void e(@Nullable RecyclerView.Adapter<?> r2) {
            w();
            if (r2 == null) goto L6;
            r2.registerAdapterDataObserver(this.d);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void f(@Nullable RecyclerView.Adapter<?> r2) {
            if (r2 == null) goto L5;
            r2.unregisterAdapterDataObserver(this.d);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String g() {
            if (a() == false) goto L7;
            return "androidx.viewpager.widget.ViewPager";
        L7:
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void h(@NonNull androidx.viewpager2.widget.b r1, @NonNull RecyclerView r2) {
            ViewCompat.J0(r2, 2);
            this.d = new c(this);
            if (ViewCompat.E(this.e) != 0) goto L6;
            ViewCompat.J0(this.e, 1);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void i(AccessibilityNodeInfo r1) {
            t(r1);
            u(r1);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean l(int r2, Bundle r3) {
            if (c(r2, r3) == false) goto L11;
            if (r2 != 8192) goto L7;
            int r4 = this.e.getCurrentItem() - 1;
        L8:
            v(r4);
            return true;
        L7:
            r4 = this.e.getCurrentItem() + 1;
            goto L8
        L11:
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void m() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void o(@NonNull AccessibilityEvent r2) {
            r2.setSource(this.e);
            r2.setClassName(g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void p() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void q() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void r() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void s() {
            w();
        }

        void v(int r3) {
            if (this.e.e() == false) goto L6;
            this.e.k(r3, true);
            return;
        }

        void w() {
            ViewPager2 r0 = this.e;
            int r1 = R.id.accessibilityActionPageLeft;
            ViewCompat.r0(r0, R.id.accessibilityActionPageLeft);
            ViewCompat.r0(r0, R.id.accessibilityActionPageRight);
            ViewCompat.r0(r0, R.id.accessibilityActionPageUp);
            ViewCompat.r0(r0, R.id.accessibilityActionPageDown);
            if (this.e.getAdapter() != null) goto L5;
            return;
        L5:
            int r5 = this.e.getAdapter().getItemCount();
            if (r5 != 0) goto L9;
            return;
        L9:
            if (this.e.e() == true) goto L12;
            return;
        L12:
            if (this.e.getOrientation() != 0) goto L26;
            boolean r3 = this.e.d();
            if (r3 == false) goto L16;
            int r4 = R.id.accessibilityActionPageLeft;
        L17:
            if (r3 == false) goto L20;
            r1 = R.id.accessibilityActionPageRight;
        L20:
            if (this.e.d >= (r5 - 1)) goto L23;
            ViewCompat.t0(r0, new androidx.core.view.accessibility.j.a(r4, null), null, this.b);
        L23:
            if (this.e.d <= 0) goto L32;
            ViewCompat.t0(r0, new androidx.core.view.accessibility.j.a(r1, null), null, this.c);
            return;
        L32:
            return;
        L16:
            r4 = R.id.accessibilityActionPageRight;
            goto L17
        L26:
            if (this.e.d >= (r5 - 1)) goto L29;
            ViewCompat.t0(r0, new androidx.core.view.accessibility.j.a(R.id.accessibilityActionPageDown, null), null, this.b);
        L29:
            if (this.e.d <= 0) goto L34;
            ViewCompat.t0(r0, new androidx.core.view.accessibility.j.a(R.id.accessibilityActionPageUp, null), null, this.c);
            return;
        }
    }

    public interface k {
        void transformPage(@NonNull View r1, float r2);
    }

    private class l extends v {
        final /* synthetic */ ViewPager2 f;

        l(ViewPager2 r1) {
            this.f = r1;
        }

        @Override // androidx.recyclerview.widget.v, androidx.recyclerview.widget.z
        @Nullable
        public View h(RecyclerView.m r2) {
            if (this.f.c() == false) goto L6;
            return null;
        L6:
            return super.h(r2);
        }
    }

    private class m extends RecyclerView {
        final /* synthetic */ ViewPager2 a;

        m(@NonNull ViewPager2 r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        @RequiresApi
        public CharSequence getAccessibilityClassName() {
            if (this.a.u.d() == false) goto L7;
            return this.a.u.n();
        L7:
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent r2) {
            super.onInitializeAccessibilityEvent(r2);
            r2.setFromIndex(this.a.d);
            r2.setToIndex(this.a.d);
            this.a.u.o(r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent r2) {
            if (this.a.e() == true) goto L5;
        L7:
            return false;
        L5:
            if (super.onInterceptTouchEvent(r2) == false) goto L7;
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent r2) {
            if (this.a.e() == true) goto L5;
        L7:
            return false;
        L5:
            if (super.onTouchEvent(r2) == false) goto L7;
            return true;
        }
    }

    private static class n implements Runnable {
        private final int a;
        private final RecyclerView b;

        n(int r1, RecyclerView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.smoothScrollToPosition(this.a);
        }
    }

    static {
    }

    public ViewPager2(@NonNull Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new androidx.viewpager2.widget.b(3);
        this.f = false;
        this.g = new a(this);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        b(r4, r5);
    }

    public ViewPager2(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new androidx.viewpager2.widget.b(3);
        this.f = false;
        this.g = new a(this);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        b(r3, r4);
    }

    private RecyclerView.n a() {
        return new d(this);
    }

    private void b(Context r3, AttributeSet r4) {
        if (v == false) goto L5;
        e r0 = new j(this);
    L6:
        this.u = r0;
        m r1 = new m(this, r3);
        this.k = r1;
        r1.setId(ViewCompat.n());
        this.k.setDescendantFocusability(131072);
        h r2 = new h(this, r3);
        this.h = r2;
        this.k.setLayoutManager(r2);
        this.k.setScrollingTouchSlop(1);
        l(r3, r4);
        this.k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.k.addOnChildAttachStateChangeListener(a());
        androidx.viewpager2.widget.e r5 = new androidx.viewpager2.widget.e(this);
        this.m = r5;
        this.o = new androidx.viewpager2.widget.c(this, r5, this.k);
        l r6 = new l(this);
        this.l = r6;
        r6.b(this.k);
        this.k.addOnScrollListener(this.m);
        androidx.viewpager2.widget.b r7 = new androidx.viewpager2.widget.b(3);
        this.n = r7;
        this.m.p(r7);
        b r8 = new b(this);
        c r9 = new c(this);
        this.n.a(r8);
        this.n.a(r9);
        this.u.h(this.n, this.k);
        this.n.a(this.c);
        androidx.viewpager2.widget.d r10 = new androidx.viewpager2.widget.d(this.h);
        this.p = r10;
        this.n.a(r10);
        RecyclerView r11 = this.k;
        attachViewToParent(r11, 0, r11.getLayoutParams());
        return;
    L5:
        r0 = new f(this);
        goto L6
    }

    private void f(@Nullable RecyclerView.Adapter<?> r2) {
        if (r2 == null) goto L5;
        r2.registerAdapterDataObserver(this.g);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i() {
        if (this.i != (-1)) goto L5;
        return;
    L5:
        RecyclerView.Adapter r0 = getAdapter();
        if (r0 != 0) goto L8;
        return;
    L8:
        Parcelable r2 = this.j;
        if (r2 != null) goto L11;
    L14:
        int r1 = Math.max(0, Math.min(this.i, r0.getItemCount() - 1));
        this.d = r1;
        this.i = -1;
        this.k.scrollToPosition(r1);
        this.u.m();
        return;
    L11:
        if ((r0 instanceof androidx.viewpager2.adapter.a) == false) goto L13;
        ((androidx.viewpager2.adapter.a) r0).b(r2);
    L13:
        this.j = null;
        goto L14
    }

    private void l(Context r12, AttributeSet r13) {
        TypedArray r1 = r12.obtainStyledAttributes(r13, new int[]{R.attr.orientation});
        if (Build.VERSION.SDK_INT < 29) goto L11;
        saveAttributeDataForStyleable(r12, new int[]{R.attr.orientation}, r13, r1, 0, 0);
    L11:
        setOrientation(r1.getInt(0, 0));     // Catch: Throwable -> L8
        r1.recycle();
        return;
    L8:
        th = move-exception;
        r1.recycle();
        throw th;
    }

    private void m(@Nullable RecyclerView.Adapter<?> r2) {
        if (r2 == null) goto L5;
        r2.unregisterAdapterDataObserver(this.g);
        return;
    }

    public boolean c() {
        return this.o.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int r2) {
        return this.k.canScrollHorizontally(r2);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int r2) {
        return this.k.canScrollVertically(r2);
    }

    boolean d() {
        if (this.h.getLayoutDirection() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> r4) {
        Parcelable r0 = r4.get(getId());
        if ((r0 instanceof SavedState) == false) goto L5;
        int r1 = ((SavedState) r0).mRecyclerViewId;
        r4.put(this.k.getId(), r4.get(r1));
        r4.remove(r1);
    L5:
        super.dispatchRestoreInstanceState(r4);
        i();
    }

    public boolean e() {
        return this.s;
    }

    public void g(@NonNull i r2) {
        this.c.a(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi
    public CharSequence getAccessibilityClassName() {
        if (this.u.a() == false) goto L7;
        return this.u.g();
    L7:
        return super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.k.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.t;
    }

    public int getOrientation() {
        return this.h.getOrientation();
    }

    int getPageSize() {
        RecyclerView r0 = this.k;
        if (getOrientation() != 0) goto L5;
        int r1 = r0.getWidth() - r0.getPaddingLeft();
        int r2 = r0.getPaddingRight();
    L7:
        return r1 - r2;
    L5:
        r1 = r0.getHeight() - r0.getPaddingTop();
        r2 = r0.getPaddingBottom();
        goto L7
    }

    public int getScrollState() {
        return this.m.i();
    }

    public void h() {
        if (this.p.a() != null) goto L5;
        return;
    L5:
        double r0 = this.m.h();
        int r2 = (int) r0;
        float r1 = (float) (r0 - ((double) r2));
        this.p.onPageScrolled(r2, r1, Math.round(getPageSize() * r1));
    }

    public void j(int r2, boolean r3) {
        if (c() == true) goto L7;
        k(r2, r3);
        return;
    L7:
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    void k(int r9, boolean r10) {
        RecyclerView.Adapter r0 = getAdapter();
        if (r0 != null) goto L9;
        if (this.i == (-1)) goto L36;
        this.i = Math.max(r9, 0);
        return;
    L36:
        return;
    L9:
        if (r0.getItemCount() > 0) goto L11;
        return;
    L11:
        int r11 = Math.min(Math.max(r9, 0), r0.getItemCount() - 1);
        if (r11 == this.d) goto L14;
    L16:
        int r1 = this.d;
        if (r11 != r1) goto L20;
        if (r10 == false) goto L20;
        return;
    L20:
        double r2 = r1;
        this.d = r11;
        this.u.q();
        if (this.m.k() == true) goto L23;
        r2 = this.m.h();
    L23:
        this.m.n(r11, r10);
        if (r10 == true) goto L27;
        this.k.scrollToPosition(r11);
        return;
    L27:
        double r3 = r11;
        if (Math.abs(r3 - r2) <= 3.0d) goto L34;
        RecyclerView r12 = this.k;
        if (r3 <= r2) goto L32;
        int r4 = r11 - 3;
    L33:
        r12.scrollToPosition(r4);
        RecyclerView r13 = this.k;
        r13.post(new n(r11, r13));
        return;
    L32:
        r4 = r11 + 3;
        goto L33
    L34:
        this.k.smoothScrollToPosition(r11);
        return;
    L14:
        if (this.m.k() == false) goto L16;
    }

    public void n(@NonNull i r2) {
        this.c.b(r2);
    }

    void o() {
        v r0 = this.l;
        if (r0 == null) goto L15;
        View r1 = r0.h(this.h);
        if (r1 != null) goto L7;
        return;
    L7:
        int r2 = this.h.getPosition(r1);
        if (r2 != this.d) goto L10;
    L12:
        this.f = false;
        return;
    L10:
        if (getScrollState() != 0) goto L12;
        this.n.onPageSelected(r2);
        goto L12
    L15:
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r2) {
        super.onInitializeAccessibilityNodeInfo(r2);
        this.u.i(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        int r9 = this.k.getMeasuredWidth();
        int r0 = this.k.getMeasuredHeight();
        Rect r1 = this.a;
        r1.left = getPaddingLeft();
        Rect r2 = this.a;
        r2.right = (r7 - r5) - getPaddingRight();
        Rect r10 = this.a;
        r10.top = getPaddingTop();
        Rect r11 = this.a;
        r11.bottom = (r8 - r6) - getPaddingBottom();
        Gravity.apply(8388659, r9, r0, this.a, this.b);
        RecyclerView r12 = this.k;
        Rect r13 = this.b;
        r12.layout(r13.left, r13.top, r13.right, r13.bottom);
        if (this.f == false) goto L6;
        o();
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r6, int r7) {
        measureChild(this.k, r6, r7);
        int r0 = this.k.getMeasuredWidth();
        int r1 = this.k.getMeasuredHeight();
        int r2 = this.k.getMeasuredState();
        int r3 = r0 + (getPaddingLeft() + getPaddingRight());
        int r4 = r1 + (getPaddingTop() + getPaddingBottom());
        int r5 = Math.max(r3, getSuggestedMinimumWidth());
        int r8 = Math.max(r4, getSuggestedMinimumHeight());
        setMeasuredDimension(View.resolveSizeAndState(r5, r6, r2), View.resolveSizeAndState(r8, r7, r2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        this.i = r3.mCurrentItem;
        this.j = r3.mAdapterState;
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.mRecyclerViewId = this.k.getId();
        int r0 = this.i;
        if (r0 != (-1)) goto L5;
        r0 = this.d;
    L5:
        r1.mCurrentItem = r0;
        Parcelable r2 = this.j;
        if (r2 == null) goto L8;
    L7:
        r1.mAdapterState = r2;
    L11:
        return r1;
    L8:
        Object r3 = this.k.getAdapter();
        if ((r3 instanceof androidx.viewpager2.adapter.a) == false) goto L11;
        r2 = ((androidx.viewpager2.adapter.a) r3).a();
        goto L7
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r3) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    @RequiresApi
    public boolean performAccessibilityAction(int r2, Bundle r3) {
        if (this.u.c(r2, r3) == false) goto L7;
        return this.u.l(r2, r3);
    L7:
        return super.performAccessibilityAction(r2, r3);
    }

    public void setAdapter(@Nullable RecyclerView.Adapter r3) {
        RecyclerView.Adapter r0 = this.k.getAdapter();
        this.u.f(r0);
        m(r0);
        this.k.setAdapter(r3);
        this.d = 0;
        i();
        this.u.e(r3);
        f(r3);
    }

    public void setCurrentItem(int r2) {
        j(r2, true);
    }

    @Override // android.view.View
    @RequiresApi
    public void setLayoutDirection(int r1) {
        super.setLayoutDirection(r1);
        this.u.p();
    }

    public void setOffscreenPageLimit(int r2) {
        if (r2 < 1) goto L5;
    L9:
        this.t = r2;
        this.k.requestLayout();
        return;
    L5:
        if (r2 == (-1)) goto L9;
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int r2) {
        this.h.setOrientation(r2);
        this.u.r();
    }

    public void setPageTransformer(@Nullable k r4) {
        boolean r1 = this.r;
        if (r4 == null) goto L7;
        if (r1 == true) goto L6;
        this.q = this.k.getItemAnimator();
        this.r = true;
    L6:
        this.k.setItemAnimator(null);
    L10:
        if (r4 != this.p.a()) goto L12;
        return;
    L12:
        this.p.b(r4);
        h();
        return;
    L7:
        if (r1 == false) goto L10;
        this.k.setItemAnimator(this.q);
        this.q = null;
        this.r = false;
        goto L10
    }

    public void setUserInputEnabled(boolean r1) {
        this.s = r1;
        this.u.s();
    }
}
