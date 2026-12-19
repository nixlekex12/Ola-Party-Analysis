package com.hago.android.discover.modules.ranklist.v1.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.hago.android.discover.g;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RankListBannerView<T> extends YYRelativeLayout {
    private RankListViewPager a;
    private d b;
    private List<T> c;
    private boolean d;
    private int f;
    private int g;
    private e h;
    private boolean i;
    private ViewPager.OnPageChangeListener j;
    private c k;
    private final Runnable l;

    class a implements Runnable {
        final /* synthetic */ RankListBannerView a;

        a(RankListBannerView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RankListBannerView.S(this.a) == false) goto L10;
            RankListBannerView r0 = this.a;
            RankListBannerView.V(r0, RankListBannerView.X(r0).getCurrentItem());
            RankListBannerView.W(this.a);
            if (RankListBannerView.U(this.a) != (RankListBannerView.Y(this.a).getCount() - 1)) goto L7;
            RankListBannerView.V(this.a, 0);
            RankListBannerView.X(this.a).setCurrentItem(RankListBannerView.U(this.a), false);
        L8:
            u.X(this, RankListBannerView.Z(this.a));
            return;
        L7:
            RankListBannerView.X(this.a).setCurrentItem(RankListBannerView.U(this.a));
            goto L8
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ RankListBannerView a;

        b(RankListBannerView r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r3) {
            if (r3 != 1) goto L5;
            RankListBannerView.T(this.a, false);
        L10:
            if (RankListBannerView.b0(this.a) == null) goto L13;
            RankListBannerView.b0(this.a).onPageScrollStateChanged(r3);
            return;
        L13:
            return;
        L5:
            if (r3 != 2) goto L10;
            RankListBannerView.T(this.a, true);
            goto L10
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            RankListBannerView.V(this.a, r2);
        }
    }

    public interface c {
    }

    public static class d<T> extends PagerAdapter {
        private List<T> h;
        private com.hago.android.discover.modules.ranklist.v1.banner.b i;
        private ViewPager j;
        private boolean k;
        private c l;
        private final int m;

        public d(List<T> r3, com.hago.android.discover.modules.ranklist.v1.banner.b r4, boolean r5) {
            this.m = 500;
            if (this.h != null) goto L5;
            this.h = new ArrayList();
        L5:
            Iterator<T> r6 = r3.iterator();
        L7:
            if (r6.hasNext() == false) goto L9;
            T r0 = r6.next();
            this.h.add(r0);
            goto L7
        L9:
            this.i = r4;
            this.k = r5;
        }

        private int b() {
            List<T> r0 = this.h;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.size();
        }

        private int c() {
            if (b() != 0) goto L6;
            return 0;
        L6:
            int r0 = (b() * 500) / 2;
            if ((r0 % b()) != 0) goto L10;
            return r0;
        L10:
            if ((r0 % b()) == 0) goto L12;
            r0 = r0 + 1;
            goto L10
        L12:
            return r0;
        }

        private View d(int r4, ViewGroup r5) {
            int r6 = r4 % b();
            com.hago.android.discover.modules.ranklist.v1.banner.c r0 = this.i.a();
            if (r0 == null) goto L11;
            View r1 = r0.b(r5.getContext());
            List<T> r2 = this.h;
            if (r2 != null) goto L7;
        L9:
            return r1;
        L7:
            if (r2.size() <= 0) goto L9;
            r0.a(r5.getContext(), r6, this.h.get(r6));
            goto L9
        L11:
            throw new RuntimeException("can not return a null holder");
        }

        private void e(int r3) {
            this.j.setCurrentItem(r3, false);     // Catch: IllegalStateException -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup r1, int r2, Object r3) {
            r1.removeView((View) r3);
        }

        public void f(c r1) {
            this.l = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void finishUpdate(ViewGroup r2) {
            if (this.k == true) goto L5;
            return;
        L5:
            if (this.j.getCurrentItem() != (getCount() - 1)) goto L9;
            e(0);
            return;
        }

        public void g(ViewPager r2) {
            this.j = r2;
            r2.setAdapter(this);
            this.j.getAdapter().notifyDataSetChanged();
            if (this.k == false) goto L5;
            int r3 = c();
        L6:
            this.j.setCurrentItem(r3);
            return;
        L5:
            r3 = 0;
            goto L6
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            if (this.k == false) goto L6;
            return b() * 500;
        L6:
            return b();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup r1, int r2) {
            View r3 = d(r2, r1);
            r1.addView(r3);
            return r3;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View r1, Object r2) {
            if (r1 != r2) goto L4;
            return true;
        L4:
            return false;
        }
    }

    public static class e extends Scroller {
        private int a;
        private boolean b;

        public e(Context r1) {
            super(r1);
            this.a = 800;
        }

        @Override // android.widget.Scroller
        public void startScroll(int r7, int r8, int r9, int r10) {
            super.startScroll(r7, r8, r9, r10, this.a);
        }

        @Override // android.widget.Scroller
        public void startScroll(int r7, int r8, int r9, int r10, int r11) {
            if (this.b == true) goto L6;
            r11 = this.a;
        L6:
            super.startScroll(r7, r8, r9, r10, r11);
        }
    }

    public RankListBannerView(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.c = new ArrayList();
        this.d = true;
        this.f = 0;
        this.g = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.i = true;
        this.l = new a(this);
        init();
    }

    public RankListBannerView(@NonNull Context r1, @Nullable AttributeSet r2, @AttrRes int r3) {
        super(r1, r2, r3);
        this.c = new ArrayList();
        this.d = true;
        this.f = 0;
        this.g = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.i = true;
        this.l = new a(this);
        init();
    }

    static /* synthetic */ boolean S(RankListBannerView r0) {
        return r0.d;
    }

    static /* synthetic */ boolean T(RankListBannerView r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ int U(RankListBannerView r0) {
        return r0.f;
    }

    static /* synthetic */ int V(RankListBannerView r0, int r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ int W(RankListBannerView r2) {
        int r0 = r2.f;
        r2.f = r0 + 1;
        return r0;
    }

    static /* synthetic */ RankListViewPager X(RankListBannerView r0) {
        return r0.a;
    }

    static /* synthetic */ d Y(RankListBannerView r0) {
        return r0.b;
    }

    static /* synthetic */ int Z(RankListBannerView r0) {
        return r0.g;
    }

    static /* synthetic */ ViewPager.OnPageChangeListener b0(RankListBannerView r0) {
        return r0.j;
    }

    private void c0() {
        Field r0 = ViewPager.class.getDeclaredField("mScroller");     // Catch: IllegalAccessException -> L4 IllegalArgumentException -> L6 Throwable -> L8
        r0.setAccessible(true);     // Catch: IllegalAccessException -> L4 IllegalArgumentException -> L6 Throwable -> L8
        e r1 = new e(this.a.getContext());     // Catch: IllegalAccessException -> L4 IllegalArgumentException -> L6 Throwable -> L8
        this.h = r1;     // Catch: IllegalAccessException -> L4 IllegalArgumentException -> L6 Throwable -> L8
        r0.set(this.a, r1);     // Catch: IllegalAccessException -> L4 IllegalArgumentException -> L6 Throwable -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private void init() {
        RankListViewPager r0 = (RankListViewPager) LayoutInflater.from(getContext()).inflate(R.layout.view_rank_list_banner_effect_layout, this, true).findViewById(R.id.rank_list_banner_vp);
        this.a = r0;
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0.getLayoutParams();
        g r2 = g.a;
        r1.height = r2.c();
        r1.leftMargin = r2.d();
        r1.rightMargin = r2.d();
        this.a.setOffscreenPageLimit(4);
        c0();
    }

    public void d0() {
        this.d = false;
        u.Y(this.l);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r4) {
        if (this.i == false) goto L5;
        int r0 = r4.getAction();
        if (r0 != 0) goto L9;
    L18:
        int r1 = this.a.getLeft();
        float r2 = r4.getRawX();
        if (r2 >= r1) goto L21;
    L24:
        return super.dispatchTouchEvent(r4);
    L21:
        if (r2 >= (a1.f().m() - r1)) goto L24;
        d0();
        goto L24
    L9:
        if (r0 != 1) goto L11;
        g0();
        goto L24
    L11:
        if (r0 == 2) goto L18;
        if (r0 == 3) goto L18;
        if (r0 == 4) goto L18;
    L5:
        return super.dispatchTouchEvent(r4);
    }

    public void f0(List<T> r4, com.hago.android.discover.modules.ranklist.v1.banner.b r5) {
        if (r4 == null) goto L7;
        if (r5 == null) goto L8;
        this.c.clear();
        this.c.addAll(r4);
        d0();
        RankListViewPager r0 = this.a;
        r0.setPageTransformer(true, new com.hago.android.discover.modules.ranklist.v1.banner.a(r0));
        d r1 = new d(r4, r5, this.i);
        this.b = r1;
        r1.g(this.a);
        this.b.f(this.k);
        this.a.clearOnPageChangeListeners();
        this.a.addOnPageChangeListener(new b(this));
        return;
    L8:
        return;
    }

    public void g0() {
        if (this.b != null) goto L6;
        return;
    L6:
        if (this.i == false) goto L9;
        d0();
        this.d = true;
        u.X(this.l, this.g);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setBannerPageClickListener(c r1) {
        this.k = r1;
    }
}
