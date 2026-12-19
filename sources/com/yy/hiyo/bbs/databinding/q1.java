package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.bbs.base.PublishPostGuideView;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.PostToolGuideView;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final Space b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final SmartRefreshLayout f;

    @NonNull
    public final HomeNestedScrollView g;

    @NonNull
    public final PublishPostGuideView h;

    @NonNull
    public final PostToolGuideView i;

    @NonNull
    public final YYPlaceHolderView j;

    private q1(@NonNull YYLinearLayout r1, @NonNull Space r2, @NonNull YYRecyclerView r3, @NonNull YYPlaceHolderView r4, @NonNull SmartRefreshLayout r5, @NonNull HomeNestedScrollView r6, @NonNull PublishPostGuideView r7, @NonNull PostToolGuideView r8, @NonNull YYPlaceHolderView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static q1 a(@NonNull View r12) {
        int r0 = R.id.empty;
        Space r4 = (Space) androidx.viewbinding.b.a(r12, R.id.empty);
        if (r4 == null) goto L21;
        r0 = R.id.headerRecyclerView;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.headerRecyclerView);
        if (r5 == null) goto L21;
        r0 = R.id.listHolder;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.listHolder);
        if (r6 == null) goto L21;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r7 = (SmartRefreshLayout) androidx.viewbinding.b.a(r12, R.id.lyRefresh);
        if (r7 == null) goto L21;
        r0 = R.id.nestedScrollView;
        HomeNestedScrollView r8 = (HomeNestedScrollView) androidx.viewbinding.b.a(r12, R.id.nestedScrollView);
        if (r8 == null) goto L21;
        r0 = R.id.postGuideView;
        PublishPostGuideView r9 = (PublishPostGuideView) androidx.viewbinding.b.a(r12, R.id.postGuideView);
        if (r9 == null) goto L21;
        r0 = R.id.postToolGuideView;
        PostToolGuideView r10 = (PostToolGuideView) androidx.viewbinding.b.a(r12, R.id.postToolGuideView);
        if (r10 == null) goto L21;
        r0 = R.id.progressHolder;
        YYPlaceHolderView r11 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.progressHolder);
        if (r11 == null) goto L21;
        return new q1((YYLinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_square_nearby_tab_view, r3, false);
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
