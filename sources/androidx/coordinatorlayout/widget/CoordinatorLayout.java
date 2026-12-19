package androidx.coordinatorlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.util.g;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.q0;
import androidx.core.view.r;
import androidx.core.view.r0;
import androidx.core.view.t0;
import androidx.core.view.u0;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements q0, r0 {
    static final Class<?>[] CONSTRUCTOR_PARAMS = null;
    static final Comparator<View> TOP_SORTED_CHILDREN_COMPARATOR = null;
    static final String WIDGET_PACKAGE_NAME = null;
    static final ThreadLocal<Map<String, Constructor<Behavior>>> sConstructors = null;
    private static final androidx.core.util.e<Rect> sRectPool = null;
    private u0 mApplyWindowInsetsListener;
    private final int[] mBehaviorConsumed;
    private View mBehaviorTouchView;
    private final androidx.coordinatorlayout.widget.a<View> mChildDag;
    private final List<View> mDependencySortedChildren;
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private WindowInsetsCompat mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final t0 mNestedScrollingParentHelper;
    private View mNestedScrollingTarget;
    private final int[] mNestedScrollingV2ConsumedCompat;
    ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;
    private e mOnPreDrawListener;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;
    private final List<View> mTempDependenciesList;
    private final List<View> mTempList1;

    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        public Behavior(Context r1, AttributeSet r2) {
        }

        @Nullable
        public static Object getTag(@NonNull View r0) {
            return ((d) r0.getLayoutParams()).r;
        }

        public static void setTag(@NonNull View r0, @Nullable Object r1) {
            ((d) r0.getLayoutParams()).r = r1;
        }

        public boolean blocksInteractionBelow(@NonNull CoordinatorLayout r1, @NonNull V r2) {
            if (getScrimOpacity(r1, r2) <= 0.0f) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean getInsetDodgeRect(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull Rect r3) {
            return false;
        }

        @ColorInt
        public int getScrimColor(@NonNull CoordinatorLayout r1, @NonNull V r2) {
            return -16777216;
        }

        @FloatRange
        public float getScrimOpacity(@NonNull CoordinatorLayout r1, @NonNull V r2) {
            return 0.0f;
        }

        public boolean layoutDependsOn(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3) {
            return false;
        }

        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull WindowInsetsCompat r3) {
            return r3;
        }

        public void onAttachedToLayoutParams(@NonNull d r1) {
        }

        public boolean onDependentViewChanged(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3) {
            return false;
        }

        public void onDependentViewRemoved(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3) {
        }

        public void onDetachedFromLayoutParams() {
        }

        public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull MotionEvent r3) {
            return false;
        }

        public boolean onLayoutChild(@NonNull CoordinatorLayout r1, @NonNull V r2, int r3) {
            return false;
        }

        public boolean onMeasureChild(@NonNull CoordinatorLayout r1, @NonNull V r2, int r3, int r4, int r5, int r6) {
            return false;
        }

        public boolean onNestedFling(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, float r4, float r5, boolean r6) {
            return false;
        }

        public boolean onNestedPreFling(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, float r4, float r5) {
            return false;
        }

        @Deprecated
        public void onNestedPreScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, int r4, int r5, @NonNull int[] r6) {
        }

        public void onNestedPreScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, int r4, int r5, @NonNull int[] r6, int r7) {
            if (r7 != 0) goto L5;
            onNestedPreScroll(r1, r2, r3, r4, r5, r6);
            return;
        }

        @Deprecated
        public void onNestedScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, int r4, int r5, int r6, int r7) {
        }

        @Deprecated
        public void onNestedScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, int r4, int r5, int r6, int r7, int r8) {
            if (r8 != 0) goto L5;
            onNestedScroll(r1, r2, r3, r4, r5, r6, r7);
            return;
        }

        public void onNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, int r6, int r7, int r8, int r9, int r10, @NonNull int[] r11) {
            r11[0] = r11[0] + r8;
            r11[1] = r11[1] + r9;
            onNestedScroll(r3, r4, r5, r6, r7, r8, r9, r10);
        }

        @Deprecated
        public void onNestedScrollAccepted(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, @NonNull View r4, int r5) {
        }

        public void onNestedScrollAccepted(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, @NonNull View r4, int r5, int r6) {
            if (r6 != 0) goto L5;
            onNestedScrollAccepted(r1, r2, r3, r4, r5);
            return;
        }

        public boolean onRequestChildRectangleOnScreen(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull Rect r3, boolean r4) {
            return false;
        }

        public void onRestoreInstanceState(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull Parcelable r3) {
        }

        @Nullable
        public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout r1, @NonNull V r2) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean onStartNestedScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, @NonNull View r4, int r5) {
            return false;
        }

        public boolean onStartNestedScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, @NonNull View r4, int r5, int r6) {
            if (r6 == 0) goto L4;
            return false;
        L4:
            return onStartNestedScroll(r1, r2, r3, r4, r5);
        }

        @Deprecated
        public void onStopNestedScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3) {
        }

        public void onStopNestedScroll(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull View r3, int r4) {
            if (r4 != 0) goto L5;
            onStopNestedScroll(r1, r2, r3);
            return;
        }

        public boolean onTouchEvent(@NonNull CoordinatorLayout r1, @NonNull V r2, @NonNull MotionEvent r3) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface DefaultBehavior {
        Class<? extends Behavior> value();
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DispatchChangeEvent {
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        SparseArray<Parcelable> behaviorStates;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState b(Parcel r2, ClassLoader r3) {
                return new SavedState(r2, r3);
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

        public SavedState(Parcel r6, ClassLoader r7) {
            super(r6, r7);
            int r0 = r6.readInt();
            int[] r1 = new int[r0];
            r6.readIntArray(r1);
            Parcelable[] r8 = r6.readParcelableArray(r7);
            this.behaviorStates = new SparseArray(r0);
            int r9 = 0;
        L3:
            if (r9 >= r0) goto L5;
            this.behaviorStates.append(r1[r9], r8[r9]);
            r9 = r9 + 1;
            goto L3
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r6, int r7) {
            super.writeToParcel(r6, r7);
            SparseArray<Parcelable> r0 = this.behaviorStates;
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = r0.size();
        L6:
            r6.writeInt(r2);
            int[] r3 = new int[r2];
            Parcelable[] r4 = new Parcelable[r2];
        L7:
            if (r1 >= r2) goto L9;
            r3[r1] = this.behaviorStates.keyAt(r1);
            r4[r1] = this.behaviorStates.valueAt(r1);
            r1 = r1 + 1;
            goto L7
        L9:
            r6.writeIntArray(r3);
            r6.writeParcelableArray(r4, r7);
            return;
        L5:
            r2 = 0;
            goto L6
        }
    }

    class a implements u0 {
        final /* synthetic */ CoordinatorLayout a;

        a(CoordinatorLayout r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.u0
        public WindowInsetsCompat onApplyWindowInsets(View r1, WindowInsetsCompat r2) {
            return this.a.setWindowInsets(r2);
        }
    }

    public interface b {
        @NonNull
        Behavior getBehavior();
    }

    private class c implements ViewGroup.OnHierarchyChangeListener {
        final /* synthetic */ CoordinatorLayout a;

        c(CoordinatorLayout r1) {
            this.a = r1;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View r2, View r3) {
            ViewGroup.OnHierarchyChangeListener r0 = this.a.mOnHierarchyChangeListener;
            if (r0 == null) goto L6;
            r0.onChildViewAdded(r2, r3);
            return;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View r3, View r4) {
            this.a.onChildViewsChanged(2);
            ViewGroup.OnHierarchyChangeListener r0 = this.a.mOnHierarchyChangeListener;
            if (r0 == null) goto L6;
            r0.onChildViewRemoved(r3, r4);
            return;
        }
    }

    public static class d extends ViewGroup.MarginLayoutParams {
        Behavior a;
        boolean b;
        public int c;
        public int d;
        public int e;
        int f;
        public int g;
        public int h;
        int i;
        int j;
        View k;
        View l;
        private boolean m;
        private boolean n;
        private boolean o;
        private boolean p;
        final Rect q;
        Object r;

        public d(int r1, int r2) {
            super(r1, r2);
            this.e = -1;
            this.f = -1;
            this.q = new Rect();
        }

        d(@NonNull Context r5, @Nullable AttributeSet r6) {
            super(r5, r6);
            this.e = -1;
            this.f = -1;
            this.q = new Rect();
            TypedArray r1 = r5.obtainStyledAttributes(r6, new int[]{R.attr.layout_gravity, com.live.party.R.attr.layout_anchor, com.live.party.R.attr.layout_anchorGravity, com.live.party.R.attr.layout_behavior, com.live.party.R.attr.layout_dodgeInsetEdges, com.live.party.R.attr.layout_insetEdge, com.live.party.R.attr.layout_keyline});
            this.c = r1.getInteger(0, 0);
            this.f = r1.getResourceId(1, -1);
            this.d = r1.getInteger(2, 0);
            this.e = r1.getInteger(6, -1);
            this.g = r1.getInt(5, 0);
            this.h = r1.getInt(4, 0);
            boolean r2 = r1.hasValue(3);
            this.b = r2;
            if (r2 == false) goto L5;
            this.a = CoordinatorLayout.parseBehavior(r5, r6, r1.getString(3));
        L5:
            r1.recycle();
            Behavior r7 = this.a;
            if (r7 == null) goto L9;
            r7.onAttachedToLayoutParams(this);
            return;
        }

        public d(ViewGroup.LayoutParams r1) {
            super(r1);
            this.e = -1;
            this.f = -1;
            this.q = new Rect();
        }

        public d(ViewGroup.MarginLayoutParams r1) {
            super(r1);
            this.e = -1;
            this.f = -1;
            this.q = new Rect();
        }

        public d(d r1) {
            super(r1);
            this.e = -1;
            this.f = -1;
            this.q = new Rect();
        }

        private void n(View r5, CoordinatorLayout r6) {
            View r0 = r6.findViewById(this.f);
            this.k = r0;
            if (r0 == null) goto L27;
            if (r0 == r6) goto L6;
            ViewParent r2 = r0.getParent();
        L12:
            if (r2 == r6) goto L24;
            if (r2 == null) goto L24;
            if (r2 == r5) goto L16;
            if ((r2 instanceof View) == false) goto L23;
            r0 = r2;
        L23:
            r2 = r2.getParent();
            goto L12
        L16:
            if (r6.isInEditMode() == false) goto L19;
        L7:
            this.l = null;
            this.k = null;
            return;
        L19:
            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
        L24:
            this.l = r0;
            return;
        L6:
            if (r6.isInEditMode() == true) goto L7;
            throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
        L27:
            if (r6.isInEditMode() == true) goto L7;
            throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + r6.getResources().getResourceName(this.f) + " to anchor view " + r5);
        }

        private boolean s(View r2, int r3) {
            int r4 = r.b(((d) r2.getLayoutParams()).g, r3);
            if (r4 != 0) goto L5;
        L7:
            return false;
        L5:
            if ((r.b(this.h, r3) & r4) != r4) goto L7;
            return true;
        }

        private boolean t(View r5, CoordinatorLayout r6) {
            if (this.k.getId() == this.f) goto L5;
            return false;
        L5:
            View r0 = this.k;
            ViewParent r1 = r0.getParent();
        L6:
            if (r1 == r6) goto L16;
            if (r1 == null) goto L14;
            if (r1 == r5) goto L14;
            if ((r1 instanceof View) == false) goto L13;
            r0 = r1;
        L13:
            r1 = r1.getParent();
        L14:
            this.l = null;
            this.k = null;
            return false;
        L16:
            this.l = r0;
            return true;
        }

        boolean a() {
            if (this.k == null) goto L5;
        L7:
            return false;
        L5:
            if (this.f == (-1)) goto L7;
            return true;
        }

        boolean b(CoordinatorLayout r2, View r3, View r4) {
            if (r4 != this.l) goto L5;
        L12:
            return true;
        L5:
            if (s(r4, ViewCompat.G(r2)) == true) goto L12;
            Behavior r0 = this.a;
            if (r0 != null) goto L9;
        L11:
            return false;
        L9:
            if (r0.layoutDependsOn(r2, r3, r4) == false) goto L11;
            goto L11
        }

        boolean c() {
            if (this.a != null) goto L6;
            this.m = false;
        L6:
            return this.m;
        }

        View d(CoordinatorLayout r3, View r4) {
            if (this.f != (-1)) goto L7;
            this.l = null;
            this.k = null;
            return null;
        L7:
            if (this.k != null) goto L9;
        L10:
            n(r4, r3);
        L12:
            return this.k;
        L9:
            if (t(r4, r3) == true) goto L12;
            goto L10
        }

        @IdRes
        public int e() {
            return this.f;
        }

        @Nullable
        public Behavior f() {
            return this.a;
        }

        boolean g() {
            return this.p;
        }

        Rect h() {
            return this.q;
        }

        boolean i(CoordinatorLayout r3, View r4) {
            boolean r0 = this.m;
            if (r0 == false) goto L6;
            return true;
        L6:
            Behavior r1 = this.a;
            if (r1 == null) goto L9;
            boolean r5 = r1.blocksInteractionBelow(r3, r4);
        L10:
            boolean r6 = r5 | r0;
            this.m = r6;
            return r6;
        L9:
            r5 = false;
            goto L10
        }

        boolean j(int r2) {
            if (r2 == 0) goto L10;
            if (r2 == 1) goto L8;
            return false;
        L8:
            return this.o;
        L10:
            return this.n;
        }

        void k() {
            this.p = false;
        }

        void l(int r2) {
            r(r2, false);
        }

        void m() {
            this.m = false;
        }

        public void o(@Nullable Behavior r2) {
            Behavior r0 = this.a;
            if (r0 == r2) goto L10;
            if (r0 == null) goto L6;
            r0.onDetachedFromLayoutParams();
        L6:
            this.a = r2;
            this.r = null;
            this.b = true;
            if (r2 == null) goto L11;
            r2.onAttachedToLayoutParams(this);
            return;
        L11:
            return;
        }

        void p(boolean r1) {
            this.p = r1;
        }

        void q(Rect r2) {
            this.q.set(r2);
        }

        void r(int r2, boolean r3) {
            if (r2 != 0) goto L4;
            this.n = r3;
            return;
        L4:
            if (r2 != 1) goto L10;
            this.o = r3;
            return;
        }
    }

    class e implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ CoordinatorLayout a;

        e(CoordinatorLayout r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.a.onChildViewsChanged(0);
            return true;
        }
    }

    static class f implements Comparator<View> {
        f() {
        }

        public int a(View r2, View r3) {
            float r4 = ViewCompat.V(r2);
            float r5 = ViewCompat.V(r3);
            if (r4 <= r5) goto L7;
            return -1;
        L7:
            if (r4 >= r5) goto L10;
            return 1;
        L10:
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(View r1, View r2) {
            return a(r1, r2);
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L6:
        WIDGET_PACKAGE_NAME = r1;
        TOP_SORTED_CHILDREN_COMPARATOR = new f();
        CONSTRUCTOR_PARAMS = new Class[]{Context.class, AttributeSet.class};
        sConstructors = new ThreadLocal();
        sRectPool = new g(12);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public CoordinatorLayout(@NonNull Context r2) {
        this(r2, null);
    }

    public CoordinatorLayout(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, com.live.party.R.attr.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(@NonNull Context r11, @Nullable AttributeSet r12, @AttrRes int r13) {
        super(r11, r12, r13);
        this.mDependencySortedChildren = new ArrayList();
        this.mChildDag = new androidx.coordinatorlayout.widget.a();
        this.mTempList1 = new ArrayList();
        this.mTempDependenciesList = new ArrayList();
        this.mBehaviorConsumed = new int[2];
        this.mNestedScrollingV2ConsumedCompat = new int[2];
        this.mNestedScrollingParentHelper = new t0(this);
        int r1 = 0;
        int[] r2 = {com.live.party.R.attr.keylines, com.live.party.R.attr.statusBarBackground};
        if (r13 != 0) goto L5;
        TypedArray r3 = r11.obtainStyledAttributes(r12, r2, 0, com.live.party.R.style.Widget_Support_CoordinatorLayout);
    L7:
        if (Build.VERSION.SDK_INT < 29) goto L12;
        int[] r5 = {com.live.party.R.attr.keylines, com.live.party.R.attr.statusBarBackground};
        if (r13 != 0) goto L11;
        saveAttributeDataForStyleable(r11, r5, r12, r3, 0, com.live.party.R.style.Widget_Support_CoordinatorLayout);
        goto L12
    L11:
        saveAttributeDataForStyleable(r11, r5, r12, r3, r13, 0);
    L12:
        int r14 = r3.getResourceId(0, 0);
        if (r14 == 0) goto L17;
        Resources r15 = r11.getResources();
        this.mKeylines = r15.getIntArray(r14);
        float r16 = r15.getDisplayMetrics().density;
        int r17 = this.mKeylines.length;
    L15:
        if (r1 >= r17) goto L17;
        int[] r18 = this.mKeylines;
        r18[r1] = (int) (r18[r1] * r16);
        r1 = r1 + 1;
    L17:
        this.mStatusBarBackground = r3.getDrawable(1);
        r3.recycle();
        setupForInsets();
        super.setOnHierarchyChangeListener(new c(this));
        if (ViewCompat.E(this) != 0) goto L22;
        ViewCompat.J0(this, 1);
        return;
    L22:
        return;
    L5:
        r3 = r11.obtainStyledAttributes(r12, r2, r13, 0);
        goto L7
    }

    @NonNull
    private static Rect acquireTempRect() {
        Rect r0 = sRectPool.a();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new Rect();
    }

    private static int clamp(int r0, int r1, int r2) {
        if (r0 >= r1) goto L4;
        return r1;
    L4:
        if (r0 <= r2) goto L6;
        return r2;
    L6:
        return r0;
    }

    private void constrainChildRect(d r6, Rect r7, int r8, int r9) {
        int r0 = getWidth();
        int r1 = getHeight();
        int r2 = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r6).leftMargin, Math.min(r7.left, ((r0 - getPaddingRight()) - r8) - ((ViewGroup.MarginLayoutParams) r6).rightMargin));
        int r10 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) r6).topMargin, Math.min(r7.top, ((r1 - getPaddingBottom()) - r9) - ((ViewGroup.MarginLayoutParams) r6).bottomMargin));
        r7.set(r2, r10, r8 + r2, r9 + r10);
    }

    private WindowInsetsCompat dispatchApplyWindowInsetsToBehaviors(WindowInsetsCompat r5) {
        if (r5.p() == false) goto L5;
        return r5;
    L5:
        int r0 = 0;
        int r1 = getChildCount();
    L6:
        if (r0 >= r1) goto L15;
        View r2 = getChildAt(r0);
        if (ViewCompat.D(r2) == false) goto L14;
        Behavior r3 = ((d) r2.getLayoutParams()).f();
        if (r3 == null) goto L14;
        r5 = r3.onApplyWindowInsets(this, r2, r5);
        if (r5.p() == true) goto L15;
    L14:
        r0 = r0 + 1;
    L15:
        return r5;
    }

    private void getDesiredAnchoredChildRectWithoutConstraints(View r6, int r7, Rect r8, Rect r9, d r10, int r11, int r12) {
        int r13 = r.b(resolveAnchoredChildGravity(r10.c), r7);
        int r14 = r.b(resolveGravity(r10.d), r7);
        int r15 = r13 & 7;
        int r16 = r13 & 112;
        int r0 = r14 & 7;
        int r17 = r14 & 112;
        if (r0 == 1) goto L7;
        if (r0 == 5) goto L6;
        int r1 = r8.left;
    L9:
        if (r17 == 16) goto L13;
        if (r17 == 80) goto L12;
        int r18 = r8.top;
    L14:
        if (r15 == 1) goto L17;
        if (r15 == 5) goto L18;
        r1 = r1 - r11;
    L18:
        if (r16 == 16) goto L21;
        if (r16 == 80) goto L22;
        r18 = r18 - r12;
    L22:
        r9.set(r1, r18, r11 + r1, r12 + r18);
        return;
    L21:
        r18 = r18 - (r12 / 2);
        goto L22
    L17:
        r1 = r1 - (r11 / 2);
        goto L18
    L12:
        r18 = r8.bottom;
        goto L14
    L13:
        r18 = r8.top + (r8.height() / 2);
        goto L14
    L6:
        r1 = r8.right;
        goto L9
    L7:
        r1 = r8.left + (r8.width() / 2);
        goto L9
    }

    private int getKeyline(int r5) {
        int[] r0 = this.mKeylines;
        if (r0 != null) goto L7;
        StringBuilder r1 = new StringBuilder();
        r1.append("No keylines defined for ");
        r1.append(this);
        r1.append(" - attempted index lookup ");
        r1.append(r5);
    L5:
        Log.e("CoordinatorLayout", r1.toString());
        return 0;
    L7:
        if (r5 >= 0) goto L9;
    L13:
        r1 = new StringBuilder();
        r1.append("Keyline index ");
        r1.append(r5);
        r1.append(" out of range for ");
        r1.append(this);
        goto L5
    L9:
        if (r5 >= r0.length) goto L13;
        return r0[r5];
    }

    private void getTopSortedChildren(List<View> r5) {
        r5.clear();
        boolean r0 = isChildrenDrawingOrderEnabled();
        int r1 = getChildCount();
        int r2 = r1 - 1;
    L3:
        if (r2 < 0) goto L8;
        if (r0 == false) goto L6;
        int r3 = getChildDrawingOrder(r1, r2);
    L7:
        r5.add(getChildAt(r3));
        r2 = r2 - 1;
        goto L3
    L6:
        r3 = r2;
        goto L7
    L8:
        Comparator<View> r4 = TOP_SORTED_CHILDREN_COMPARATOR;
        if (r4 == null) goto L15;
        Collections.sort(r5, r4);
        return;
    }

    private boolean hasDependencies(View r2) {
        return this.mChildDag.j(r2);
    }

    private void layoutChild(View r10, int r11) {
        d r0 = (d) r10.getLayoutParams();
        Rect r7 = acquireTempRect();
        r7.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r0).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) r0).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) r0).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) r0).bottomMargin);
        if (this.mLastInsets != null) goto L5;
    L9:
        Rect r8 = acquireTempRect();
        r.a(resolveGravity(r0.c), r10.getMeasuredWidth(), r10.getMeasuredHeight(), r7, r8, r11);
        r10.layout(r8.left, r8.top, r8.right, r8.bottom);
        releaseTempRect(r7);
        releaseTempRect(r8);
        return;
    L5:
        if (ViewCompat.D(this) == false) goto L9;
        if (ViewCompat.D(r10) == true) goto L9;
        r7.left += this.mLastInsets.j();
        r7.top += this.mLastInsets.l();
        r7.right -= this.mLastInsets.k();
        r7.bottom -= this.mLastInsets.i();
        goto L9
    }

    private void layoutChildWithAnchor(View r5, View r6, int r7) {
        Rect r0 = acquireTempRect();
        Rect r1 = acquireTempRect();
        getDescendantRect(r6, r0);     // Catch: Throwable -> L6
        getDesiredAnchoredChildRect(r5, r7, r0, r1);     // Catch: Throwable -> L6
        r5.layout(r1.left, r1.top, r1.right, r1.bottom);     // Catch: Throwable -> L6
        releaseTempRect(r0);
        releaseTempRect(r1);
        return;
    L6:
        th = move-exception;
        releaseTempRect(r0);
        releaseTempRect(r1);
        throw th;
    }

    private void layoutChildWithKeyline(View r9, int r10, int r11) {
        d r0 = (d) r9.getLayoutParams();
        int r1 = r.b(resolveKeylineGravity(r0.c), r11);
        int r2 = r1 & 7;
        int r3 = r1 & 112;
        int r4 = getWidth();
        int r5 = getHeight();
        int r6 = r9.getMeasuredWidth();
        int r7 = r9.getMeasuredHeight();
        if (r11 != 1) goto L5;
        r10 = r4 - r10;
    L5:
        int r12 = getKeyline(r10) - r6;
        int r13 = 0;
        if (r2 != 1) goto L8;
        r12 = r12 + (r6 / 2);
    L13:
        if (r3 != 16) goto L15;
        r13 = 0 + (r7 / 2);
    L19:
        int r14 = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r0).leftMargin, Math.min(r12, ((r4 - getPaddingRight()) - r6) - ((ViewGroup.MarginLayoutParams) r0).rightMargin));
        int r15 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) r0).topMargin, Math.min(r13, ((r5 - getPaddingBottom()) - r7) - ((ViewGroup.MarginLayoutParams) r0).bottomMargin));
        r9.layout(r14, r15, r6 + r14, r7 + r15);
        return;
    L15:
        if (r3 != 80) goto L19;
        r13 = r7 + 0;
        goto L19
    L8:
        if (r2 != 5) goto L13;
        r12 = r12 + r6;
        goto L13
    }

    private void offsetChildByInset(View r9, Rect r10, int r11) {
        if (ViewCompat.b0(r9) == true) goto L6;
        return;
    L6:
        if (r9.getWidth() > 0) goto L8;
        return;
    L8:
        if (r9.getHeight() <= 0) goto L54;
        d r0 = (d) r9.getLayoutParams();
        Behavior r1 = r0.f();
        Rect r2 = acquireTempRect();
        Rect r3 = acquireTempRect();
        r3.set(r9.getLeft(), r9.getTop(), r9.getRight(), r9.getBottom());
        if (r1 != null) goto L13;
    L19:
        r2.set(r3);
    L20:
        releaseTempRect(r3);
        if (r2.isEmpty() == false) goto L24;
        releaseTempRect(r2);
        return;
    L24:
        int r12 = r.b(r0.h, r11);
        boolean r4 = true;
        if ((r12 & 48) != 48) goto L29;
        int r5 = (r2.top - ((ViewGroup.MarginLayoutParams) r0).topMargin) - r0.j;
        int r6 = r10.top;
        if (r5 >= r6) goto L29;
        setInsetOffsetY(r9, r6 - r5);
        boolean r7 = true;
    L31:
        if ((r12 & 80) != 80) goto L35;
        int r8 = ((getHeight() - r2.bottom) - ((ViewGroup.MarginLayoutParams) r0).bottomMargin) + r0.j;
        int r13 = r10.bottom;
        if (r8 >= r13) goto L35;
        setInsetOffsetY(r9, r8 - r13);
        r7 = true;
    L35:
        if (r7 == true) goto L38;
        setInsetOffsetY(r9, 0);
    L38:
        if ((r12 & 3) != 3) goto L42;
        int r14 = (r2.left - ((ViewGroup.MarginLayoutParams) r0).leftMargin) - r0.i;
        int r15 = r10.left;
        if (r14 >= r15) goto L42;
        setInsetOffsetX(r9, r15 - r14);
        boolean r16 = true;
    L44:
        if ((r12 & 5) != 5) goto L48;
        int r17 = ((getWidth() - r2.right) - ((ViewGroup.MarginLayoutParams) r0).rightMargin) + r0.i;
        int r18 = r10.right;
        if (r17 >= r18) goto L48;
        setInsetOffsetX(r9, r17 - r18);
    L49:
        if (r4 == true) goto L51;
        setInsetOffsetX(r9, 0);
    L51:
        releaseTempRect(r2);
        return;
    L48:
        r4 = r16;
    L42:
        r16 = false;
    L29:
        r7 = false;
        goto L31
    L13:
        if (r1.getInsetDodgeRect(this, r9, r2) == false) goto L19;
        if (r3.contains(r2) == true) goto L20;
        throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + r2.toShortString() + " | Bounds:" + r3.toShortString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Behavior parseBehavior(Context r5, AttributeSet r6, String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L7;
        return null;
    L7:
        if (r7.startsWith(".") == false) goto L10;
        r7 = r5.getPackageName() + r7;
    L26:
        ThreadLocal<Map<String, Constructor<Behavior>>> r0 = sConstructors;     // Catch: Exception -> L23
        Map<String, Constructor<Behavior>> r1 = r0.get();     // Catch: Exception -> L23
        if (r1 != null) goto L18;
        r1 = new HashMap();     // Catch: Exception -> L23
        r0.set(r1);     // Catch: Exception -> L23
    L18:
        Constructor<Behavior> r2 = r1.get(r7);     // Catch: Exception -> L23
        if (r2 != null) goto L21;
        r2 = Class.forName(r7, false, r5.getClassLoader()).getConstructor(CONSTRUCTOR_PARAMS);     // Catch: Exception -> L23
        r2.setAccessible(true);     // Catch: Exception -> L23
        r1.put(r7, r2);     // Catch: Exception -> L23
    L21:
        return r2.newInstance(new Object[]{r5, r6});
    L23:
        e = move-exception;
        throw new RuntimeException("Could not inflate Behavior subclass " + r7, e);
    L10:
        if (r7.indexOf(46) >= 0) goto L26;
        String r3 = WIDGET_PACKAGE_NAME;
        if (TextUtils.isEmpty(r3) == true) goto L26;
        r7 = r3 + '.' + r7;
        goto L26
    }

    private boolean performIntercept(MotionEvent r24, int r25) {
        int r3 = r24.getActionMasked();
        List<View> r4 = this.mTempList1;
        getTopSortedChildren(r4);
        int r5 = r4.size();
        MotionEvent r7 = null;
        int r8 = 0;
        boolean r9 = false;
        boolean r10 = false;
    L3:
        if (r8 >= r5) goto L34;
        View r11 = r4.get(r8);
        d r12 = (d) r11.getLayoutParams();
        Behavior r13 = r12.f();
        if (r9 == true) goto L7;
        if (r10 == true) goto L7;
    L16:
        if (r9 == true) goto L25;
        if (r13 == null) goto L25;
        if (r25 == 0) goto L22;
        if (r25 != 1) goto L23;
        r9 = r13.onTouchEvent(this, r11, r24);
    L23:
        if (r9 == false) goto L25;
        this.mBehaviorTouchView = r11;
        goto L25
    L22:
        r9 = r13.onInterceptTouchEvent(this, r11, r24);
    L25:
        boolean r14 = r12.c();
        boolean r15 = r12.i(this, r11);
        if (r15 == false) goto L29;
        if (r14 == true) goto L29;
        r10 = true;
    L30:
        if (r15 == false) goto L33;
        if (r10 == false) goto L34;
    L33:
        r8 = r8 + 1;
    L29:
        r10 = false;
    L7:
        if (r3 == 0) goto L16;
        if (r13 == null) goto L33;
        if (r7 != null) goto L11;
        long r17 = SystemClock.uptimeMillis();
        r7 = MotionEvent.obtain(r17, r17, 3, 0.0f, 0.0f, 0);
    L11:
        if (r25 == 0) goto L15;
        if (r25 != 1) goto L33;
        r13.onTouchEvent(this, r11, r7);
        goto L33
    L15:
        r13.onInterceptTouchEvent(this, r11, r7);
    L34:
        r4.clear();
        return r9;
    }

    private void prepareChildren() {
        this.mDependencySortedChildren.clear();
        this.mChildDag.c();
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L16;
        View r3 = getChildAt(r2);
        d r4 = getResolvedLayoutParams(r3);
        r4.d(this, r3);
        this.mChildDag.b(r3);
        int r5 = 0;
    L5:
        if (r5 >= r0) goto L15;
        if (r5 == r2) goto L14;
        View r6 = getChildAt(r5);
        if (r4.b(this, r3, r6) == false) goto L14;
        if (this.mChildDag.d(r6) == true) goto L13;
        this.mChildDag.b(r6);
    L13:
        this.mChildDag.a(r6, r3);
    L14:
        r5 = r5 + 1;
        goto L5
    L15:
        r2 = r2 + 1;
        goto L3
    L16:
        this.mDependencySortedChildren.addAll(this.mChildDag.i());
        Collections.reverse(this.mDependencySortedChildren);
    }

    private static void releaseTempRect(@NonNull Rect r1) {
        r1.setEmpty();
        sRectPool.b(r1);
    }

    private void resetTouchBehaviors(boolean r14) {
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        View r3 = getChildAt(r2);
        Behavior r4 = ((d) r3.getLayoutParams()).f();
        if (r4 == null) goto L11;
        long r7 = SystemClock.uptimeMillis();
        MotionEvent r5 = MotionEvent.obtain(r7, r7, 3, 0.0f, 0.0f, 0);
        if (r14 == false) goto L9;
        r4.onInterceptTouchEvent(this, r3, r5);
    L10:
        r5.recycle();
        goto L11
    L9:
        r4.onTouchEvent(this, r3, r5);
    L11:
        r2 = r2 + 1;
        goto L3
    L12:
        int r15 = 0;
    L13:
        if (r15 >= r0) goto L15;
        ((d) getChildAt(r15).getLayoutParams()).m();
        r15 = r15 + 1;
        goto L13
    L15:
        this.mBehaviorTouchView = null;
        this.mDisallowInterceptReset = false;
    }

    private static int resolveAnchoredChildGravity(int r0) {
        if (r0 != 0) goto L5;
        return 17;
    L5:
        return r0;
    }

    private static int resolveGravity(int r1) {
        if ((r1 & 7) != 0) goto L6;
        r1 = r1 | 8388611;
    L6:
        if ((r1 & 112) == 0) goto L8;
        return r1;
    L8:
        return r1 | 48;
    }

    private static int resolveKeylineGravity(int r0) {
        if (r0 != 0) goto L5;
        return 8388661;
    L5:
        return r0;
    }

    private void setInsetOffsetX(View r3, int r4) {
        d r0 = (d) r3.getLayoutParams();
        int r1 = r0.i;
        if (r1 == r4) goto L6;
        ViewCompat.h0(r3, r4 - r1);
        r0.i = r4;
        return;
    }

    private void setInsetOffsetY(View r3, int r4) {
        d r0 = (d) r3.getLayoutParams();
        int r1 = r0.j;
        if (r1 == r4) goto L6;
        ViewCompat.i0(r3, r4 - r1);
        r0.j = r4;
        return;
    }

    private void setupForInsets() {
        if (ViewCompat.D(this) == true) goto L5;
        ViewCompat.M0(this, null);
        return;
    L5:
        if (this.mApplyWindowInsetsListener != null) goto L7;
        this.mApplyWindowInsetsListener = new a(this);
    L7:
        ViewCompat.M0(this, this.mApplyWindowInsetsListener);
        setSystemUiVisibility(1280);
    }

    void addPreDrawListener() {
        if (this.mIsAttachedToWindow == true) goto L5;
    L8:
        this.mNeedsPreDrawListener = true;
        return;
    L5:
        if (this.mOnPreDrawListener != null) goto L7;
        this.mOnPreDrawListener = new e(this);
    L7:
        getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        goto L8
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof d) == true) goto L5;
    L7:
        return false;
    L5:
        if (super.checkLayoutParams(r2) == false) goto L7;
        return true;
    }

    public void dispatchDependentViewsChanged(@NonNull View r5) {
        List r0 = this.mChildDag.g(r5);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L17;
        int r1 = 0;
    L8:
        if (r1 >= r0.size()) goto L18;
        View r2 = (View) r0.get(r1);
        Behavior r3 = ((d) r2.getLayoutParams()).f();
        if (r3 == null) goto L12;
        r3.onDependentViewChanged(this, r2, r5);
    L12:
        r1 = r1 + 1;
        goto L8
    L18:
        return;
    }

    public boolean doViewsOverlap(@NonNull View r5, @NonNull View r6) {
        boolean r1 = false;
        if (r5.getVisibility() == 0) goto L5;
    L29:
        return false;
    L5:
        if (r6.getVisibility() != 0) goto L29;
        Rect r0 = acquireTempRect();
        if (r5.getParent() == this) goto L9;
        boolean r2 = true;
    L10:
        getChildRect(r5, r2, r0);
        Rect r7 = acquireTempRect();
        if (r6.getParent() == this) goto L13;
        boolean r3 = true;
    L14:
        getChildRect(r6, r3, r7);
    L26:
        th = move-exception;
        releaseTempRect(r0);
        releaseTempRect(r7);
        throw th;
    L16:
        if (r0.left <= r7.right) goto L18;
    L24:
        releaseTempRect(r0);
        releaseTempRect(r7);
        return r1;
    L18:
        if (r0.top > r7.bottom) goto L24;
        if (r0.right < r7.left) goto L24;
        if (r0.bottom < r7.top) goto L24;
        r1 = true;
        goto L24
    L13:
        r3 = false;
        goto L14
    L9:
        r2 = false;
        goto L10
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r9, View r10, long r11) {
        d r0 = (d) r10.getLayoutParams();
        Behavior r1 = r0.a;
        if (r1 == null) goto L14;
        float r2 = r1.getScrimOpacity(this, r10);
        if (r2 <= 0.0f) goto L14;
        if (this.mScrimPaint != null) goto L9;
        this.mScrimPaint = new Paint();
    L9:
        this.mScrimPaint.setColor(r0.a.getScrimColor(this, r10));
        this.mScrimPaint.setAlpha(clamp(Math.round(r2 * 255.0f), 0, 255));
        int r3 = r9.save();
        if (r10.isOpaque() == false) goto L12;
        r9.clipRect(r10.getLeft(), r10.getTop(), r10.getRight(), r10.getBottom(), Region.Op.DIFFERENCE);
    L12:
        r9.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.mScrimPaint);
        r9.restoreToCount(r3);
    L14:
        return super.drawChild(r9, r10, r11);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] r0 = getDrawableState();
        Drawable r1 = this.mStatusBarBackground;
        boolean r2 = false;
        if (r1 != null) goto L5;
    L7:
        if (r2 == false) goto L10;
        invalidate();
        return;
    L10:
        return;
    L5:
        if (r1.isStateful() == false) goto L7;
        r2 = false | r1.setState(r0);
        goto L7
    }

    void ensurePreDrawListener() {
        int r0 = getChildCount();
        boolean r1 = false;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (hasDependencies(getChildAt(r2)) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        r1 = true;
    L9:
        if (r1 == this.mNeedsPreDrawListener) goto L16;
        if (r1 == false) goto L12;
        addPreDrawListener();
        return;
    L12:
        removePreDrawListener();
        return;
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    protected d generateDefaultLayoutParams() {
        return new d(-2, -2);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    public d generateLayoutParams(AttributeSet r3) {
        return new d(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected d generateLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof d) == false) goto L7;
        return new d((d) r2);
    L7:
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new d((ViewGroup.MarginLayoutParams) r2);
    L11:
        return new d(r2);
    }

    void getChildRect(View r3, boolean r4, Rect r5) {
        if (r3.isLayoutRequested() == false) goto L5;
    L11:
        r5.setEmpty();
        return;
    L5:
        if (r3.getVisibility() == 8) goto L11;
        if (r4 == false) goto L9;
        getDescendantRect(r3, r5);
        return;
    L9:
        r5.set(r3.getLeft(), r3.getTop(), r3.getRight(), r3.getBottom());
    }

    @NonNull
    public List<View> getDependencies(@NonNull View r2) {
        List<View> r3 = this.mChildDag.h(r2);
        this.mTempDependenciesList.clear();
        if (r3 == null) goto L6;
        this.mTempDependenciesList.addAll(r3);
    L6:
        return this.mTempDependenciesList;
    }

    @VisibleForTesting
    final List<View> getDependencySortedChildren() {
        prepareChildren();
        return Collections.unmodifiableList(this.mDependencySortedChildren);
    }

    @NonNull
    public List<View> getDependents(@NonNull View r2) {
        List r3 = this.mChildDag.g(r2);
        this.mTempDependenciesList.clear();
        if (r3 == null) goto L6;
        this.mTempDependenciesList.addAll(r3);
    L6:
        return this.mTempDependenciesList;
    }

    void getDescendantRect(View r1, Rect r2) {
        androidx.coordinatorlayout.widget.b.a(this, r1, r2);
    }

    void getDesiredAnchoredChildRect(View r12, int r13, Rect r14, Rect r15) {
        d r0 = (d) r12.getLayoutParams();
        int r9 = r12.getMeasuredWidth();
        int r10 = r12.getMeasuredHeight();
        getDesiredAnchoredChildRectWithoutConstraints(r12, r13, r14, r15, r0, r9, r10);
        constrainChildRect(r0, r15, r9, r10);
    }

    void getLastChildRect(View r1, Rect r2) {
        r2.set(((d) r1.getLayoutParams()).h());
    }

    @RestrictTo
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.mLastInsets;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.mNestedScrollingParentHelper.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    d getResolvedLayoutParams(View r7) {
        d r0 = (d) r7.getLayoutParams();
        if (r0.b == false) goto L5;
    L21:
        return r0;
    L5:
        if ((r7 instanceof b) == false) goto L11;
        Behavior r8 = ((b) r7).getBehavior();
        if (r8 != null) goto L9;
        Log.e("CoordinatorLayout", "Attached behavior class is null");
    L9:
        r0.o(r8);
    L10:
        r0.b = true;
        goto L21
    L11:
        Class<?> r9 = r7.getClass();
        DefaultBehavior r1 = null;
    L12:
        if (r9 == null) goto L16;
        r1 = (DefaultBehavior) r9.getAnnotation(DefaultBehavior.class);
        if (r1 != null) goto L16;
        r9 = r9.getSuperclass();
    L16:
        if (r1 == null) goto L10;
        r0.o(r1.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));     // Catch: Exception -> L19
    L19:
        e = move-exception;
        Log.e("CoordinatorLayout", "Default behavior class " + r1.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
        goto L10
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.mStatusBarBackground;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    public boolean isPointInChildBounds(@NonNull View r2, int r3, int r4) {
        Rect r0 = acquireTempRect();
        getDescendantRect(r2, r0);
        boolean r5 = r0.contains(r3, r4);     // Catch: Throwable -> L6
        releaseTempRect(r0);
        return r5;
    L6:
        th = move-exception;
        releaseTempRect(r0);
        throw th;
    }

    void offsetChildToAnchor(View r17, int r18) {
        d r10 = (d) r17.getLayoutParams();
        if (r10.k == null) goto L20;
        Rect r11 = acquireTempRect();
        Rect r12 = acquireTempRect();
        Rect r13 = acquireTempRect();
        getDescendantRect(r10.k, r11);
        boolean r14 = false;
        getChildRect(r17, false, r12);
        int r15 = r17.getMeasuredWidth();
        int r7 = r17.getMeasuredHeight();
        getDesiredAnchoredChildRectWithoutConstraints(r17, r18, r11, r13, r10, r15, r7);
        if (r13.left == r12.left) goto L7;
    L8:
        r14 = true;
    L9:
        constrainChildRect(r10, r13, r15, r7);
        int r0 = r13.left - r12.left;
        int r1 = r13.top - r12.top;
        if (r0 == 0) goto L12;
        ViewCompat.h0(r17, r0);
    L12:
        if (r1 == 0) goto L14;
        ViewCompat.i0(r17, r1);
    L14:
        if (r14 == false) goto L18;
        Behavior r2 = r10.f();
        if (r2 == null) goto L18;
        r2.onDependentViewChanged(this, r17, r10.k);
    L18:
        releaseTempRect(r11);
        releaseTempRect(r12);
        releaseTempRect(r13);
        return;
    L7:
        if (r13.top == r12.top) goto L9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        resetTouchBehaviors(false);
        if (this.mNeedsPreDrawListener == false) goto L9;
        if (this.mOnPreDrawListener != null) goto L7;
        this.mOnPreDrawListener = new e(this);
    L7:
        getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
    L9:
        if (this.mLastInsets == null) goto L11;
    L13:
        this.mIsAttachedToWindow = true;
        return;
    L11:
        if (ViewCompat.D(this) == false) goto L13;
        ViewCompat.u0(this);
        goto L13
    }

    final void onChildViewsChanged(int r18) {
        int r2 = ViewCompat.G(this);
        int r3 = this.mDependencySortedChildren.size();
        Rect r4 = acquireTempRect();
        Rect r5 = acquireTempRect();
        Rect r6 = acquireTempRect();
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L61;
        View r9 = this.mDependencySortedChildren.get(r8);
        d r10 = (d) r9.getLayoutParams();
        if (r18 == 0) goto L7;
    L9:
        int r11 = 0;
    L10:
        if (r11 >= r8) goto L15;
        View r12 = this.mDependencySortedChildren.get(r11);
        if (r10.l != r12) goto L14;
        offsetChildToAnchor(r9, r2);
    L14:
        r11 = r11 + 1;
        goto L10
    L15:
        getChildRect(r9, true, r5);
        if (r10.g == 0) goto L34;
        if (r5.isEmpty() == true) goto L34;
        int r13 = r.b(r10.g, r2);
        int r14 = r13 & 112;
        if (r14 != 48) goto L22;
        r4.top = Math.max(r4.top, r5.bottom);
    L26:
        int r15 = r13 & 7;
        if (r15 != 3) goto L29;
        r4.left = Math.max(r4.left, r5.right);
        goto L34
    L29:
        if (r15 != 5) goto L34;
        r4.right = Math.max(r4.right, getWidth() - r5.left);
        goto L34
    L22:
        if (r14 != 80) goto L26;
        r4.bottom = Math.max(r4.bottom, getHeight() - r5.top);
    L34:
        if (r10.h == 0) goto L39;
        if (r9.getVisibility() != 0) goto L39;
        offsetChildByInset(r9, r4, r2);
    L39:
        if (r18 == 2) goto L44;
        getLastChildRect(r9, r6);
        if (r6.equals(r5) == true) goto L60;
        recordLastChildRect(r9, r5);
    L60:
        r8 = r8 + 1;
    L44:
        int r16 = r8 + 1;
    L45:
        if (r16 >= r3) goto L60;
        View r17 = this.mDependencySortedChildren.get(r16);
        d r19 = (d) r17.getLayoutParams();
        Behavior r110 = r19.f();
        if (r110 == null) goto L59;
        if (r110.layoutDependsOn(this, r17, r9) == false) goto L59;
        if (r18 == 0) goto L52;
    L54:
        if (r18 == 2) goto L56;
        boolean r111 = r110.onDependentViewChanged(this, r17, r9);
    L57:
        if (r18 != 1) goto L59;
        r19.p(r111);
        goto L59
    L56:
        r110.onDependentViewRemoved(this, r17, r9);
        r111 = true;
        goto L57
    L52:
        if (r19.g() == false) goto L54;
        r19.k();
    L59:
        r16 = r16 + 1;
        goto L45
    L7:
        if (r9.getVisibility() != 8) goto L9;
    L61:
        releaseTempRect(r4);
        releaseTempRect(r5);
        releaseTempRect(r6);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        resetTouchBehaviors(false);
        if (this.mNeedsPreDrawListener == true) goto L5;
    L7:
        View r1 = this.mNestedScrollingTarget;
        if (r1 == null) goto L10;
        onStopNestedScroll(r1);
    L10:
        this.mIsAttachedToWindow = false;
        return;
    L5:
        if (this.mOnPreDrawListener == null) goto L7;
        getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        goto L7
    }

    @Override // android.view.View
    public void onDraw(Canvas r5) {
        super.onDraw(r5);
        if (this.mDrawStatusBarBackground == true) goto L5;
        return;
    L5:
        if (this.mStatusBarBackground == null) goto L14;
        WindowInsetsCompat r0 = this.mLastInsets;
        if (r0 == null) goto L9;
        int r1 = r0.l();
    L10:
        if (r1 <= 0) goto L15;
        this.mStatusBarBackground.setBounds(0, 0, getWidth(), r1);
        this.mStatusBarBackground.draw(r5);
        return;
    L15:
        return;
    L9:
        r1 = 0;
        goto L10
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r4) {
        int r0 = r4.getActionMasked();
        if (r0 != 0) goto L5;
        resetTouchBehaviors(true);
    L5:
        boolean r5 = performIntercept(r4, 0);
        if (r0 != 1) goto L8;
    L9:
        resetTouchBehaviors(true);
    L10:
        return r5;
    L8:
        if (r0 != 3) goto L10;
        goto L9
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        int r7 = ViewCompat.G(this);
        int r8 = this.mDependencySortedChildren.size();
        int r9 = 0;
    L3:
        if (r9 >= r8) goto L13;
        View r10 = this.mDependencySortedChildren.get(r9);
        if (r10.getVisibility() == 8) goto L12;
        Behavior r11 = ((d) r10.getLayoutParams()).f();
        if (r11 != null) goto L10;
    L11:
        onLayoutChild(r10, r7);
        goto L12
    L10:
        if (r11.onLayoutChild(this, r10, r7) == false) goto L11;
    L12:
        r9 = r9 + 1;
        goto L3
    }

    public void onLayoutChild(@NonNull View r3, int r4) {
        d r0 = (d) r3.getLayoutParams();
        if (r0.a() == true) goto L13;
        View r1 = r0.k;
        if (r1 == null) goto L7;
        layoutChildWithAnchor(r3, r1, r4);
        return;
    L7:
        int r2 = r0.e;
        if (r2 < 0) goto L10;
        layoutChildWithKeyline(r3, r2, r4);
        return;
    L10:
        layoutChild(r3, r4);
        return;
    L13:
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    @Override // android.view.View
    protected void onMeasure(int r31, int r32) {
        prepareChildren();
        ensurePreDrawListener();
        int r8 = getPaddingLeft();
        int r0 = getPaddingTop();
        int r9 = getPaddingRight();
        int r1 = getPaddingBottom();
        int r10 = ViewCompat.G(this);
        if (r10 != 1) goto L5;
        boolean r12 = true;
    L6:
        int r13 = View.MeasureSpec.getMode(r31);
        int r14 = View.MeasureSpec.getSize(r31);
        int r15 = View.MeasureSpec.getMode(r32);
        int r16 = View.MeasureSpec.getSize(r32);
        int r17 = r8 + r9;
        int r18 = r0 + r1;
        int r2 = getSuggestedMinimumWidth();
        int r3 = getSuggestedMinimumHeight();
        if (this.mLastInsets != null) goto L9;
    L11:
        boolean r19 = false;
    L12:
        int r6 = this.mDependencySortedChildren.size();
        int r5 = r2;
        int r4 = r3;
        int r7 = 0;
        int r11 = 0;
    L13:
        if (r11 >= r6) goto L49;
        View r20 = this.mDependencySortedChildren.get(r11);
        if (r20.getVisibility() != 8) goto L17;
        int r22 = r11;
        int r29 = r6;
        int r28 = r8;
    L48:
        r11 = r22 + 1;
        r8 = r28;
        r6 = r29;
        goto L13
    L17:
        d r21 = (d) r20.getLayoutParams();
        int r23 = r21.e;
        if (r23 < 0) goto L33;
        if (r13 == 0) goto L33;
        int r24 = getKeyline(r23);
        int r110 = r.b(resolveKeylineGravity(r21.c), r10) & 7;
        int r25 = r7;
        if (r110 != 3) goto L24;
        if (r12 == true) goto L24;
    L26:
        int r26 = Math.max(0, (r14 - r9) - r24);
    L35:
        if (r19 == true) goto L37;
    L39:
        int r111 = r31;
        int r27 = r32;
    L40:
        Behavior r30 = r21.f();
        if (r30 == null) goto L45;
        d r210 = r21;
        int r211 = r25;
        r22 = r11;
        int r212 = r4;
        r28 = r8;
        int r33 = r5;
        r29 = r6;
        if (r30.onMeasureChild(this, r20, r111, r26, r27, 0) == false) goto L46;
    L47:
        d r34 = r210;
        int r35 = Math.max(r33, ((r17 + r20.getMeasuredWidth()) + ((ViewGroup.MarginLayoutParams) r34).leftMargin) + ((ViewGroup.MarginLayoutParams) r34).rightMargin);
        int r36 = ((r18 + r20.getMeasuredHeight()) + ((ViewGroup.MarginLayoutParams) r34).topMargin) + ((ViewGroup.MarginLayoutParams) r34).bottomMargin;
        int r37 = Math.max(r212, r36);
        int r112 = r211;
        r7 = View.combineMeasuredStates(r112, r20.getMeasuredState());
        r5 = r35;
        r4 = r37;
    L46:
        onMeasureChild(r20, r111, r26, r27, 0);
        goto L47
    L45:
        r210 = r21;
        r212 = r4;
        r29 = r6;
        r28 = r8;
        r211 = r25;
        r22 = r11;
        r33 = r5;
        goto L46
    L37:
        if (ViewCompat.D(r20) == true) goto L39;
        int r38 = this.mLastInsets.j() + this.mLastInsets.k();
        int r39 = this.mLastInsets.l() + this.mLastInsets.i();
        int r40 = View.MeasureSpec.makeMeasureSpec(r14 - r38, r13);
        r111 = r40;
        r27 = View.MeasureSpec.makeMeasureSpec(r16 - r39, r15);
    L24:
        if (r110 != 5) goto L27;
        if (r12 == true) goto L26;
    L27:
        if (r110 != 5) goto L30;
        if (r12 == true) goto L30;
    L32:
        r26 = Math.max(0, r24 - r8);
    L30:
        if (r110 != 3) goto L34;
        if (r12 == true) goto L32;
    L34:
        r26 = 0;
    L33:
        r25 = r7;
        goto L34
    L49:
        int r113 = r7;
        setMeasuredDimension(View.resolveSizeAndState(r5, r31, (-16777216) & r113), View.resolveSizeAndState(r4, r32, r113 << 16));
        return;
    L9:
        if (ViewCompat.D(this) == false) goto L11;
        r19 = true;
        goto L12
    L5:
        r12 = false;
        goto L6
    }

    public void onMeasureChild(View r1, int r2, int r3, int r4, int r5) {
        measureChildWithMargins(r1, r2, r3, r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View r12, float r13, float r14, boolean r15) {
        int r0 = getChildCount();
        int r2 = 0;
        boolean r3 = false;
    L3:
        if (r2 >= r0) goto L14;
        View r6 = getChildAt(r2);
        if (r6.getVisibility() == 8) goto L13;
        d r4 = (d) r6.getLayoutParams();
        if (r4.j(0) == false) goto L13;
        Behavior r5 = r4.f();
        if (r5 == null) goto L13;
        r3 = r3 | r5.onNestedFling(this, r6, r12, r13, r14, r15);
    L13:
        r2 = r2 + 1;
        goto L3
    L14:
        if (r3 == false) goto L16;
        onChildViewsChanged(1);
    L16:
        return r3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View r11, float r12, float r13) {
        int r0 = getChildCount();
        int r2 = 0;
        boolean r3 = false;
    L3:
        if (r2 >= r0) goto L14;
        View r6 = getChildAt(r2);
        if (r6.getVisibility() == 8) goto L13;
        d r4 = (d) r6.getLayoutParams();
        if (r4.j(0) == false) goto L13;
        Behavior r5 = r4.f();
        if (r5 == null) goto L13;
        r3 = r3 | r5.onNestedPreFling(this, r6, r11, r12, r13);
    L13:
        r2 = r2 + 1;
        goto L3
    L14:
        return r3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View r7, int r8, int r9, int[] r10) {
        onNestedPreScroll(r7, r8, r9, r10, 0);
    }

    @Override // androidx.core.view.q0
    public void onNestedPreScroll(View r17, int r18, int r19, int[] r20, int r21) {
        int r9 = getChildCount();
        boolean r0 = false;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
    L4:
        if (r11 >= r9) goto L23;
        View r2 = getChildAt(r11);
        if (r2.getVisibility() == 8) goto L22;
        d r1 = (d) r2.getLayoutParams();
        if (r1.j(r21) == false) goto L22;
        Behavior r3 = r1.f();
        if (r3 == null) goto L22;
        int[] r6 = this.mBehaviorConsumed;
        r6[0] = 0;
        r6[1] = 0;
        r3.onNestedPreScroll(this, r2, r17, r18, r19, r6, r21);
        int[] r4 = this.mBehaviorConsumed;
        if (r18 <= 0) goto L16;
        int r5 = Math.max(r12, r4[0]);
    L17:
        r12 = r5;
        int[] r7 = this.mBehaviorConsumed;
        if (r19 <= 0) goto L20;
        int r8 = Math.max(r13, r7[1]);
    L21:
        r13 = r8;
        r0 = true;
        goto L22
    L20:
        r8 = Math.min(r13, r7[1]);
        goto L21
    L16:
        r5 = Math.min(r12, r4[0]);
    L22:
        r11 = r11 + 1;
        goto L4
    L23:
        r20[0] = r12;
        r20[1] = r13;
        if (r0 == false) goto L32;
        onChildViewsChanged(1);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View r8, int r9, int r10, int r11, int r12) {
        onNestedScroll(r8, r9, r10, r11, r12, 0);
    }

    @Override // androidx.core.view.q0
    public void onNestedScroll(View r9, int r10, int r11, int r12, int r13, int r14) {
        onNestedScroll(r9, r10, r11, r12, r13, 0, this.mNestedScrollingV2ConsumedCompat);
    }

    @Override // androidx.core.view.r0
    public void onNestedScroll(@NonNull View r18, int r19, int r20, int r21, int r22, int r23, @NonNull int[] r24) {
        int r11 = getChildCount();
        boolean r0 = false;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
    L4:
        if (r13 >= r11) goto L23;
        View r2 = getChildAt(r13);
        if (r2.getVisibility() == 8) goto L22;
        d r1 = (d) r2.getLayoutParams();
        if (r1.j(r23) == false) goto L22;
        Behavior r3 = r1.f();
        if (r3 == null) goto L22;
        int[] r7 = this.mBehaviorConsumed;
        r7[0] = 0;
        r7[1] = 0;
        r3.onNestedScroll(this, r2, r18, r19, r20, r21, r22, r23, r7);
        int[] r4 = this.mBehaviorConsumed;
        if (r21 <= 0) goto L16;
        int r5 = Math.max(r14, r4[0]);
    L17:
        r14 = r5;
        if (r22 <= 0) goto L20;
        int r6 = Math.max(r15, this.mBehaviorConsumed[1]);
    L21:
        r15 = r6;
        r0 = true;
        goto L22
    L20:
        r6 = Math.min(r15, this.mBehaviorConsumed[1]);
        goto L21
    L16:
        r5 = Math.min(r14, r4[0]);
    L22:
        r13 = r13 + 1;
        goto L4
    L23:
        r24[0] = r24[0] + r14;
        r24[1] = r24[1] + r15;
        if (r0 == false) goto L32;
        onChildViewsChanged(1);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View r2, View r3, int r4) {
        onNestedScrollAccepted(r2, r3, r4, 0);
    }

    @Override // androidx.core.view.q0
    public void onNestedScrollAccepted(View r10, View r11, int r12, int r13) {
        this.mNestedScrollingParentHelper.c(r10, r11, r12, r13);
        this.mNestedScrollingTarget = r11;
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        View r4 = getChildAt(r1);
        d r2 = (d) r4.getLayoutParams();
        if (r2.j(r13) == false) goto L10;
        Behavior r3 = r2.f();
        if (r3 == null) goto L10;
        r3.onNestedScrollAccepted(this, r4, r10, r11, r12, r13);
    L10:
        r1 = r1 + 1;
        goto L3
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r7) {
        if ((r7 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r7);
        return;
    L6:
        SavedState r8 = (SavedState) r7;
        super.onRestoreInstanceState(r8.getSuperState());
        SparseArray<Parcelable> r9 = r8.behaviorStates;
        int r0 = 0;
        int r1 = getChildCount();
    L7:
        if (r0 >= r1) goto L15;
        View r2 = getChildAt(r0);
        int r3 = r2.getId();
        Behavior r4 = getResolvedLayoutParams(r2).f();
        if (r3 == (-1)) goto L14;
        if (r4 == null) goto L14;
        Parcelable r5 = r9.get(r3);
        if (r5 == null) goto L14;
        r4.onRestoreInstanceState(this, r2, r5);
    L14:
        r0 = r0 + 1;
        goto L7
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r0 = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> r1 = new SparseArray();
        int r2 = getChildCount();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L11;
        View r4 = getChildAt(r3);
        int r5 = r4.getId();
        Behavior r6 = ((d) r4.getLayoutParams()).f();
        if (r5 == (-1)) goto L10;
        if (r6 == null) goto L10;
        Parcelable r7 = r6.onSaveInstanceState(this, r4);
        if (r7 == null) goto L10;
        r1.append(r5, r7);
    L10:
        r3 = r3 + 1;
        goto L3
    L11:
        r0.behaviorStates = r1;
        return r0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.s0
    public boolean onStartNestedScroll(View r2, View r3, int r4) {
        return onStartNestedScroll(r2, r3, r4, 0);
    }

    @Override // androidx.core.view.q0
    public boolean onStartNestedScroll(View r15, View r16, int r17, int r18) {
        int r8 = getChildCount();
        int r10 = 0;
        boolean r11 = false;
    L4:
        if (r10 >= r8) goto L13;
        View r2 = getChildAt(r10);
        if (r2.getVisibility() == 8) goto L12;
        d r13 = (d) r2.getLayoutParams();
        Behavior r0 = r13.f();
        if (r0 == null) goto L11;
        boolean r1 = r0.onStartNestedScroll(this, r2, r15, r16, r17, r18);
        r11 = r11 | r1;
        r13.r(r18, r1);
        goto L12
    L11:
        r13.r(r18, false);
    L12:
        r10 = r10 + 1;
        goto L4
    L13:
        return r11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View r2) {
        onStopNestedScroll(r2, 0);
    }

    @Override // androidx.core.view.q0
    public void onStopNestedScroll(View r6, int r7) {
        this.mNestedScrollingParentHelper.e(r6, r7);
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L12;
        View r2 = getChildAt(r1);
        d r3 = (d) r2.getLayoutParams();
        if (r3.j(r7) == false) goto L11;
        Behavior r4 = r3.f();
        if (r4 == null) goto L10;
        r4.onStopNestedScroll(this, r2, r6, r7);
    L10:
        r3.l(r7);
        r3.k();
    L11:
        r1 = r1 + 1;
        goto L3
    L12:
        this.mNestedScrollingTarget = null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r18) {
        int r2 = r18.getActionMasked();
        if (this.mBehaviorTouchView != null) goto L7;
        boolean r3 = performIntercept(r18, 1);
        if (r3 == true) goto L8;
    L11:
        boolean r6 = false;
    L12:
        MotionEvent r8 = null;
        if (this.mBehaviorTouchView != null) goto L15;
        r6 = r6 | super.onTouchEvent(r18);
    L17:
        if (r8 == null) goto L19;
        r8.recycle();
    L19:
        if (r2 != 1) goto L21;
    L22:
        resetTouchBehaviors(false);
    L23:
        return r6;
    L21:
        if (r2 != 3) goto L23;
    L15:
        if (r3 == false) goto L17;
        long r11 = SystemClock.uptimeMillis();
        r8 = MotionEvent.obtain(r11, r11, 3, 0.0f, 0.0f, 0);
        super.onTouchEvent(r8);
    L8:
        Behavior r7 = ((d) this.mBehaviorTouchView.getLayoutParams()).f();
        if (r7 == null) goto L11;
        r6 = r7.onTouchEvent(this, this.mBehaviorTouchView, r18);
        goto L12
    L7:
        r3 = false;
        goto L8
    }

    void recordLastChildRect(View r1, Rect r2) {
        ((d) r1.getLayoutParams()).q(r2);
    }

    void removePreDrawListener() {
        if (this.mIsAttachedToWindow == true) goto L5;
    L7:
        this.mNeedsPreDrawListener = false;
        return;
    L5:
        if (this.mOnPreDrawListener == null) goto L7;
        getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        goto L7
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View r2, Rect r3, boolean r4) {
        Behavior r0 = ((d) r2.getLayoutParams()).f();
        if (r0 == null) goto L9;
        if (r0.onRequestChildRectangleOnScreen(this, r2, r3, r4) == false) goto L9;
        return true;
    L9:
        return super.requestChildRectangleOnScreen(r2, r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r1) {
        super.requestDisallowInterceptTouchEvent(r1);
        if (r1 == true) goto L5;
        return;
    L5:
        if (this.mDisallowInterceptReset == true) goto L9;
        resetTouchBehaviors(false);
        this.mDisallowInterceptReset = true;
        return;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean r1) {
        super.setFitsSystemWindows(r1);
        setupForInsets();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener r1) {
        this.mOnHierarchyChangeListener = r1;
    }

    public void setStatusBarBackground(@Nullable Drawable r3) {
        Drawable r0 = this.mStatusBarBackground;
        if (r0 == r3) goto L21;
        Drawable r1 = null;
        if (r0 == null) goto L7;
        r0.setCallback(null);
    L7:
        if (r3 == null) goto L9;
        r1 = r3.mutate();
    L9:
        this.mStatusBarBackground = r1;
        if (r1 != null) goto L12;
    L19:
        ViewCompat.o0(this);
        return;
    L12:
        if (r1.isStateful() == false) goto L14;
        this.mStatusBarBackground.setState(getDrawableState());
    L14:
        androidx.core.graphics.drawable.a.m(this.mStatusBarBackground, ViewCompat.G(this));
        Drawable r4 = this.mStatusBarBackground;
        if (getVisibility() != 0) goto L17;
        boolean r2 = true;
    L18:
        r4.setVisible(r2, false);
        this.mStatusBarBackground.setCallback(this);
        goto L19
    L17:
        r2 = false;
        goto L18
    }

    public void setStatusBarBackgroundColor(@ColorInt int r2) {
        setStatusBarBackground(new ColorDrawable(r2));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int r2) {
        if (r2 == 0) goto L4;
        Drawable r3 = ContextCompat.getDrawable(getContext(), r2);
    L5:
        setStatusBarBackground(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        if (r3 != 0) goto L5;
        boolean r4 = true;
    L6:
        Drawable r1 = this.mStatusBarBackground;
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.isVisible() == r4) goto L13;
        this.mStatusBarBackground.setVisible(r4, false);
        return;
    L13:
        return;
    L5:
        r4 = false;
        goto L6
    }

    final WindowInsetsCompat setWindowInsets(WindowInsetsCompat r4) {
        if (androidx.core.util.c.a(this.mLastInsets, r4) == true) goto L18;
        this.mLastInsets = r4;
        boolean r0 = true;
        if (r4 != null) goto L7;
    L9:
        boolean r2 = false;
    L10:
        this.mDrawStatusBarBackground = r2;
        if (r2 == false) goto L13;
    L15:
        r0 = false;
    L16:
        setWillNotDraw(r0);
        WindowInsetsCompat r5 = dispatchApplyWindowInsetsToBehaviors(r4);
        requestLayout();
        return r5;
    L13:
        if (getBackground() != null) goto L15;
    L7:
        if (r4.l() <= 0) goto L9;
        r2 = true;
        goto L10
    L18:
        return r4;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable r2) {
        if (super.verifyDrawable(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (r2 == this.mStatusBarBackground) goto L8;
        return false;
    }
}
