package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class i2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYPlaceHolderView i;

    @NonNull
    public final SlidingTabLayout j;

    @NonNull
    public final YYPlaceHolderView k;

    @NonNull
    public final YYViewPager l;

    private i2(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYFrameLayout r3, @NonNull RecycleImageView r4, @NonNull YYPlaceHolderView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYPlaceHolderView r8, @NonNull SlidingTabLayout r9, @NonNull YYPlaceHolderView r10, @NonNull YYViewPager r11) {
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
        this.l = r11;
    }

    @NonNull
    public static i2 a(@NonNull View r14) {
        int r0 = R.id.channelHistory;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.channelHistory);
        if (r4 == null) goto L25;
        r0 = R.id.followHolder;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r14, R.id.followHolder);
        if (r5 == null) goto L25;
        r0 = R.id.leaderboardBtn;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.leaderboardBtn);
        if (r6 == null) goto L25;
        r0 = R.id.network_warning_unavailable_holder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r14, R.id.network_warning_unavailable_holder);
        if (r7 == null) goto L25;
        r0 = R.id.scanDebugBtn;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.scanDebugBtn);
        if (r8 == null) goto L25;
        r0 = R.id.searchBtn;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.searchBtn);
        if (r9 == null) goto L25;
        r0 = R.id.signHolder;
        YYPlaceHolderView r10 = (YYPlaceHolderView) androidx.viewbinding.b.a(r14, R.id.signHolder);
        if (r10 == null) goto L25;
        r0 = R.id.tabLayout;
        SlidingTabLayout r11 = (SlidingTabLayout) androidx.viewbinding.b.a(r14, R.id.tabLayout);
        if (r11 == null) goto L25;
        r0 = R.id.team_up_new_user_undertake_guide_holder;
        YYPlaceHolderView r12 = (YYPlaceHolderView) androidx.viewbinding.b.a(r14, R.id.team_up_new_user_undertake_guide_holder);
        if (r12 == null) goto L25;
        r0 = R.id.viewPager;
        YYViewPager r13 = (YYViewPager) androidx.viewbinding.b.a(r14, R.id.viewPager);
        if (r13 == null) goto L25;
        return new i2(r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.ola_channel_main_tab, r2);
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
