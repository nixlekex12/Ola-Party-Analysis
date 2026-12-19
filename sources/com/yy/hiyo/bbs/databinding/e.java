package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final AppBarLayout b;

    @NonNull
    public final CollapsingToolbarLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYRecyclerView h;

    @NonNull
    public final SmartRefreshLayout i;

    @NonNull
    public final CommonStatusLayout j;

    @NonNull
    public final YYToolBar k;

    private e(@NonNull CoordinatorLayout r1, @NonNull AppBarLayout r2, @NonNull CollapsingToolbarLayout r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYRecyclerView r7, @NonNull SmartRefreshLayout r8, @NonNull CommonStatusLayout r9, @NonNull YYToolBar r10) {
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
    public static e a(@NonNull View r13) {
        int r0 = R.id.appbar;
        AppBarLayout r4 = (AppBarLayout) androidx.viewbinding.b.a(r13, R.id.appbar);
        if (r4 == null) goto L23;
        r0 = R.id.collapsingToolbar;
        CollapsingToolbarLayout r5 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r13, R.id.collapsingToolbar);
        if (r5 == null) goto L23;
        r0 = R.id.headerBottomText;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.headerBottomText);
        if (r6 == null) goto L23;
        r0 = R.id.headerCover;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.headerCover);
        if (r7 == null) goto L23;
        r0 = R.id.headerSubTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.headerSubTitle);
        if (r8 == null) goto L23;
        r0 = R.id.recyclerView;
        YYRecyclerView r9 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.recyclerView);
        if (r9 == null) goto L23;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r10 = (SmartRefreshLayout) androidx.viewbinding.b.a(r13, R.id.refreshLayout);
        if (r10 == null) goto L23;
        r0 = R.id.statusLayout;
        CommonStatusLayout r11 = (CommonStatusLayout) androidx.viewbinding.b.a(r13, R.id.statusLayout);
        if (r11 == null) goto L23;
        r0 = R.id.titleBar;
        YYToolBar r12 = (YYToolBar) androidx.viewbinding.b.a(r13, R.id.titleBar);
        if (r12 == null) goto L23;
        return new e((CoordinatorLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.bbs_page_tag_rank, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
