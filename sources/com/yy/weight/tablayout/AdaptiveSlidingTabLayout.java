package com.yy.weight.tablayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AdaptiveSlidingTabLayout extends HorizontalScrollView {
    private int a;

    @Nullable
    private a b;
    public ViewPager c;
    private LinearLayout d;

    @Nullable
    private b f;

    @Nullable
    private c g;

    @NotNull
    private ViewPager.OnPageChangeListener h;

    public interface a {

        /* JADX INFO: renamed from: com.yy.weight.tablayout.AdaptiveSlidingTabLayout$a$a, reason: collision with other inner class name */
        public static final class C2728a {
            public static void a(@NotNull a r0, int r1) {
            }

            public static void b(@NotNull a r0, int r1, int r2) {
            }

            public static void c(@NotNull a r0, @NotNull String r1) {
                Intrinsics.checkNotNullParameter(r1, "countryCode");
            }
        }

        void a(int r1, int r2);

        void b(int r1);

        @NotNull
        View c(@NotNull ViewGroup r1, int r2);

        void s0(@NotNull String r1);
    }

    public interface b {
        void a(int r1);
    }

    public interface c {
        void b(int r1);

        void c(int r1);
    }

    public static final class d extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ AdaptiveSlidingTabLayout a;

        d(AdaptiveSlidingTabLayout r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            super.onPageSelected(r3);
            if (r3 != this.a.getCurTabIdx()) goto L5;
            return;
        L5:
            int r0 = this.a.getCurTabIdx();
            this.a.setCurTabIdx(r3);
            a r1 = this.a.getAdapter();
            if (r1 == null) goto L8;
            r1.b(r3);
        L8:
            a r2 = this.a.getAdapter();
            if (r2 == null) goto L11;
            r2.a(r3, r0);
        L11:
            this.a.d(r3);
            b r4 = AdaptiveSlidingTabLayout.c(this.a);
            if (r4 == null) goto L15;
            r4.a(r3);
            return;
        }
    }

    public AdaptiveSlidingTabLayout(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = -1;
        this.h = new d(this);
        e(r3, null, 0, 0);
    }

    public AdaptiveSlidingTabLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.a = -1;
        this.h = new d(this);
        e(r2, r3, 0, 0);
    }

    public AdaptiveSlidingTabLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = -1;
        this.h = new d(this);
        e(r2, r3, r4, 0);
    }

    public static /* synthetic */ void a(AdaptiveSlidingTabLayout r0, int r1, View r2) {
        h(r0, r1, r2);
    }

    public static /* synthetic */ void b(AdaptiveSlidingTabLayout r0, int r1, View r2) {
        j(r0, r1, r2);
    }

    public static final /* synthetic */ b c(AdaptiveSlidingTabLayout r0) {
        return r0.f;
    }

    private final void e(Context r1, AttributeSet r2, int r3, int r4) {
        setHorizontalScrollBarEnabled(false);
        YYLinearLayout r5 = new YYLinearLayout(r1);
        r5.setOrientation(0);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -1);
        r6.gravity = 8388627;
        r5.setLayoutParams(r6);
        this.d = r5;
        addView(r5);
    }

    public static /* synthetic */ void g(AdaptiveSlidingTabLayout r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.f(r1);
    }

    private static final void h(AdaptiveSlidingTabLayout r0, int r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r3 = r0.g;
        if (r3 == null) goto L6;
        r3.c(r1);
    L6:
        if (r0.a != r1) goto L10;
        c r4 = r0.g;
        if (r4 == null) goto L10;
        r4.b(r1);
    L10:
        r0.getViewPager().setCurrentItem(r1);
    }

    private static final void j(AdaptiveSlidingTabLayout r0, int r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r3 = r0.g;
        if (r3 == null) goto L6;
        r3.c(r1);
    L6:
        if (r0.a != r1) goto L10;
        c r4 = r0.g;
        if (r4 == null) goto L10;
        r4.b(r1);
    L10:
        r0.getViewPager().setCurrentItem(r1);
    }

    public final void d(int r5) {
        int r0 = getWidth();
        LinearLayout r1 = this.d;
        if (r1 != null) goto L5;
        Intrinsics.x("mTabsContainer");
        r1 = null;
    L5:
        View r6 = r1.getChildAt(r5);
        if (r6 != null) goto L8;
        return;
    L8:
        if ((r6.getLeft() + getPaddingStart()) >= getScrollX()) goto L11;
        smoothScrollBy(((r6.getLeft() + getPaddingStart()) - getScrollX()) - r6.getWidth(), 0);
        return;
    L11:
        if ((r6.getRight() + getPaddingEnd()) <= (getScrollX() + r0)) goto L16;
        smoothScrollBy((((r6.getRight() + getPaddingEnd()) - getScrollX()) - r0) + r6.getWidth(), 0);
        return;
    }

    public final void f(boolean r9) {
        if (getViewPager().getAdapter() != null) goto L5;
        return;
    L5:
        if (this.b == null) goto L43;
        LinearLayout r0 = this.d;
        LinearLayout r1 = null;
        if (r0 != null) goto L10;
        Intrinsics.x("mTabsContainer");
        r0 = null;
    L10:
        int r2 = r0.getChildCount();
        PagerAdapter r3 = getViewPager().getAdapter();
        Intrinsics.e(r3);
        int r4 = r3.getCount();
        final int r5 = 0;
    L11:
        if (r5 >= r4) goto L29;
        a r6 = this.b;
        Intrinsics.e(r6);
        LinearLayout r7 = this.d;
        if (r7 != null) goto L15;
        Intrinsics.x("mTabsContainer");
        r7 = null;
    L15:
        View r8 = r6.c(r7, r5);
        LinearLayout r10 = this.d;
        if (r10 != null) goto L18;
        Intrinsics.x("mTabsContainer");
        r10 = null;
    L18:
        View r11 = r10.getChildAt(r5);
        if (Intrinsics.c(r11, r8) == true) goto L28;
        LinearLayout r12 = this.d;
        if (r12 != null) goto L24;
        Intrinsics.x("mTabsContainer");
        r12 = null;
    L24:
        r12.removeView(r11);
        LinearLayout r13 = this.d;
        if (r13 != null) goto L27;
        Intrinsics.x("mTabsContainer");
        r13 = null;
    L27:
        r13.addView(r8, r5);
        r8.setOnClickListener(new com.yy.weight.tablayout.a(this, r5));
    L28:
        r5 = r5 + 1;
        goto L11
    L29:
        if (r2 <= r4) goto L35;
        LinearLayout r14 = this.d;
        if (r14 != null) goto L33;
        Intrinsics.x("mTabsContainer");
    L34:
        r1.removeViews(r4, r2 - r4);
        goto L35
    L33:
        r1 = r14;
    L35:
        if (r9 == false) goto L42;
        a r15 = this.b;
        Intrinsics.e(r15);
        r15.b(getViewPager().getCurrentItem());
        a r16 = this.b;
        Intrinsics.e(r16);
        r16.a(getViewPager().getCurrentItem(), this.a);
        return;
    L42:
        return;
    }

    @Nullable
    public final a getAdapter() {
        return this.b;
    }

    public final int getCurTabIdx() {
        return this.a;
    }

    @NotNull
    public final ViewPager getViewPager() {
        ViewPager r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("viewPager");
        return null;
    }

    public final void i(int r2, boolean r3) {
        getViewPager().setCurrentItem(r2, r3);
        this.a = r2;
    }

    public final void setAdapter(@Nullable a r1) {
        this.b = r1;
    }

    public final void setCurTabIdx(int r1) {
        this.a = r1;
    }

    public final void setCurrentTab(int r2) {
        getViewPager().setCurrentItem(r2);
        this.a = r2;
    }

    public final void setTabAdapter(@NotNull a r7) {
        Intrinsics.checkNotNullParameter(r7, "adapter");
        if (getViewPager().getAdapter() != null) goto L5;
        return;
    L5:
        LinearLayout r0 = this.d;
        if (r0 != null) goto L8;
        Intrinsics.x("mTabsContainer");
        r0 = null;
    L8:
        r0.removeAllViews();
        this.b = r7;
        final int r1 = 0;
        PagerAdapter r3 = getViewPager().getAdapter();
        Intrinsics.e(r3);
        int r4 = r3.getCount();
    L9:
        if (r1 >= r4) goto L17;
        LinearLayout r5 = this.d;
        if (r5 != null) goto L13;
        Intrinsics.x("mTabsContainer");
        r5 = null;
    L13:
        View r6 = r7.c(r5, r1);
        r6.setOnClickListener(new com.yy.weight.tablayout.b(this, r1));
        LinearLayout r8 = this.d;
        if (r8 != null) goto L16;
        Intrinsics.x("mTabsContainer");
        r8 = null;
    L16:
        r8.addView(r6);
        r1 = r1 + 1;
        goto L9
    L17:
        r7.b(getViewPager().getCurrentItem());
        r7.a(getViewPager().getCurrentItem(), -1);
    }

    public final void setTabChangeListener(@Nullable b r1) {
        this.f = r1;
    }

    public final void setTabClickListener(@Nullable c r1) {
        this.g = r1;
    }

    public final void setViewPager(@NotNull ViewPager r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void setupViewPager(@NotNull ViewPager r3) {
        Intrinsics.checkNotNullParameter(r3, "viewPager");
        setViewPager(r3);
        getViewPager().addOnPageChangeListener(this.h);
        PagerAdapter r0 = r3.getAdapter();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getCount() <= 0) goto L7;
        int r4 = r3.getCurrentItem();
    L8:
        this.a = r4;
        return;
    L7:
        r4 = -1;
        goto L8
    }
}
