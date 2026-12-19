package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final AppBarLayout c;

    @NonNull
    public final AdaptiveSlidingTabLayout d;

    @NonNull
    public final CoordinatorLayout f;

    @NonNull
    public final YYPlaceHolderView g;

    @NonNull
    public final View h;

    @NonNull
    public final YYPlaceHolderView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYPlaceHolderView l;

    @NonNull
    public final YYPlaceHolderView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYPlaceHolderView o;

    @NonNull
    public final CommonStatusLayout p;

    @NonNull
    public final YYFrameLayout q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYViewPager s;

    private w(@NonNull View r3, @NonNull YYPlaceHolderView r4, @NonNull AppBarLayout r5, @NonNull AdaptiveSlidingTabLayout r6, @NonNull CoordinatorLayout r7, @NonNull YYPlaceHolderView r8, @NonNull View r9, @NonNull YYPlaceHolderView r10, @NonNull YYImageView r11, @NonNull YYImageView r12, @NonNull YYPlaceHolderView r13, @NonNull YYPlaceHolderView r14, @NonNull YYImageView r15, @NonNull YYPlaceHolderView r16, @NonNull CommonStatusLayout r17, @NonNull YYFrameLayout r18, @NonNull YYTextView r19, @NonNull YYViewPager r20) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
    }

    @NonNull
    public static w a(@NonNull View r20) {
        int r0 = R.id.adRankHolder;
        YYPlaceHolderView r2 = (YYPlaceHolderView) androidx.viewbinding.b.a(r20, R.id.adRankHolder);
        if (r2 == null) goto L39;
        r0 = R.id.appBarLayout;
        AppBarLayout r3 = (AppBarLayout) androidx.viewbinding.b.a(r20, R.id.appBarLayout);
        if (r3 == null) goto L39;
        r0 = R.id.channelSlidingTabs;
        AdaptiveSlidingTabLayout r4 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r20, R.id.channelSlidingTabs);
        if (r4 == null) goto L39;
        r0 = R.id.contentCoordinatorLayout;
        CoordinatorLayout r5 = (CoordinatorLayout) androidx.viewbinding.b.a(r20, R.id.contentCoordinatorLayout);
        if (r5 == null) goto L39;
        r0 = R.id.devScanHolder;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r20, R.id.devScanHolder);
        if (r6 == null) goto L39;
        r0 = R.id.divideLine;
        View r7 = androidx.viewbinding.b.a(r20, R.id.divideLine);
        if (r7 == null) goto L39;
        r0 = R.id.firfv_follow_remind;
        YYPlaceHolderView r8 = (YYPlaceHolderView) androidx.viewbinding.b.a(r20, R.id.firfv_follow_remind);
        if (r8 == null) goto L39;
        r0 = R.id.imgCreate;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.imgCreate);
        if (r9 == null) goto L39;
        r0 = R.id.imgLogo;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.imgLogo);
        if (r10 == null) goto L39;
        r0 = R.id.networkLayout;
        YYPlaceHolderView r11 = (YYPlaceHolderView) androidx.viewbinding.b.a(r20, R.id.networkLayout);
        if (r11 == null) goto L39;
        r0 = R.id.recommendClosedTipView;
        YYPlaceHolderView r12 = (YYPlaceHolderView) androidx.viewbinding.b.a(r20, R.id.recommendClosedTipView);
        if (r12 == null) goto L39;
        r0 = R.id.rightTopSearchV;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.rightTopSearchV);
        if (r13 == null) goto L39;
        r0 = R.id.signHolder;
        YYPlaceHolderView r14 = (YYPlaceHolderView) androidx.viewbinding.b.a(r20, R.id.signHolder);
        if (r14 == null) goto L39;
        r0 = R.id.statusLayout;
        CommonStatusLayout r15 = (CommonStatusLayout) androidx.viewbinding.b.a(r20, R.id.statusLayout);
        if (r15 == null) goto L39;
        r0 = R.id.topViewBox;
        YYFrameLayout r16 = (YYFrameLayout) androidx.viewbinding.b.a(r20, R.id.topViewBox);
        if (r16 == null) goto L39;
        r0 = R.id.tv_search;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tv_search);
        if (r17 == null) goto L39;
        r0 = R.id.viewPager;
        YYViewPager r18 = (YYViewPager) androidx.viewbinding.b.a(r20, R.id.viewPager);
        if (r18 == null) goto L39;
        return new w(r20, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.new_channel_list_main, r2);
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
