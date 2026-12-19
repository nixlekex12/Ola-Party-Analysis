package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class d2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final AdaptiveSlidingTabLayout b;

    @NonNull
    public final YYViewPager c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final YYFrameLayout g;

    private d2(@NonNull View r1, @NonNull AdaptiveSlidingTabLayout r2, @NonNull YYViewPager r3, @NonNull SmartRefreshLayout r4, @NonNull YYPlaceHolderView r5, @NonNull YYFrameLayout r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static d2 a(@NonNull View r9) {
        int r0 = R.id.channelSlidingTabs;
        AdaptiveSlidingTabLayout r4 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r9, R.id.channelSlidingTabs);
        if (r4 == null) goto L15;
        r0 = R.id.channelViewPager;
        YYViewPager r5 = (YYViewPager) androidx.viewbinding.b.a(r9, R.id.channelViewPager);
        if (r5 == null) goto L15;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.lyRefresh);
        if (r6 == null) goto L15;
        r0 = R.id.matchViewHolder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r9, R.id.matchViewHolder);
        if (r7 == null) goto L15;
        r0 = R.id.topViewBox;
        YYFrameLayout r8 = (YYFrameLayout) androidx.viewbinding.b.a(r9, R.id.topViewBox);
        if (r8 == null) goto L15;
        return new d2(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_party_tab_view, r2);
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
