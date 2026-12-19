package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class s1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final HomeNestedScrollView d;

    @NonNull
    public final SlidingTabLayout f;

    @NonNull
    public final YYViewPager g;

    private s1(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull HomeNestedScrollView r4, @NonNull SlidingTabLayout r5, @NonNull YYViewPager r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static s1 a(@NonNull View r9) {
        int r0 = R.id.hotTagRv;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.hotTagRv);
        if (r4 == null) goto L15;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.lyRefresh);
        if (r5 == null) goto L15;
        r0 = R.id.nestedScrollView;
        HomeNestedScrollView r6 = (HomeNestedScrollView) androidx.viewbinding.b.a(r9, R.id.nestedScrollView);
        if (r6 == null) goto L15;
        r0 = R.id.topicSlidingTabs;
        SlidingTabLayout r7 = (SlidingTabLayout) androidx.viewbinding.b.a(r9, R.id.topicSlidingTabs);
        if (r7 == null) goto L15;
        r0 = R.id.topicViewPager;
        YYViewPager r8 = (YYViewPager) androidx.viewbinding.b.a(r9, R.id.topicViewPager);
        if (r8 == null) goto L15;
        return new s1(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_square_tab_view, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
