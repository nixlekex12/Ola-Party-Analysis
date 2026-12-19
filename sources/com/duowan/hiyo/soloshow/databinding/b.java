package com.duowan.hiyo.soloshow.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final AppBarLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final CollapsingToolbarLayout f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYPlaceHolderView i;

    @NonNull
    public final YYToolBar j;

    private b(@NonNull CoordinatorLayout r1, @NonNull AppBarLayout r2, @NonNull YYImageView r3, @NonNull YYConstraintLayout r4, @NonNull CollapsingToolbarLayout r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7, @NonNull YYPlaceHolderView r8, @NonNull YYToolBar r9) {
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
    public static b a(@NonNull View r12) {
        int r0 = R.id.appbarLayout;
        AppBarLayout r4 = (AppBarLayout) androidx.viewbinding.b.a(r12, R.id.appbarLayout);
        if (r4 == null) goto L21;
        r0 = R.id.backIv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.backIv);
        if (r5 == null) goto L21;
        r0 = R.id.cl_top_container;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.cl_top_container);
        if (r6 == null) goto L21;
        r0 = R.id.collapsingToolbarLayout;
        CollapsingToolbarLayout r7 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r12, R.id.collapsingToolbarLayout);
        if (r7 == null) goto L21;
        r0 = R.id.dressRecommendRv;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.dressRecommendRv);
        if (r8 == null) goto L21;
        r0 = R.id.dressRecommendTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.dressRecommendTv);
        if (r9 == null) goto L21;
        r0 = R.id.gameContainerHolder;
        YYPlaceHolderView r10 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.gameContainerHolder);
        if (r10 == null) goto L21;
        r0 = R.id.tb_top;
        YYToolBar r11 = (YYToolBar) androidx.viewbinding.b.a(r12, R.id.tb_top);
        if (r11 == null) goto L21;
        return new b((CoordinatorLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_solo_show_main_page, r3, false);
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
