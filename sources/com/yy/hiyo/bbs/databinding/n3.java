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
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;

/* JADX INFO: loaded from: classes6.dex */
public final class n3 implements androidx.viewbinding.a {

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final AppBarLayout b;

    @NonNull
    public final CollapsingToolbarLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final CommonPostListView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYToolBar j;

    @NonNull
    public final YYTextView k;

    private n3(@NonNull CoordinatorLayout r1, @NonNull AppBarLayout r2, @NonNull CollapsingToolbarLayout r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull CommonPostListView r7, @NonNull YYTextView r8, @NonNull YYToolBar r9, @NonNull YYTextView r10) {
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
    public static n3 a(@NonNull View r13) {
        int r0 = R.id.appbarLayout;
        AppBarLayout r4 = (AppBarLayout) androidx.viewbinding.b.a(r13, R.id.appbarLayout);
        if (r4 == null) goto L23;
        r0 = R.id.collapToolbar;
        CollapsingToolbarLayout r5 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r13, R.id.collapToolbar);
        if (r5 == null) goto L23;
        r0 = R.id.createPostIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.createPostIv);
        if (r6 == null) goto L23;
        r0 = R.id.headBgIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.headBgIv);
        if (r7 == null) goto L23;
        r0 = R.id.joinedCounts;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.joinedCounts);
        if (r8 == null) goto L23;
        r0 = R.id.postListView;
        CommonPostListView r9 = (CommonPostListView) androidx.viewbinding.b.a(r13, R.id.postListView);
        if (r9 == null) goto L23;
        r0 = R.id.tagLocationTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tagLocationTv);
        if (r10 == null) goto L23;
        r0 = R.id.toolBar;
        YYToolBar r11 = (YYToolBar) androidx.viewbinding.b.a(r13, R.id.toolBar);
        if (r11 == null) goto L23;
        r0 = R.id.topTitle;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.topTitle);
        if (r12 == null) goto L23;
        return new n3((CoordinatorLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n3 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static n3 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_location_detail, r3, false);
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
