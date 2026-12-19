package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class y1 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final AppBarLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final CollapsingToolbarLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYRecyclerView h;

    @NonNull
    public final SmartRefreshLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYToolBar k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYView m;

    @NonNull
    public final RecycleImageView n;

    private y1(@NonNull YYFrameLayout r1, @NonNull AppBarLayout r2, @NonNull RecycleImageView r3, @NonNull YYView r4, @NonNull CollapsingToolbarLayout r5, @NonNull YYTextView r6, @NonNull YYRecyclerView r7, @NonNull SmartRefreshLayout r8, @NonNull YYTextView r9, @NonNull YYToolBar r10, @NonNull YYTextView r11, @NonNull YYView r12, @NonNull RecycleImageView r13) {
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
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static y1 a(@NonNull View r17) {
        int r1 = R.id.appbarLayout;
        AppBarLayout r5 = (AppBarLayout) androidx.viewbinding.b.a(r17, R.id.appbarLayout);
        if (r5 == null) goto L29;
        r1 = R.id.backIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.backIv);
        if (r6 == null) goto L29;
        r1 = R.id.bottomBg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r17, R.id.bottomBg);
        if (r7 == null) goto L29;
        r1 = R.id.collapsingToolbar;
        CollapsingToolbarLayout r8 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r17, R.id.collapsingToolbar);
        if (r8 == null) goto L29;
        r1 = R.id.contentTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.contentTv);
        if (r9 == null) goto L29;
        r1 = R.id.recyclerView;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.recyclerView);
        if (r10 == null) goto L29;
        r1 = R.id.refreshLayout;
        SmartRefreshLayout r11 = (SmartRefreshLayout) androidx.viewbinding.b.a(r17, R.id.refreshLayout);
        if (r11 == null) goto L29;
        r1 = R.id.titleTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.titleTv);
        if (r12 == null) goto L29;
        r1 = R.id.toolBar;
        YYToolBar r13 = (YYToolBar) androidx.viewbinding.b.a(r17, R.id.toolBar);
        if (r13 == null) goto L29;
        r1 = R.id.topBarTitleTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.topBarTitleTv);
        if (r14 == null) goto L29;
        r1 = R.id.upperBg;
        YYView r15 = (YYView) androidx.viewbinding.b.a(r17, R.id.upperBg);
        if (r15 == null) goto L29;
        r1 = R.id.upperCoverBg;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.upperCoverBg);
        if (r16 == null) goto L29;
        return new y1((YYFrameLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static y1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_category_list_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
