package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class s3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final AppBarLayout c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final CoordinatorLayout k;

    @NonNull
    public final Guideline l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYRecyclerView n;

    @NonNull
    public final SmartRefreshLayout o;

    @NonNull
    public final CommonStatusLayout p;

    @NonNull
    public final SlidingTabLayout q;

    @NonNull
    public final YYToolBar r;

    @NonNull
    public final YYViewPager s;

    private s3(@NonNull YYConstraintLayout r3, @NonNull YYLinearLayout r4, @NonNull AppBarLayout r5, @NonNull CircleImageView r6, @NonNull YYView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10, @NonNull YYTextView r11, @NonNull CoordinatorLayout r12, @NonNull Guideline r13, @NonNull YYImageView r14, @NonNull YYRecyclerView r15, @NonNull SmartRefreshLayout r16, @NonNull CommonStatusLayout r17, @NonNull SlidingTabLayout r18, @NonNull YYToolBar r19, @NonNull YYViewPager r20) {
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
    public static s3 a(@NonNull View r22) {
        int r1 = R.id.adminLayout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r22, R.id.adminLayout);
        if (r5 == null) goto L39;
        r1 = R.id.appbarLayout;
        AppBarLayout r6 = (AppBarLayout) androidx.viewbinding.b.a(r22, R.id.appbarLayout);
        if (r6 == null) goto L39;
        r1 = R.id.bottomAvatar;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r22, R.id.bottomAvatar);
        if (r7 == null) goto L39;
        r1 = R.id.bottomBg;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r22, R.id.bottomBg);
        if (r8 == null) goto L39;
        r1 = R.id.bottomContent;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.bottomContent);
        if (r9 == null) goto L39;
        r1 = R.id.bottomNick;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.bottomNick);
        if (r10 == null) goto L39;
        r1 = R.id.bottomRankIv;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.bottomRankIv);
        if (r11 == null) goto L39;
        r1 = R.id.bottomRankTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.bottomRankTv);
        if (r12 == null) goto L39;
        r1 = R.id.coordinatorLayout;
        CoordinatorLayout r13 = (CoordinatorLayout) androidx.viewbinding.b.a(r22, R.id.coordinatorLayout);
        if (r13 == null) goto L39;
        r1 = R.id.guideLine;
        Guideline r14 = (Guideline) androidx.viewbinding.b.a(r22, R.id.guideLine);
        if (r14 == null) goto L39;
        r1 = R.id.questionBtn;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.questionBtn);
        if (r15 == null) goto L39;
        r1 = R.id.recyclerView;
        YYRecyclerView r16 = (YYRecyclerView) androidx.viewbinding.b.a(r22, R.id.recyclerView);
        if (r16 == null) goto L39;
        r1 = R.id.refreshLayout;
        SmartRefreshLayout r17 = (SmartRefreshLayout) androidx.viewbinding.b.a(r22, R.id.refreshLayout);
        if (r17 == null) goto L39;
        r1 = R.id.statusLayout;
        CommonStatusLayout r18 = (CommonStatusLayout) androidx.viewbinding.b.a(r22, R.id.statusLayout);
        if (r18 == null) goto L39;
        r1 = R.id.tabLayout;
        SlidingTabLayout r19 = (SlidingTabLayout) androidx.viewbinding.b.a(r22, R.id.tabLayout);
        if (r19 == null) goto L39;
        r1 = R.id.titleBar;
        YYToolBar r20 = (YYToolBar) androidx.viewbinding.b.a(r22, R.id.titleBar);
        if (r20 == null) goto L39;
        r1 = R.id.viewPager;
        YYViewPager r21 = (YYViewPager) androidx.viewbinding.b.a(r22, R.id.viewPager);
        if (r21 == null) goto L39;
        return new s3((YYConstraintLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static s3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_top_contribution, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
