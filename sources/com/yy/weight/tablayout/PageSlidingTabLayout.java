package com.yy.weight.tablayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PageSlidingTabLayout extends HorizontalScrollView {

    @Nullable
    private LinearLayout a;

    @Nullable
    private LinearLayout.LayoutParams b;

    @Nullable
    private d c;

    @Nullable
    private d d;

    @Nullable
    private a f;

    @Nullable
    private ViewPager g;

    @NotNull
    private List<c> h;

    @NotNull
    private final b i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private float q;

    public interface a {
        void a(int r1);
    }

    private final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ PageSlidingTabLayout a;

        public b(PageSlidingTabLayout r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r3) {
            if (r3 != 0) goto L9;
            PageSlidingTabLayout r4 = this.a;
            ViewPager r0 = r4.getMViewPager();
            if (r0 == null) goto L6;
            int r1 = r0.getCurrentItem();
        L7:
            PageSlidingTabLayout.b(r4, r1, 0);
            return;
        L6:
            r1 = 0;
            goto L7
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            this.a.setMScrollPosition(r2);
            this.a.setMPositionOffset(r3);
            PageSlidingTabLayout r5 = this.a;
            LinearLayout r0 = r5.getMTabsContainer();
            if (r0 == null) goto L7;
            View r1 = r0.getChildAt(r2);
            if (r1 == null) goto L7;
            int r6 = r1.getWidth();
        L8:
            PageSlidingTabLayout.b(r5, r2, (int) (r3 * r6));
            this.a.invalidate();
            return;
        L7:
            r6 = 1;
            goto L8
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            this.a.setMCurrentSelectPosition(r2);
            this.a.i();
            this.a.setMLastPosition(r2);
        }
    }

    public static class c {

        @Nullable
        private String a;

        public c() {
            this.a = "";
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        public final void b(@Nullable String r1) {
            this.a = r1;
        }
    }

    public interface d {
        void a(int r1);
    }

    public PageSlidingTabLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.h = new ArrayList();
        this.i = new b(this);
        this.o = 52;
        setFillViewport(true);
        YYLinearLayout r4 = new YYLinearLayout(getContext());
        this.a = r4;
        Intrinsics.e(r4);
        r4.setClipChildren(false);
        LinearLayout r5 = this.a;
        Intrinsics.e(r5);
        r5.setClipToPadding(false);
        LinearLayout r6 = this.a;
        Intrinsics.e(r6);
        r6.setOrientation(0);
        LinearLayout r7 = this.a;
        Intrinsics.e(r7);
        r7.setGravity(16);
        LinearLayout r8 = this.a;
        Intrinsics.e(r8);
        r8.setPadding(0, 0, 0, 0);
        setOverScrollMode(2);
        setHorizontalScrollBarEnabled(false);
        addView(this.a, new LinearLayout.LayoutParams(-1, -1));
    }

    public PageSlidingTabLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.h = new ArrayList();
        this.i = new b(this);
        this.o = 52;
        setFillViewport(true);
        YYLinearLayout r5 = new YYLinearLayout(getContext());
        this.a = r5;
        Intrinsics.e(r5);
        r5.setClipChildren(false);
        LinearLayout r6 = this.a;
        Intrinsics.e(r6);
        r6.setClipToPadding(false);
        LinearLayout r7 = this.a;
        Intrinsics.e(r7);
        r7.setOrientation(0);
        LinearLayout r8 = this.a;
        Intrinsics.e(r8);
        r8.setGravity(16);
        LinearLayout r9 = this.a;
        Intrinsics.e(r9);
        r9.setPadding(0, 0, 0, 0);
        setOverScrollMode(2);
        setHorizontalScrollBarEnabled(false);
        addView(this.a, new LinearLayout.LayoutParams(-1, -1));
    }

    public static /* synthetic */ void a(PageSlidingTabLayout r0, int r1, View r2) {
        d(r0, r1, r2);
    }

    public static final /* synthetic */ void b(PageSlidingTabLayout r0, int r1, int r2) {
        r0.h(r1, r2);
    }

    private final void c(final int r2, boolean r3) {
        View r4 = e(r2, r3);
        r4.setOnClickListener(new f(this, r2));
        LinearLayout r5 = this.a;
        if (r5 == null) goto L6;
        r5.addView(r4, this.b);
        return;
    }

    private static final void d(PageSlidingTabLayout r0, int r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.l != r1) goto L5;
        return;
    L5:
        r0.setCurrentTab(r1);
        d r3 = r0.d;
        if (r3 == null) goto L9;
        r3.a(r1);
        return;
    }

    private final void h(int r5, int r6) {
        if (this.j != 0) goto L5;
        return;
    L5:
        LinearLayout r0 = this.a;
        Intrinsics.e(r0);
        int r1 = r0.getChildAt(r5).getLeft() + r6;
        if (r5 < this.p) goto L8;
        LinearLayout r2 = this.a;
        Intrinsics.e(r2);
        int r3 = r1 - r2.getChildAt(this.p).getLeft();
    L9:
        if (r5 > 0) goto L11;
        if (r6 > 0) goto L11;
    L13:
        if (r3 == this.n) goto L16;
        this.n = r3;
        scrollTo(r3, 0);
        return;
    L16:
        return;
    L11:
        r3 = r3 - this.o;
        goto L13
    L8:
        r3 = 0;
        goto L9
    }

    @NotNull
    public abstract View e(int r1, boolean r2);

    public abstract void f();

    public final void g() {
        f();
    }

    public final int getCurrentItem() {
        return this.k;
    }

    protected final int getMCanStartScrollIndex() {
        return this.p;
    }

    @Nullable
    protected final d getMClickListener() {
        return this.d;
    }

    protected final int getMCurrentSelectPosition() {
        return this.l;
    }

    @NotNull
    protected final List<c> getMDataList() {
        return this.h;
    }

    @Nullable
    protected final LinearLayout.LayoutParams getMDefaultTabLayoutParams() {
        return this.b;
    }

    protected final int getMLastPosition() {
        return this.m;
    }

    protected final int getMLastScrollX() {
        return this.n;
    }

    @Nullable
    protected final d getMListener() {
        return this.c;
    }

    protected final float getMPositionOffset() {
        return this.q;
    }

    @Nullable
    protected final a getMScrollListener() {
        return this.f;
    }

    protected final int getMScrollOffset() {
        return this.o;
    }

    protected final int getMScrollPosition() {
        return this.k;
    }

    protected final int getMTabCount() {
        return this.j;
    }

    @Nullable
    protected final LinearLayout getMTabsContainer() {
        return this.a;
    }

    @Nullable
    protected final ViewPager getMViewPager() {
        return this.g;
    }

    public final int getTabCount() {
        return this.j;
    }

    public abstract void i();

    @Override // android.view.View
    protected void onScrollChanged(int r1, int r2, int r3, int r4) {
        super.onScrollChanged(r1, r2, r3, r4);
        a r5 = this.f;
        if (r5 == null) goto L6;
        Intrinsics.e(r5);
        r5.a(getScrollX());
        return;
    }

    public final void setCurrentTab(int r2) {
        ViewPager r0 = this.g;
        if (r0 == null) goto L8;
        this.k = r2;
        r0.setCurrentItem(r2);
        d r1 = this.c;
        if (r1 == null) goto L9;
        r1.a(r2);
        return;
    L9:
        return;
    }

    public void setData(@Nullable List<c> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if ((!r5.isEmpty()) == false) goto L15;
        this.h = r5;
        LinearLayout r0 = this.a;
        Intrinsics.e(r0);
        r0.removeAllViews();
        this.j = r5.size();
        this.b = new LinearLayout.LayoutParams(-2, -1);
        int r6 = this.j;
        int r2 = 0;
    L6:
        if (r2 >= r6) goto L16;
        if (r2 != 0) goto L9;
        boolean r3 = true;
    L10:
        c(r2, r3);
        r2 = r2 + 1;
        goto L6
    L9:
        r3 = false;
        goto L10
    L16:
        return;
    }

    protected final void setMCanStartScrollIndex(int r1) {
        this.p = r1;
    }

    protected final void setMClickListener(@Nullable d r1) {
        this.d = r1;
    }

    protected final void setMCurrentSelectPosition(int r1) {
        this.l = r1;
    }

    protected final void setMDataList(@NotNull List<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    protected final void setMDefaultTabLayoutParams(@Nullable LinearLayout.LayoutParams r1) {
        this.b = r1;
    }

    protected final void setMLastPosition(int r1) {
        this.m = r1;
    }

    protected final void setMLastScrollX(int r1) {
        this.n = r1;
    }

    protected final void setMListener(@Nullable d r1) {
        this.c = r1;
    }

    protected final void setMPositionOffset(float r1) {
        this.q = r1;
    }

    protected final void setMScrollListener(@Nullable a r1) {
        this.f = r1;
    }

    protected final void setMScrollOffset(int r1) {
        this.o = r1;
    }

    protected final void setMScrollPosition(int r1) {
        this.k = r1;
    }

    protected final void setMTabCount(int r1) {
        this.j = r1;
    }

    protected final void setMTabsContainer(@Nullable LinearLayout r1) {
        this.a = r1;
    }

    protected final void setMViewPager(@Nullable ViewPager r1) {
        this.g = r1;
    }

    public void setOnScrollListener(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f = r2;
    }

    public final void setTabClickListener(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    public void setTabSelectListener(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c = r2;
    }

    public void setViewPager(@NotNull ViewPager r3) {
        Intrinsics.checkNotNullParameter(r3, "viewPager");
        this.g = r3;
        if (r3.getAdapter() != null) goto L6;
        m.l("PageSlidingTabLayout", "tabLayout - viewPager为null", new Object[0]);
        return;
    L6:
        f();
        r3.removeOnPageChangeListener(this.i);
        r3.addOnPageChangeListener(this.i);
    }
}
