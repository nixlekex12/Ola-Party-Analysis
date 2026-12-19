package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final CoordinatorLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RoundedImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final RoundedImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final RoundedImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYConstraintLayout o;

    @NonNull
    public final YYImageView p;

    @NonNull
    public final SlidingTabLayout q;

    @NonNull
    public final SimpleTitleBar r;

    @NonNull
    public final YYViewPager s;

    private k(@NonNull YYLinearLayout r3, @NonNull YYLinearLayout r4, @NonNull YYFrameLayout r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull CoordinatorLayout r8, @NonNull YYTextView r9, @NonNull RoundedImageView r10, @NonNull YYImageView r11, @NonNull RoundedImageView r12, @NonNull YYImageView r13, @NonNull RoundedImageView r14, @NonNull YYImageView r15, @NonNull YYConstraintLayout r16, @NonNull YYImageView r17, @NonNull SlidingTabLayout r18, @NonNull SimpleTitleBar r19, @NonNull YYViewPager r20) {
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
    public static k a(@NonNull View r22) {
        int r1 = R.id.action_button;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r22, R.id.action_button);
        if (r5 == null) goto L39;
        r1 = R.id.action_button_container;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.action_button_container);
        if (r6 == null) goto L39;
        r1 = R.id.action_button_icon;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.action_button_icon);
        if (r7 == null) goto L39;
        r1 = R.id.action_button_text;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.action_button_text);
        if (r8 == null) goto L39;
        r1 = R.id.contentCoordinatorLayout;
        CoordinatorLayout r9 = (CoordinatorLayout) androidx.viewbinding.b.a(r22, R.id.contentCoordinatorLayout);
        if (r9 == null) goto L39;
        r1 = R.id.family_ranking;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.family_ranking);
        if (r10 == null) goto L39;
        r1 = R.id.no1_cover;
        RoundedImageView r11 = (RoundedImageView) androidx.viewbinding.b.a(r22, R.id.no1_cover);
        if (r11 == null) goto L39;
        r1 = R.id.no1_decoration;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.no1_decoration);
        if (r12 == null) goto L39;
        r1 = R.id.no2_cover;
        RoundedImageView r13 = (RoundedImageView) androidx.viewbinding.b.a(r22, R.id.no2_cover);
        if (r13 == null) goto L39;
        r1 = R.id.no2_decoration;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.no2_decoration);
        if (r14 == null) goto L39;
        r1 = R.id.no3_cover;
        RoundedImageView r15 = (RoundedImageView) androidx.viewbinding.b.a(r22, R.id.no3_cover);
        if (r15 == null) goto L39;
        r1 = R.id.no3_decoration;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.no3_decoration);
        if (r16 == null) goto L39;
        r1 = R.id.rank_container;
        YYConstraintLayout r17 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.rank_container);
        if (r17 == null) goto L39;
        r1 = R.id.ranking_bg;
        YYImageView r18 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.ranking_bg);
        if (r18 == null) goto L39;
        r1 = R.id.tab_layout;
        SlidingTabLayout r19 = (SlidingTabLayout) androidx.viewbinding.b.a(r22, R.id.tab_layout);
        if (r19 == null) goto L39;
        r1 = R.id.toolBar;
        SimpleTitleBar r20 = (SimpleTitleBar) androidx.viewbinding.b.a(r22, R.id.toolBar);
        if (r20 == null) goto L39;
        r1 = R.id.viewPager;
        YYViewPager r21 = (YYViewPager) androidx.viewbinding.b.a(r22, R.id.viewPager);
        if (r21 == null) goto L39;
        return new k((YYLinearLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_square, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
