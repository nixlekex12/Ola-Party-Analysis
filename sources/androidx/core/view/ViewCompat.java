package androidx.core.view;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.View$OnUnhandledKeyEventListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class ViewCompat {
    private static final AtomicInteger a = null;
    private static WeakHashMap<View, e3> b;
    private static Field c;
    private static boolean d;
    private static ThreadLocal<Rect> e;
    private static final int[] f = null;
    private static final w0 g = null;
    private static final e h = null;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FocusDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FocusRealDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FocusRelativeDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NestedScrollType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ScrollAxis {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ScrollIndicators {
    }

    class a extends f<Boolean> {
        a(int r1, Class r2, int r3) {
            super(r1, r2, r3);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ Boolean d(@NonNull View r1) {
            return i(r1);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ void e(@NonNull View r1, Boolean r2) {
            j(r1, r2);
        }

        @Override // androidx.core.view.ViewCompat.f
        /* bridge */ /* synthetic */ boolean h(Boolean r1, Boolean r2) {
            return k(r1, r2);
        }

        @RequiresApi
        Boolean i(@NonNull View r1) {
            return Boolean.valueOf(q.d(r1));
        }

        @RequiresApi
        void j(@NonNull View r1, Boolean r2) {
            q.i(r1, r2.booleanValue());
        }

        boolean k(Boolean r1, Boolean r2) {
            return !a(r1, r2);
        }
    }

    class b extends f<CharSequence> {
        b(int r1, Class r2, int r3, int r4) {
            super(r1, r2, r3, r4);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ CharSequence d(View r1) {
            return i(r1);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ void e(View r1, CharSequence r2) {
            j(r1, r2);
        }

        @Override // androidx.core.view.ViewCompat.f
        /* bridge */ /* synthetic */ boolean h(CharSequence r1, CharSequence r2) {
            return k(r1, r2);
        }

        @RequiresApi
        CharSequence i(View r1) {
            return q.b(r1);
        }

        @RequiresApi
        void j(View r1, CharSequence r2) {
            q.h(r1, r2);
        }

        boolean k(CharSequence r1, CharSequence r2) {
            return !TextUtils.equals(r1, r2);
        }
    }

    class c extends f<CharSequence> {
        c(int r1, Class r2, int r3, int r4) {
            super(r1, r2, r3, r4);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ CharSequence d(View r1) {
            return i(r1);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ void e(View r1, CharSequence r2) {
            j(r1, r2);
        }

        @Override // androidx.core.view.ViewCompat.f
        /* bridge */ /* synthetic */ boolean h(CharSequence r1, CharSequence r2) {
            return k(r1, r2);
        }

        @RequiresApi
        CharSequence i(View r1) {
            return s.a(r1);
        }

        @RequiresApi
        void j(View r1, CharSequence r2) {
            s.b(r1, r2);
        }

        boolean k(CharSequence r1, CharSequence r2) {
            return !TextUtils.equals(r1, r2);
        }
    }

    class d extends f<Boolean> {
        d(int r1, Class r2, int r3) {
            super(r1, r2, r3);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ Boolean d(View r1) {
            return i(r1);
        }

        @Override // androidx.core.view.ViewCompat.f
        @RequiresApi
        /* bridge */ /* synthetic */ void e(View r1, Boolean r2) {
            j(r1, r2);
        }

        @Override // androidx.core.view.ViewCompat.f
        /* bridge */ /* synthetic */ boolean h(Boolean r1, Boolean r2) {
            return k(r1, r2);
        }

        @RequiresApi
        Boolean i(View r1) {
            return Boolean.valueOf(q.c(r1));
        }

        @RequiresApi
        void j(View r1, Boolean r2) {
            q.g(r1, r2.booleanValue());
        }

        boolean k(Boolean r1, Boolean r2) {
            return !a(r1, r2);
        }
    }

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        private final WeakHashMap<View, Boolean> a;

        e() {
            this.a = new WeakHashMap();
        }

        @RequiresApi
        private void b(View r2, boolean r3) {
            if (r2.isShown() == true) goto L5;
        L7:
            boolean r0 = false;
        L8:
            if (r3 == r0) goto L14;
            if (r0 == false) goto L11;
            int r4 = 16;
        L12:
            ViewCompat.g0(r2, r4);
            this.a.put(r2, Boolean.valueOf(r0));
            return;
        L11:
            r4 = 32;
            goto L12
        L14:
            return;
        L5:
            if (r2.getWindowVisibility() != 0) goto L7;
            r0 = true;
            goto L8
        }

        @RequiresApi
        private void c(View r1) {
            r1.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @RequiresApi
        private void e(View r1) {
            h.o(r1.getViewTreeObserver(), this);
        }

        @RequiresApi
        void a(View r3) {
            WeakHashMap<View, Boolean> r0 = this.a;
            if (r3.isShown() == true) goto L5;
        L7:
            boolean r1 = false;
        L8:
            r0.put(r3, Boolean.valueOf(r1));
            r3.addOnAttachStateChangeListener(this);
            if (k.b(r3) == false) goto L12;
            c(r3);
            return;
        L12:
            return;
        L5:
            if (r3.getWindowVisibility() != 0) goto L7;
            r1 = true;
            goto L8
        }

        @RequiresApi
        void d(View r2) {
            this.a.remove(r2);
            r2.removeOnAttachStateChangeListener(this);
            e(r2);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @RequiresApi
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 28) goto L8;
            Iterator<Map.Entry<View, Boolean>> r0 = this.a.entrySet().iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            Map.Entry<View, Boolean> r1 = r0.next();
            b(r1.getKey(), r1.getValue().booleanValue());
            goto L6
        L10:
            return;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @RequiresApi
        public void onViewAttachedToWindow(View r1) {
            c(r1);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r1) {
        }
    }

    static abstract class f<T> {
        private final int a;
        private final Class<T> b;
        private final int c;
        private final int d;

        f(int r2, Class<T> r3, int r4) {
            this(r2, r3, 0, r4);
        }

        f(int r1, Class<T> r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.d = r3;
            this.c = r4;
        }

        private boolean b() {
            return true;
        }

        private boolean c() {
            if (Build.VERSION.SDK_INT < this.c) goto L5;
            return true;
        L5:
            return false;
        }

        boolean a(Boolean r3, Boolean r4) {
            if (r3 != null) goto L5;
        L7:
            boolean r5 = false;
        L8:
            if (r4 != null) goto L10;
        L12:
            boolean r6 = false;
        L13:
            if (r5 == r6) goto L17;
            return false;
        L17:
            return true;
        L10:
            if (r4.booleanValue() == false) goto L12;
            r6 = true;
            goto L13
        L5:
            if (r3.booleanValue() == false) goto L7;
            r5 = true;
            goto L8
        }

        abstract T d(View r1);

        abstract void e(View r1, T r2);

        T f(View r2) {
            if (c() == false) goto L7;
            return d(r2);
        L7:
            if (b() == false) goto L11;
            T r3 = (T) r2.getTag(this.a);
            if (this.b.isInstance(r3) == false) goto L13;
            return r3;
        L13:
            return null;
        L11:
            return null;
        }

        void g(View r2, T r3) {
            if (c() == false) goto L6;
            e(r2, r3);
            return;
        L6:
            if (b() == true) goto L8;
            return;
        L8:
            if (h(f(r2), r3) == false) goto L13;
            ViewCompat.m(r2);
            r2.setTag(this.a, r3);
            ViewCompat.g0(r2, this.d);
            return;
        }

        abstract boolean h(T r1, T r2);
    }

    @RequiresApi
    static class g {
        @DoNotInline
        static boolean a(@NonNull View r0) {
            return r0.hasOnClickListeners();
        }
    }

    @RequiresApi
    static class h {
        @DoNotInline
        static AccessibilityNodeProvider a(View r0) {
            return r0.getAccessibilityNodeProvider();
        }

        @DoNotInline
        static boolean b(View r0) {
            return r0.getFitsSystemWindows();
        }

        @DoNotInline
        static int c(View r0) {
            return r0.getImportantForAccessibility();
        }

        @DoNotInline
        static int d(View r0) {
            return r0.getMinimumHeight();
        }

        @DoNotInline
        static int e(View r0) {
            return r0.getMinimumWidth();
        }

        @DoNotInline
        static ViewParent f(View r0) {
            return r0.getParentForAccessibility();
        }

        @DoNotInline
        static int g(View r0) {
            return r0.getWindowSystemUiVisibility();
        }

        @DoNotInline
        static boolean h(View r0) {
            return r0.hasOverlappingRendering();
        }

        @DoNotInline
        static boolean i(View r0) {
            return r0.hasTransientState();
        }

        @DoNotInline
        static boolean j(View r0, int r1, Bundle r2) {
            return r0.performAccessibilityAction(r1, r2);
        }

        @DoNotInline
        static void k(View r0) {
            r0.postInvalidateOnAnimation();
        }

        @DoNotInline
        static void l(View r0, int r1, int r2, int r3, int r4) {
            r0.postInvalidateOnAnimation(r1, r2, r3, r4);
        }

        @DoNotInline
        static void m(View r0, Runnable r1) {
            r0.postOnAnimation(r1);
        }

        @DoNotInline
        static void n(View r0, Runnable r1, long r2) {
            r0.postOnAnimationDelayed(r1, r2);
        }

        @DoNotInline
        static void o(ViewTreeObserver r0, ViewTreeObserver.OnGlobalLayoutListener r1) {
            r0.removeOnGlobalLayoutListener(r1);
        }

        @DoNotInline
        static void p(View r0) {
            r0.requestFitSystemWindows();
        }

        @DoNotInline
        static void q(View r0, Drawable r1) {
            r0.setBackground(r1);
        }

        @DoNotInline
        static void r(View r0, boolean r1) {
            r0.setHasTransientState(r1);
        }

        @DoNotInline
        static void s(View r0, int r1) {
            r0.setImportantForAccessibility(r1);
        }
    }

    @RequiresApi
    static class i {
        @DoNotInline
        static int a() {
            return View.generateViewId();
        }

        @DoNotInline
        static Display b(@NonNull View r0) {
            return r0.getDisplay();
        }

        @DoNotInline
        static int c(View r0) {
            return r0.getLabelFor();
        }

        @DoNotInline
        static int d(View r0) {
            return r0.getLayoutDirection();
        }

        @DoNotInline
        static int e(View r0) {
            return r0.getPaddingEnd();
        }

        @DoNotInline
        static int f(View r0) {
            return r0.getPaddingStart();
        }

        @DoNotInline
        static boolean g(View r0) {
            return r0.isPaddingRelative();
        }

        @DoNotInline
        static void h(View r0, int r1) {
            r0.setLabelFor(r1);
        }

        @DoNotInline
        static void i(View r0, Paint r1) {
            r0.setLayerPaint(r1);
        }

        @DoNotInline
        static void j(View r0, int r1) {
            r0.setLayoutDirection(r1);
        }

        @DoNotInline
        static void k(View r0, int r1, int r2, int r3, int r4) {
            r0.setPaddingRelative(r1, r2, r3, r4);
        }
    }

    @RequiresApi
    static class j {
        @DoNotInline
        static Rect a(@NonNull View r0) {
            return r0.getClipBounds();
        }

        @DoNotInline
        static boolean b(@NonNull View r0) {
            return r0.isInLayout();
        }

        @DoNotInline
        static void c(@NonNull View r0, Rect r1) {
            r0.setClipBounds(r1);
        }
    }

    @RequiresApi
    static class k {
        @DoNotInline
        static int a(View r0) {
            return r0.getAccessibilityLiveRegion();
        }

        @DoNotInline
        static boolean b(@NonNull View r0) {
            return r0.isAttachedToWindow();
        }

        @DoNotInline
        static boolean c(@NonNull View r0) {
            return r0.isLaidOut();
        }

        @DoNotInline
        static boolean d(@NonNull View r0) {
            return r0.isLayoutDirectionResolved();
        }

        @DoNotInline
        static void e(ViewParent r0, View r1, View r2, int r3) {
            r0.notifySubtreeAccessibilityStateChanged(r1, r2, r3);
        }

        @DoNotInline
        static void f(View r0, int r1) {
            r0.setAccessibilityLiveRegion(r1);
        }

        @DoNotInline
        static void g(AccessibilityEvent r0, int r1) {
            r0.setContentChangeTypes(r1);
        }
    }

    @RequiresApi
    static class l {
        @DoNotInline
        static WindowInsets a(View r0, WindowInsets r1) {
            return r0.dispatchApplyWindowInsets(r1);
        }

        @DoNotInline
        static WindowInsets b(View r0, WindowInsets r1) {
            return r0.onApplyWindowInsets(r1);
        }

        @DoNotInline
        static void c(View r0) {
            r0.requestApplyInsets();
        }
    }

    @RequiresApi
    private static class m {

        class a implements View.OnApplyWindowInsetsListener {
            WindowInsetsCompat a;
            final /* synthetic */ View b;
            final /* synthetic */ u0 c;

            a(View r1, u0 r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View r5, WindowInsets r6) {
                WindowInsetsCompat r0 = WindowInsetsCompat.x(r6, r5);
                int r1 = Build.VERSION.SDK_INT;
                if (r1 >= 30) goto L8;
                m.a(r6, this.b);
                if (r0.equals(this.a) == false) goto L8;
                return this.c.onApplyWindowInsets(r5, r0).v();
            L8:
                this.a = r0;
                WindowInsetsCompat r7 = this.c.onApplyWindowInsets(r5, r0);
                if (r1 >= 30) goto L11;
                ViewCompat.u0(r5);
                return r7.v();
            L11:
                return r7.v();
            }
        }

        @DoNotInline
        static void a(@NonNull WindowInsets r1, @NonNull View r2) {
            View.OnApplyWindowInsetsListener r0 = (View.OnApplyWindowInsetsListener) r2.getTag(R.id.tag_window_insets_animation_callback);
            if (r0 == null) goto L6;
            r0.onApplyWindowInsets(r2, r1);
            return;
        }

        @DoNotInline
        static WindowInsetsCompat b(@NonNull View r1, @NonNull WindowInsetsCompat r2, @NonNull Rect r3) {
            WindowInsets r0 = r2.v();
            if (r0 != null) goto L5;
            r3.setEmpty();
            return r2;
        L5:
            return WindowInsetsCompat.x(r1.computeSystemWindowInsets(r0, r3), r1);
        }

        @DoNotInline
        static boolean c(@NonNull View r0, float r1, float r2, boolean r3) {
            return r0.dispatchNestedFling(r1, r2, r3);
        }

        @DoNotInline
        static boolean d(@NonNull View r0, float r1, float r2) {
            return r0.dispatchNestedPreFling(r1, r2);
        }

        @DoNotInline
        static boolean e(View r0, int r1, int r2, int[] r3, int[] r4) {
            return r0.dispatchNestedPreScroll(r1, r2, r3, r4);
        }

        @DoNotInline
        static boolean f(View r0, int r1, int r2, int r3, int r4, int[] r5) {
            return r0.dispatchNestedScroll(r1, r2, r3, r4, r5);
        }

        @DoNotInline
        static ColorStateList g(View r0) {
            return r0.getBackgroundTintList();
        }

        @DoNotInline
        static PorterDuff.Mode h(View r0) {
            return r0.getBackgroundTintMode();
        }

        @DoNotInline
        static float i(View r0) {
            return r0.getElevation();
        }

        @Nullable
        @DoNotInline
        public static WindowInsetsCompat j(@NonNull View r0) {
            return WindowInsetsCompat.a.a(r0);
        }

        @DoNotInline
        static String k(View r0) {
            return r0.getTransitionName();
        }

        @DoNotInline
        static float l(View r0) {
            return r0.getTranslationZ();
        }

        @DoNotInline
        static float m(@NonNull View r0) {
            return r0.getZ();
        }

        @DoNotInline
        static boolean n(View r0) {
            return r0.hasNestedScrollingParent();
        }

        @DoNotInline
        static boolean o(View r0) {
            return r0.isImportantForAccessibility();
        }

        @DoNotInline
        static boolean p(View r0) {
            return r0.isNestedScrollingEnabled();
        }

        @DoNotInline
        static void q(View r0, ColorStateList r1) {
            r0.setBackgroundTintList(r1);
        }

        @DoNotInline
        static void r(View r0, PorterDuff.Mode r1) {
            r0.setBackgroundTintMode(r1);
        }

        @DoNotInline
        static void s(View r0, float r1) {
            r0.setElevation(r1);
        }

        @DoNotInline
        static void t(View r0, boolean r1) {
            r0.setNestedScrollingEnabled(r1);
        }

        @DoNotInline
        static void u(@NonNull View r2, @Nullable u0 r3) {
            if (Build.VERSION.SDK_INT >= 30) goto L5;
            r2.setTag(R.id.tag_on_apply_window_listener, r3);
        L5:
            if (r3 != null) goto L8;
            r2.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) r2.getTag(R.id.tag_window_insets_animation_callback));
            return;
        L8:
            r2.setOnApplyWindowInsetsListener(new a(r2, r3));
        }

        @DoNotInline
        static void v(View r0, String r1) {
            r0.setTransitionName(r1);
        }

        @DoNotInline
        static void w(View r0, float r1) {
            r0.setTranslationZ(r1);
        }

        @DoNotInline
        static void x(@NonNull View r0, float r1) {
            r0.setZ(r1);
        }

        @DoNotInline
        static boolean y(View r0, int r1) {
            return r0.startNestedScroll(r1);
        }

        @DoNotInline
        static void z(View r0) {
            r0.stopNestedScroll();
        }
    }

    @RequiresApi
    private static class n {
        @Nullable
        public static WindowInsetsCompat a(@NonNull View r1) {
            WindowInsets r0 = g1.a(r1);
            if (r0 != null) goto L6;
            return null;
        L6:
            WindowInsetsCompat r2 = WindowInsetsCompat.w(r0);
            r2.t(r2);
            r2.d(r1.getRootView());
            return r2;
        }

        @DoNotInline
        static int b(@NonNull View r0) {
            return i1.a(r0);
        }

        @DoNotInline
        static void c(@NonNull View r0, int r1) {
            f1.a(r0, r1);
        }

        @DoNotInline
        static void d(@NonNull View r0, int r1, int r2) {
            h1.a(r0, r1, r2);
        }
    }

    @RequiresApi
    static class o {
        @DoNotInline
        static void a(@NonNull View r0) {
            m1.a(r0);
        }

        @DoNotInline
        static void b(View r0) {
            o1.a(r0);
        }

        @DoNotInline
        static void c(View r0) {
            k1.a(r0);
        }

        @DoNotInline
        static void d(@NonNull View r0, PointerIcon r1) {
            n1.a(r0, r1);
        }

        @DoNotInline
        static boolean e(@NonNull View r0, @Nullable ClipData r1, @NonNull View.DragShadowBuilder r2, @Nullable Object r3, int r4) {
            return l1.a(r0, r1, r2, r3, r4);
        }

        @DoNotInline
        static void f(@NonNull View r0, @NonNull View.DragShadowBuilder r1) {
            j1.a(r0, r1);
        }
    }

    @RequiresApi
    static class p {
        @DoNotInline
        static void a(@NonNull View r0, Collection<View> r1, int r2) {
            y1.a(r0, r1, r2);
        }

        @DoNotInline
        static int b(View r0) {
            return p1.a(r0);
        }

        @DoNotInline
        static int c(@NonNull View r0) {
            return u1.a(r0);
        }

        @DoNotInline
        static boolean d(@NonNull View r0) {
            return b2.a(r0);
        }

        @DoNotInline
        static boolean e(@NonNull View r0) {
            return z1.a(r0);
        }

        @DoNotInline
        static boolean f(View r0) {
            return t1.a(r0);
        }

        @DoNotInline
        static boolean g(@NonNull View r0) {
            return c2.a(r0);
        }

        @DoNotInline
        static View h(@NonNull View r0, View r1, int r2) {
            return s1.a(r0, r1, r2);
        }

        @DoNotInline
        static boolean i(@NonNull View r0) {
            return r1.a(r0);
        }

        @DoNotInline
        static void j(@NonNull View r0, String... r1) {
            w1.a(r0, r1);
        }

        @DoNotInline
        static void k(@NonNull View r0, boolean r1) {
            v1.a(r0, r1);
        }

        @DoNotInline
        static void l(View r0, int r1) {
            a2.a(r0, r1);
        }

        @DoNotInline
        static void m(@NonNull View r0, boolean r1) {
            q1.a(r0, r1);
        }

        @DoNotInline
        static void n(View r0, int r1) {
            x1.a(r0, r1);
        }

        @DoNotInline
        static void o(@NonNull View r0, CharSequence r1) {
            androidx.appcompat.widget.k2.a(r0, r1);
        }
    }

    @RequiresApi
    static class q {
        @DoNotInline
        static void a(@NonNull View r2, @NonNull final v r3) {
            androidx.collection.h r1 = (androidx.collection.h) r2.getTag(R.id.tag_unhandled_key_listeners);
            if (r1 != null) goto L5;
            r1 = new androidx.collection.h();
            r2.setTag(R.id.tag_unhandled_key_listeners, r1);
        L5:
            Objects.requireNonNull(r3);
            View$OnUnhandledKeyEventListener r0 = new m2(r3);
            r1.put(r3, r0);
            f2.a(r2, r0);
        }

        @DoNotInline
        static CharSequence b(View r0) {
            return l2.a(r0);
        }

        @DoNotInline
        static boolean c(View r0) {
            return g2.a(r0);
        }

        @DoNotInline
        static boolean d(View r0) {
            return d2.a(r0);
        }

        @DoNotInline
        static void e(@NonNull View r1, @NonNull v r2) {
            androidx.collection.h r0 = (androidx.collection.h) r1.getTag(R.id.tag_unhandled_key_listeners);
            if (r0 != null) goto L5;
            return;
        L5:
            View$OnUnhandledKeyEventListener r3 = (View$OnUnhandledKeyEventListener) r0.get(r2);
            if (r3 == null) goto L9;
            j2.a(r1, r3);
            return;
        }

        @DoNotInline
        static <T> T f(View r0, int r1) {
            return (T) k2.a(r0, r1);
        }

        @DoNotInline
        static void g(View r0, boolean r1) {
            h2.a(r0, r1);
        }

        @DoNotInline
        static void h(View r0, CharSequence r1) {
            i2.a(r0, r1);
        }

        @DoNotInline
        static void i(View r0, boolean r1) {
            e2.a(r0, r1);
        }
    }

    @RequiresApi
    private static class r {
        @DoNotInline
        static View.AccessibilityDelegate a(View r0) {
            return p2.a(r0);
        }

        @DoNotInline
        static List<Rect> b(View r0) {
            return n2.a(r0);
        }

        @DoNotInline
        static void c(@NonNull View r0, @NonNull Context r1, @NonNull int[] r2, @Nullable AttributeSet r3, @NonNull TypedArray r4, int r5, int r6) {
            q2.a(r0, r1, r2, r3, r4, r5, r6);
        }

        @DoNotInline
        static void d(View r0, List<Rect> r1) {
            o2.a(r0, r1);
        }
    }

    @RequiresApi
    private static class s {
        @DoNotInline
        static CharSequence a(View r0) {
            return s2.a(r0);
        }

        @DoNotInline
        static void b(View r0, CharSequence r1) {
            r2.a(r0, r1);
        }
    }

    @RequiresApi
    private static final class t {
        @Nullable
        @DoNotInline
        public static String[] a(@NonNull View r0) {
            return u2.a(r0);
        }

        @Nullable
        @DoNotInline
        public static ContentInfoCompat b(@NonNull View r1, @NonNull ContentInfoCompat r2) {
            ContentInfo r0 = r2.f();
            ContentInfo r3 = t2.a(r1, r0);
            if (r3 != null) goto L6;
            return null;
        L6:
            if (r3 != r0) goto L9;
            return r2;
        L9:
            return ContentInfoCompat.g(r3);
        }

        @DoNotInline
        public static void c(@NonNull View r1, @Nullable String[] r2, @Nullable v0 r3) {
            if (r3 != null) goto L4;
            v2.a(r1, r2, null);
            return;
        L4:
            v2.a(r1, r2, new u(r3));
        }
    }

    @RequiresApi
    private static final class u implements OnReceiveContentListener {

        @NonNull
        private final v0 a;

        u(@NonNull v0 r1) {
            this.a = r1;
        }

        @Nullable
        public ContentInfo onReceiveContent(@NonNull View r3, @NonNull ContentInfo r4) {
            ContentInfoCompat r0 = ContentInfoCompat.g(r4);
            ContentInfoCompat r5 = this.a.a(r3, r0);
            if (r5 != null) goto L6;
            return null;
        L6:
            if (r5 != r0) goto L9;
            return r4;
        L9:
            return r5.f();
        }
    }

    public interface v {
        boolean onUnhandledKeyEvent(@NonNull View r1, @NonNull KeyEvent r2);
    }

    static class w {
        private static final ArrayList<WeakReference<View>> d = null;

        @Nullable
        private WeakHashMap<View, Boolean> a;
        private SparseArray<WeakReference<View>> b;
        private WeakReference<KeyEvent> c;

        static {
            d = new ArrayList();
        }

        w() {
        }

        static w a(View r2) {
            w r1 = (w) r2.getTag(R.id.tag_unhandled_key_event_manager);
            if (r1 != null) goto L6;
            w r3 = new w();
            r2.setTag(R.id.tag_unhandled_key_event_manager, r3);
            return r3;
        L6:
            return r1;
        }

        @Nullable
        private View c(View r5, KeyEvent r6) {
            WeakHashMap<View, Boolean> r0 = this.a;
            if (r0 != null) goto L5;
        L18:
            return null;
        L5:
            if (r0.containsKey(r5) == false) goto L18;
            if ((r5 instanceof ViewGroup) == false) goto L16;
            ViewGroup r1 = (ViewGroup) r5;
            int r2 = r1.getChildCount() - 1;
        L10:
            if (r2 < 0) goto L16;
            View r3 = c(r1.getChildAt(r2), r6);
            if (r3 != null) goto L13;
            r2 = r2 - 1;
            goto L10
        L13:
            return r3;
        L16:
            if (e(r5, r6) == false) goto L18;
            return r5;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.b != null) goto L6;
            this.b = new SparseArray();
        L6:
            return this.b;
        }

        private boolean e(@NonNull View r5, @NonNull KeyEvent r6) {
            ArrayList r0 = (ArrayList) r5.getTag(R.id.tag_unhandled_key_listeners);
            if (r0 == null) goto L10;
            int r1 = r0.size() - 1;
        L5:
            if (r1 < 0) goto L14;
            if (((v) r0.get(r1)).onUnhandledKeyEvent(r5, r6) == true) goto L8;
            r1 = r1 - 1;
            goto L5
        L8:
            return true;
        L14:
            return false;
        L10:
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> r0 = this.a;
            if (r0 == null) goto L5;
            r0.clear();
        L5:
            ArrayList<WeakReference<View>> r1 = d;
            if (r1.isEmpty() == false) goto L8;
            return;
        L8:
            monitor-enter(r1);
        L24:
            th = move-exception;
            throw th;
        L10:
            if (this.a != null) goto L12;
            this.a = new WeakHashMap();     // Catch: Throwable -> L24
        L12:
            int r2 = r1.size() - 1;     // Catch: Throwable -> L24
        L13:
            if (r2 < 0) goto L22;
            ArrayList<WeakReference<View>> r3 = d;     // Catch: Throwable -> L24
            View r4 = r3.get(r2).get();     // Catch: Throwable -> L24
            if (r4 != null) goto L17;
            r3.remove(r2);     // Catch: Throwable -> L24
        L21:
            r2 = r2 - 1;     // Catch: Throwable -> L24
            goto L13
        L17:
            this.a.put(r4, Boolean.TRUE);     // Catch: Throwable -> L24
            ViewParent r5 = r4.getParent();     // Catch: Throwable -> L24
        L19:
            if ((r5 instanceof View) == false) goto L21;
            this.a.put((View) r5, Boolean.TRUE);     // Catch: Throwable -> L24
            r5 = r5.getParent();     // Catch: Throwable -> L24
            goto L19
        L22:
            monitor-exit(r1);     // Catch: Throwable -> L24
        }

        boolean b(View r3, KeyEvent r4) {
            if (r4.getAction() != 0) goto L5;
            g();
        L5:
            View r5 = c(r3, r4);
            if (r4.getAction() != 0) goto L12;
            int r6 = r4.getKeyCode();
            if (r5 == null) goto L12;
            if (KeyEvent.isModifierKey(r6) == true) goto L12;
            d().put(r6, new WeakReference(r5));
        L12:
            if (r5 == null) goto L14;
            return true;
        L14:
            return false;
        }

        boolean f(KeyEvent r6) {
            WeakReference<KeyEvent> r0 = this.c;
            if (r0 != null) goto L5;
        L7:
            this.c = new WeakReference(r6);
            WeakReference<View> r1 = null;
            SparseArray<WeakReference<View>> r2 = d();
            if (r6.getAction() != 1) goto L12;
            int r3 = r2.indexOfKey(r6.getKeyCode());
            if (r3 < 0) goto L12;
            r1 = r2.valueAt(r3);
            r2.removeAt(r3);
        L12:
            if (r1 != null) goto L14;
            r1 = r2.get(r6.getKeyCode());
        L14:
            if (r1 == null) goto L21;
            View r4 = r1.get();
            if (r4 != null) goto L18;
        L20:
            return true;
        L18:
            if (ViewCompat.a0(r4) == false) goto L20;
            e(r4, r6);
            goto L20
        L21:
            return false;
        L5:
            if (r0.get() != r6) goto L7;
            return false;
        }
    }

    static {
        a = new AtomicInteger(1);
        b = null;
        d = false;
        f = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        g = new e1();
        h = new e();
    }

    public static float A(@NonNull View r0) {
        return m.i(r0);
    }

    @UiThread
    public static void A0(@NonNull View r1, @Nullable CharSequence r2) {
        l0().g(r1, r2);
        if (r2 == null) goto L5;
        h.a(r1);
        return;
    L5:
        h.d(r1);
    }

    private static Rect B() {
        if (e != null) goto L5;
        e = new ThreadLocal();
    L5:
        Rect r0 = e.get();
        if (r0 != null) goto L8;
        r0 = new Rect();
        e.set(r0);
    L8:
        r0.setEmpty();
        return r0;
    }

    @Deprecated
    public static void B0(View r0, @FloatRange float r1) {
        r0.setAlpha(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static w0 C(@NonNull View r1) {
        if ((r1 instanceof w0) == false) goto L7;
        return (w0) r1;
    L7:
        return g;
    }

    public static void C0(@NonNull View r0, @Nullable Drawable r1) {
        h.q(r0, r1);
    }

    public static boolean D(@NonNull View r0) {
        return h.b(r0);
    }

    public static void D0(@NonNull View r1, @Nullable ColorStateList r2) {
        int r0 = Build.VERSION.SDK_INT;
        m.q(r1, r2);
        if (r0 != 21) goto L18;
        Drawable r3 = r1.getBackground();
        if (m.g(r1) == null) goto L7;
    L10:
        boolean r4 = true;
    L11:
        if (r3 == null) goto L19;
        if (r4 == true) goto L14;
        return;
    L14:
        if (r3.isStateful() == false) goto L16;
        r3.setState(r1.getDrawableState());
    L16:
        h.q(r1, r3);
        return;
    L19:
        return;
    L7:
        if (m.h(r1) != null) goto L10;
        r4 = false;
        goto L11
    }

    public static int E(@NonNull View r0) {
        return h.c(r0);
    }

    public static void E0(@NonNull View r1, @Nullable PorterDuff.Mode r2) {
        int r0 = Build.VERSION.SDK_INT;
        m.r(r1, r2);
        if (r0 != 21) goto L18;
        Drawable r3 = r1.getBackground();
        if (m.g(r1) == null) goto L7;
    L10:
        boolean r4 = true;
    L11:
        if (r3 == null) goto L19;
        if (r4 == true) goto L14;
        return;
    L14:
        if (r3.isStateful() == false) goto L16;
        r3.setState(r1.getDrawableState());
    L16:
        h.q(r1, r3);
        return;
    L19:
        return;
    L7:
        if (m.h(r1) != null) goto L10;
        r4 = false;
        goto L11
    }

    @SuppressLint({"InlinedApi"})
    public static int F(@NonNull View r2) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return 0;
    L5:
        return p.b(r2);
    }

    public static void F0(@NonNull View r0, @Nullable Rect r1) {
        j.c(r0, r1);
    }

    public static int G(@NonNull View r0) {
        return i.d(r0);
    }

    public static void G0(@NonNull View r0, float r1) {
        m.s(r0, r1);
    }

    public static int H(@NonNull View r0) {
        return h.d(r0);
    }

    @Deprecated
    public static void H0(View r0, boolean r1) {
        r0.setFitsSystemWindows(r1);
    }

    public static int I(@NonNull View r0) {
        return h.e(r0);
    }

    public static void I0(@NonNull View r0, boolean r1) {
        h.r(r0, r1);
    }

    @Nullable
    public static String[] J(@NonNull View r2) {
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return t.a(r2);
    L7:
        return (String[]) r2.getTag(R.id.tag_on_receive_content_mime_types);
    }

    @UiThread
    public static void J0(@NonNull View r0, int r1) {
        h.s(r0, r1);
    }

    @Deprecated
    public static int K(View r0) {
        return r0.getOverScrollMode();
    }

    public static void K0(@NonNull View r2, int r3) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        p.l(r2, r3);
        return;
    }

    @Px
    public static int L(@NonNull View r0) {
        return i.e(r0);
    }

    public static void L0(@NonNull View r0, @Nullable Paint r1) {
        i.i(r0, r1);
    }

    @Px
    public static int M(@NonNull View r0) {
        return i.f(r0);
    }

    public static void M0(@NonNull View r0, @Nullable u0 r1) {
        m.u(r0, r1);
    }

    @Nullable
    public static ViewParent N(@NonNull View r0) {
        return h.f(r0);
    }

    public static void N0(@NonNull View r0, @Px int r1, @Px int r2, @Px int r3, @Px int r4) {
        i.k(r0, r1, r2, r3, r4);
    }

    @Nullable
    public static WindowInsetsCompat O(@NonNull View r2) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return n.a(r2);
    L7:
        return m.j(r2);
    }

    @Deprecated
    public static void O0(View r0, float r1) {
        r0.setPivotX(r1);
    }

    @Nullable
    @UiThread
    public static CharSequence P(@NonNull View r1) {
        return f1().f(r1);
    }

    @Deprecated
    public static void P0(View r0, float r1) {
        r0.setPivotY(r1);
    }

    @Nullable
    public static String Q(@NonNull View r0) {
        return m.k(r0);
    }

    public static void Q0(@NonNull View r2, @Nullable b1 r3) {
        if (Build.VERSION.SDK_INT < 24) goto L9;
        if (r3 == null) goto L6;
        Object r4 = r3.a();
    L7:
        o.d(r2, (PointerIcon) r4);
        return;
    L6:
        r4 = null;
        goto L7
    }

    @Deprecated
    public static float R(View r0) {
        return r0.getTranslationX();
    }

    @Deprecated
    public static void R0(View r0, float r1) {
        r0.setRotation(r1);
    }

    @Deprecated
    public static float S(View r0) {
        return r0.getTranslationY();
    }

    @Deprecated
    public static void S0(View r0, float r1) {
        r0.setRotationX(r1);
    }

    public static float T(@NonNull View r0) {
        return m.l(r0);
    }

    @Deprecated
    public static void T0(View r0, float r1) {
        r0.setRotationY(r1);
    }

    @Deprecated
    public static int U(@NonNull View r0) {
        return h.g(r0);
    }

    @Deprecated
    public static void U0(View r0, float r1) {
        r0.setScaleX(r1);
    }

    public static float V(@NonNull View r0) {
        return m.m(r0);
    }

    @Deprecated
    public static void V0(View r0, float r1) {
        r0.setScaleY(r1);
    }

    public static boolean W(@NonNull View r0) {
        return g.a(r0);
    }

    @UiThread
    public static void W0(@NonNull View r1, boolean r2) {
        w0().g(r1, Boolean.valueOf(r2));
    }

    public static boolean X(@NonNull View r0) {
        return h.h(r0);
    }

    public static void X0(@NonNull View r2, int r3, int r4) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        n.d(r2, r3, r4);
        return;
    }

    public static boolean Y(@NonNull View r0) {
        return h.i(r0);
    }

    @UiThread
    public static void Y0(@NonNull View r1, @Nullable CharSequence r2) {
        f1().g(r1, r2);
    }

    @UiThread
    public static boolean Z(@NonNull View r1) {
        Boolean r2 = b().f(r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.booleanValue() == false) goto L7;
        return true;
    }

    public static void Z0(@NonNull View r0, @Nullable String r1) {
        m.v(r0, r1);
    }

    public static /* synthetic */ ContentInfoCompat a(ContentInfoCompat r0) {
        return f0(r0);
    }

    public static boolean a0(@NonNull View r0) {
        return k.b(r0);
    }

    @Deprecated
    public static void a1(View r0, float r1) {
        r0.setTranslationX(r1);
    }

    private static f<Boolean> b() {
        return new d(R.id.tag_accessibility_heading, Boolean.class, 28);
    }

    public static boolean b0(@NonNull View r0) {
        return k.c(r0);
    }

    @Deprecated
    public static void b1(View r0, float r1) {
        r0.setTranslationY(r1);
    }

    public static int c(@NonNull View r2, @NonNull CharSequence r3, @NonNull androidx.core.view.accessibility.m r4) {
        int r0 = v(r2, r3);
        if (r0 == (-1)) goto L5;
        d(r2, new androidx.core.view.accessibility.j.a(r0, r3, r4));
    L5:
        return r0;
    }

    public static boolean c0(@NonNull View r0) {
        return m.p(r0);
    }

    public static void c1(@NonNull View r0, float r1) {
        m.w(r0, r1);
    }

    private static void d(@NonNull View r1, @NonNull androidx.core.view.accessibility.j.a r2) {
        m(r1);
        s0(r2.b(), r1);
        t(r1).add(r2);
        g0(r1, 0);
    }

    public static boolean d0(@NonNull View r0) {
        return i.g(r0);
    }

    private static void d1(View r3) {
        if (E(r3) != 0) goto L5;
        J0(r3, 1);
    L5:
        ViewParent r0 = r3.getParent();
    L7:
        if ((r0 instanceof View) == false) goto L15;
        if (E((View) r0) == 4) goto L10;
        r0 = r0.getParent();
        goto L7
    L10:
        J0(r3, 2);
        return;
    }

    @NonNull
    public static e3 e(@NonNull View r2) {
        if (b != null) goto L5;
        b = new WeakHashMap();
    L5:
        e3 r0 = b.get(r2);
        if (r0 != null) goto L9;
        e3 r1 = new e3(r2);
        b.put(r2, r1);
        return r1;
    L9:
        return r0;
    }

    @UiThread
    public static boolean e0(@NonNull View r1) {
        Boolean r2 = w0().f(r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.booleanValue() == false) goto L7;
        return true;
    }

    public static void e1(@NonNull View r0, float r1) {
        m.x(r0, r1);
    }

    @Deprecated
    public static boolean f(View r0, int r1) {
        return r0.canScrollVertically(r1);
    }

    private static /* synthetic */ ContentInfoCompat f0(ContentInfoCompat r0) {
        return r0;
    }

    private static f<CharSequence> f1() {
        return new c(R.id.tag_state_description, CharSequence.class, 64, 30);
    }

    private static void g(View r0, int r1) {
        r0.offsetLeftAndRight(r1);
        if (r0.getVisibility() != 0) goto L8;
        h1(r0);
        Object r2 = r0.getParent();
        if ((r2 instanceof View) == false) goto L9;
        h1((View) r2);
        return;
    L9:
        return;
    }

    @RequiresApi
    static void g0(View r4, int r5) {
        AccessibilityManager r0 = (AccessibilityManager) r4.getContext().getSystemService("accessibility");
        if (r0.isEnabled() == true) goto L6;
        return;
    L6:
        if (s(r4) != null) goto L8;
    L12:
        boolean r1 = false;
    L13:
        int r3 = 32;
        if (r(r4) != 0) goto L26;
        if (r1 == true) goto L26;
        if (r5 != 32) goto L20;
        AccessibilityEvent r2 = AccessibilityEvent.obtain();
        r4.onInitializeAccessibilityEvent(r2);
        r2.setEventType(32);
        k.g(r2, r5);
        r2.setSource(r4);
        r4.onPopulateAccessibilityEvent(r2);
        r2.getText().add(s(r4));
        r0.sendAccessibilityEvent(r2);
        return;
    L20:
        if (r4.getParent() != null) goto L35;
        return;
    L35:
        k.e(r4.getParent(), r4, r4, r5);     // Catch: AbstractMethodError -> L24
        return;
    L24:
        e = move-exception;
        Log.e("ViewCompat", r4.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e);
        return;
    L26:
        AccessibilityEvent r6 = AccessibilityEvent.obtain();
        if (r1 == true) goto L30;
        r3 = 2048;
    L30:
        r6.setEventType(r3);
        k.g(r6, r5);
        if (r1 == false) goto L33;
        r6.getText().add(s(r4));
        d1(r4);
    L33:
        r4.sendAccessibilityEventUnchecked(r6);
        return;
    L8:
        if (r4.isShown() == false) goto L12;
        if (r4.getWindowVisibility() != 0) goto L12;
        r1 = true;
        goto L13
    }

    public static void g1(@NonNull View r0) {
        m.z(r0);
    }

    private static void h(View r0, int r1) {
        r0.offsetTopAndBottom(r1);
        if (r0.getVisibility() != 0) goto L8;
        h1(r0);
        Object r2 = r0.getParent();
        if ((r2 instanceof View) == false) goto L9;
        h1((View) r2);
        return;
    L9:
        return;
    }

    public static void h0(@NonNull View r6, int r7) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        r6.offsetLeftAndRight(r7);
        return;
    L5:
        Rect r0 = B();
        boolean r1 = false;
        Object r2 = r6.getParent();
        if ((r2 instanceof View) == false) goto L8;
        View r3 = (View) r2;
        r0.set(r3.getLeft(), r3.getTop(), r3.getRight(), r3.getBottom());
        r1 = !r0.intersects(r6.getLeft(), r6.getTop(), r6.getRight(), r6.getBottom());
    L8:
        g(r6, r7);
        if (r1 == true) goto L11;
        return;
    L11:
        if (r0.intersect(r6.getLeft(), r6.getTop(), r6.getRight(), r6.getBottom()) == false) goto L16;
        ((View) r2).invalidate(r0);
        return;
    }

    private static void h1(View r2) {
        float r0 = r2.getTranslationY();
        r2.setTranslationY(1.0f + r0);
        r2.setTranslationY(r0);
    }

    @NonNull
    public static WindowInsetsCompat i(@NonNull View r0, @NonNull WindowInsetsCompat r1, @NonNull Rect r2) {
        return m.b(r0, r1, r2);
    }

    public static void i0(@NonNull View r6, int r7) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        r6.offsetTopAndBottom(r7);
        return;
    L5:
        Rect r0 = B();
        boolean r1 = false;
        Object r2 = r6.getParent();
        if ((r2 instanceof View) == false) goto L8;
        View r3 = (View) r2;
        r0.set(r3.getLeft(), r3.getTop(), r3.getRight(), r3.getBottom());
        r1 = !r0.intersects(r6.getLeft(), r6.getTop(), r6.getRight(), r6.getBottom());
    L8:
        h(r6, r7);
        if (r1 == true) goto L11;
        return;
    L11:
        if (r0.intersect(r6.getLeft(), r6.getTop(), r6.getRight(), r6.getBottom()) == false) goto L16;
        ((View) r2).invalidate(r0);
        return;
    }

    @NonNull
    public static WindowInsetsCompat j(@NonNull View r2, @NonNull WindowInsetsCompat r3) {
        WindowInsets r0 = r3.v();
        if (r0 == null) goto L8;
        WindowInsets r1 = l.a(r2, r0);
        if (r1.equals(r0) == true) goto L8;
        return WindowInsetsCompat.x(r1, r2);
    L8:
        return r3;
    }

    @NonNull
    public static WindowInsetsCompat j0(@NonNull View r2, @NonNull WindowInsetsCompat r3) {
        WindowInsets r0 = r3.v();
        if (r0 == null) goto L8;
        WindowInsets r1 = l.b(r2, r0);
        if (r1.equals(r0) == true) goto L8;
        return WindowInsetsCompat.x(r1, r2);
    L8:
        return r3;
    }

    @UiThread
    static boolean k(View r2, KeyEvent r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return false;
    L7:
        return w.a(r2).b(r2, r3);
    }

    public static void k0(@NonNull View r0, @NonNull androidx.core.view.accessibility.j r1) {
        r0.onInitializeAccessibilityNodeInfo(r1.I0());
    }

    @UiThread
    static boolean l(View r2, KeyEvent r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return false;
    L7:
        return w.a(r2).f(r3);
    }

    private static f<CharSequence> l0() {
        return new b(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    static void m(@NonNull View r1) {
        androidx.core.view.a r0 = o(r1);
        if (r0 != null) goto L5;
        r0 = new androidx.core.view.a();
    L5:
        x0(r1, r0);
    }

    public static boolean m0(@NonNull View r0, int r1, @Nullable Bundle r2) {
        return h.j(r0, r1, r2);
    }

    public static int n() {
        return i.a();
    }

    @Nullable
    public static ContentInfoCompat n0(@NonNull View r2, @NonNull ContentInfoCompat r3) {
        Log.isLoggable("ViewCompat", 3);
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        v0 r0 = (v0) r2.getTag(R.id.tag_on_receive_content_listener);
        if (r0 == null) goto L14;
        ContentInfoCompat r4 = r0.a(r2, r3);
        if (r4 != null) goto L12;
        return null;
    L12:
        return C(r2).onReceiveContent(r4);
    L14:
        return C(r2).onReceiveContent(r3);
    L5:
        return t.b(r2, r3);
    }

    @Nullable
    public static androidx.core.view.a o(@NonNull View r1) {
        View.AccessibilityDelegate r2 = p(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        if ((r2 instanceof androidx.core.view.a.C0049a) == false) goto L11;
        return ((androidx.core.view.a.C0049a) r2).a;
    L11:
        return new androidx.core.view.a(r2);
    }

    public static void o0(@NonNull View r0) {
        h.k(r0);
    }

    @Nullable
    private static View.AccessibilityDelegate p(@NonNull View r2) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return r.a(r2);
    L7:
        return q(r2);
    }

    public static void p0(@NonNull View r0, @NonNull Runnable r1) {
        h.m(r0, r1);
    }

    @Nullable
    private static View.AccessibilityDelegate q(@NonNull View r4) {
        if (d == false) goto L6;
        return null;
    L6:
        if (c != null) goto L20;
        Field r0 = View.class.getDeclaredField("mAccessibilityDelegate");     // Catch: Throwable -> L9
        c = r0;     // Catch: Throwable -> L9
        r0.setAccessible(true);     // Catch: Throwable -> L9
    L9:
        d = true;
        return null;
    L20:
        Object r5 = c.get(r4);     // Catch: Throwable -> L16
        if ((r5 instanceof View.AccessibilityDelegate) == false) goto L15;
        return (View.AccessibilityDelegate) r5;
    L15:
        return null;
    L16:
        d = true;
        return null;
    }

    @SuppressLint({"LambdaLast"})
    public static void q0(@NonNull View r0, @NonNull Runnable r1, long r2) {
        h.n(r0, r1, r2);
    }

    public static int r(@NonNull View r0) {
        return k.a(r0);
    }

    public static void r0(@NonNull View r0, int r1) {
        s0(r1, r0);
        g0(r0, 0);
    }

    @Nullable
    @UiThread
    public static CharSequence s(@NonNull View r1) {
        return l0().f(r1);
    }

    private static void s0(int r2, View r3) {
        List<androidx.core.view.accessibility.j.a> r4 = t(r3);
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L12;
        if (r4.get(r0).b() == r2) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        r4.remove(r0);
        return;
    }

    private static List<androidx.core.view.accessibility.j.a> t(View r2) {
        ArrayList r1 = (ArrayList) r2.getTag(R.id.tag_accessibility_actions);
        if (r1 != null) goto L6;
        ArrayList r3 = new ArrayList();
        r2.setTag(R.id.tag_accessibility_actions, r3);
        return r3;
    L6:
        return r1;
    }

    public static void t0(@NonNull View r0, @NonNull androidx.core.view.accessibility.j.a r1, @Nullable CharSequence r2, @Nullable androidx.core.view.accessibility.m r3) {
        if (r3 != null) goto L5;
        if (r2 != null) goto L5;
        r0(r0, r1.b());
        return;
    L5:
        d(r0, r1.a(r2, r3));
    }

    @Deprecated
    public static float u(View r0) {
        return r0.getAlpha();
    }

    public static void u0(@NonNull View r0) {
        l.c(r0);
    }

    private static int v(View r8, @NonNull CharSequence r9) {
        List<androidx.core.view.accessibility.j.a> r10 = t(r8);
        int r1 = 0;
    L4:
        if (r1 >= r10.size()) goto L10;
        if (TextUtils.equals(r9, r10.get(r1).c()) == true) goto L8;
        r1 = r1 + 1;
        goto L4
    L8:
        return r10.get(r1).b();
    L10:
        int r2 = 0;
        int r3 = -1;
    L11:
        int[] r4 = f;
        if (r2 >= r4.length) goto L25;
        if (r3 != (-1)) goto L25;
        int r5 = r4[r2];
        int r6 = 0;
        boolean r7 = true;
    L16:
        if (r6 >= r10.size()) goto L22;
        if (r10.get(r6).b() == r5) goto L20;
        boolean r11 = true;
    L21:
        r7 = r7 & r11;
        r6 = r6 + 1;
        goto L16
    L20:
        r11 = false;
        goto L21
    L22:
        if (r7 == false) goto L24;
        r3 = r5;
    L24:
        r2 = r2 + 1;
    L25:
        return r3;
    }

    public static void v0(@NonNull View r2, @NonNull @SuppressLint({"ContextFirst"}) Context r3, @NonNull int[] r4, @Nullable AttributeSet r5, @NonNull TypedArray r6, int r7, int r8) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        r.c(r2, r3, r4, r5, r6, r7, r8);
        return;
    }

    @Nullable
    public static ColorStateList w(@NonNull View r0) {
        return m.g(r0);
    }

    private static f<Boolean> w0() {
        return new a(R.id.tag_screen_reader_focusable, Boolean.class, 28);
    }

    @Nullable
    public static PorterDuff.Mode x(@NonNull View r0) {
        return m.h(r0);
    }

    public static void x0(@NonNull View r1, @Nullable androidx.core.view.a r2) {
        if (r2 == null) goto L4;
    L6:
        if (r2 != null) goto L8;
        View.AccessibilityDelegate r3 = null;
    L9:
        r1.setAccessibilityDelegate(r3);
        return;
    L8:
        r3 = r2.getBridge();
        goto L9
    L4:
        if ((p(r1) instanceof androidx.core.view.a.C0049a) == false) goto L6;
        r2 = new androidx.core.view.a();
        goto L6
    }

    @Nullable
    public static Rect y(@NonNull View r0) {
        return j.a(r0);
    }

    @UiThread
    public static void y0(@NonNull View r1, boolean r2) {
        b().g(r1, Boolean.valueOf(r2));
    }

    @Nullable
    public static Display z(@NonNull View r0) {
        return i.b(r0);
    }

    public static void z0(@NonNull View r0, int r1) {
        k.f(r0, r1);
    }
}
