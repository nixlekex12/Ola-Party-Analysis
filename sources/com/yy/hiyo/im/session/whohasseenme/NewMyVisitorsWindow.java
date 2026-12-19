package com.yy.hiyo.im.session.whohasseenme;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.user.base.data.UserModuleData;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes8.dex */
public class NewMyVisitorsWindow extends DefaultWindow {
    private View a;
    private YYViewPager b;
    private MyLikeListView c;
    private MyVisitListView d;
    private boolean f;

    class a extends PagerAdapter {
        final /* synthetic */ NewMyVisitorsWindow h;

        a(NewMyVisitorsWindow r1) {
            this.h = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int r2) {
            if (r2 != 0) goto L4;
            Context r3 = this.h.getContext();
            int r0 = R.string.title_who_like_me;
        L6:
            return r3.getString(r0);
        L4:
            r3 = this.h.getContext();
            r0 = R.string.title_who_visit_me;
            goto L6
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup r4, int r5) {
            if (r5 != 0) goto L10;
            if (NewMyVisitorsWindow.wc(this.h) != null) goto L7;
            NewMyVisitorsWindow.xc(this.h, new MyLikeListView(r4.getContext()));
        L7:
            r4.addView(NewMyVisitorsWindow.wc(this.h), -1, -1);
            return NewMyVisitorsWindow.wc(this.h);
        L10:
            if (NewMyVisitorsWindow.Ac(this.h) != null) goto L12;
            NewMyVisitorsWindow.Bc(this.h, new MyVisitListView(r4.getContext()));
        L12:
            r4.addView(NewMyVisitorsWindow.Ac(this.h), -1, -1);
            return NewMyVisitorsWindow.Ac(this.h);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
            if (r1 != r2) goto L4;
            return true;
        L4:
            return false;
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ SlidingTabLayout a;
        final /* synthetic */ NewMyVisitorsWindow b;

        b(NewMyVisitorsWindow r1, SlidingTabLayout r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            if (r3 != 1) goto L8;
            this.a.o(1);
            if (NewMyVisitorsWindow.Cc(this.b) == true) goto L9;
            NewMyVisitorsWindow.Ec(this.b, true);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "watchme_visited_show"));
            return;
        L9:
            return;
        }
    }

    public NewMyVisitorsWindow(Context r1, g0 r2, String r3) {
        super(r1, r2, r3);
        init();
    }

    static /* synthetic */ MyVisitListView Ac(NewMyVisitorsWindow r0) {
        return r0.d;
    }

    static /* synthetic */ MyVisitListView Bc(NewMyVisitorsWindow r0, MyVisitListView r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ boolean Cc(NewMyVisitorsWindow r0) {
        return r0.f;
    }

    static /* synthetic */ boolean Ec(NewMyVisitorsWindow r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    private static /* synthetic */ void Fc(View r1) {
        v.r().a(com.yy.framework.core.d.CLOSE_NEW_MY_VISITORS_LIST);
    }

    private void init() {
        this.a = LayoutInflater.from(getContext()).inflate(R.layout.layout_new_my_visitors, null);
        getBaseLayer().addView(this.a);
        SimpleTitleBar r0 = (SimpleTitleBar) this.a.findViewById(R.id.title_bar);
        r0.setLeftTitle(x0.k(R.string.title_my_visitors));
        r0.C3(R.drawable.icon_nav_back, new m());
        this.b = (YYViewPager) this.a.findViewById(R.id.lnmv_pager);
        a r1 = new a(this);
        this.b.setAdapter(r1);
        SlidingTabLayout r2 = (SlidingTabLayout) this.a.findViewById(R.id.lnmv_tab_indicator);
        r2.setViewPager(this.b);
        if (((UserModuleData) ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).a()).unreadCount <= 0) goto L5;
        r2.A(1);
    L5:
        this.b.addOnPageChangeListener(new b(this, r2));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "watchme_liked_show"));
    }

    public static /* synthetic */ void uc(View r0) {
        Fc(r0);
    }

    static /* synthetic */ MyLikeListView wc(NewMyVisitorsWindow r0) {
        return r0.c;
    }

    static /* synthetic */ MyLikeListView xc(NewMyVisitorsWindow r0, MyLikeListView r1) {
        r0.c = r1;
        return r1;
    }
}
