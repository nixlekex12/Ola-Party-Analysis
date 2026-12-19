package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.AppBarLayout;
import com.hago.android.discover.modules.title.DiscoverTabTitleView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final AppBarLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final SlidingTabLayout g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final DiscoverTabTitleView j;

    @NonNull
    public final YYViewPager k;

    private s(@NonNull View r1, @NonNull AppBarLayout r2, @NonNull YYRecyclerView r3, @NonNull SmartRefreshLayout r4, @NonNull RecycleImageView r5, @NonNull SlidingTabLayout r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull DiscoverTabTitleView r9, @NonNull YYViewPager r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static s a(@NonNull View r13) {
        int r0 = R.id.appBarLayout;
        AppBarLayout r4 = (AppBarLayout) androidx.viewbinding.b.a(r13, R.id.appBarLayout);
        if (r4 == null) goto L23;
        r0 = R.id.listView;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.listView);
        if (r5 == null) goto L23;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r13, R.id.refreshLayout);
        if (r6 == null) goto L23;
        r0 = R.id.secretCallIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.secretCallIv);
        if (r7 == null) goto L23;
        r0 = R.id.slidingTabLayout;
        SlidingTabLayout r8 = (SlidingTabLayout) androidx.viewbinding.b.a(r13, R.id.slidingTabLayout);
        if (r8 == null) goto L23;
        r0 = R.id.tabDivider;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r13, R.id.tabDivider);
        if (r9 == null) goto L23;
        r0 = R.id.titleDivider;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r13, R.id.titleDivider);
        if (r10 == null) goto L23;
        r0 = R.id.topBar;
        DiscoverTabTitleView r11 = (DiscoverTabTitleView) androidx.viewbinding.b.a(r13, R.id.topBar);
        if (r11 == null) goto L23;
        r0 = R.id.viewPager;
        YYViewPager r12 = (YYViewPager) androidx.viewbinding.b.a(r13, R.id.viewPager);
        if (r12 == null) goto L23;
        return new s(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.page_discover_tab, r2);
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
