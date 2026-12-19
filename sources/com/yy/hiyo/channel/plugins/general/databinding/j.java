package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYView B;

    @NonNull
    public final YYView C;

    @NonNull
    public final YYView D;

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final AppBarLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final CollapsingToolbarLayout f;

    @NonNull
    public final FlexboxLayout g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final RoundedImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYConstraintLayout l;

    @NonNull
    public final YYRecyclerView m;

    @NonNull
    public final YYConstraintLayout n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final YYToolBar p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final YYTextView z;

    private j(@NonNull CoordinatorLayout r3, @NonNull AppBarLayout r4, @NonNull RecycleImageView r5, @NonNull YYPlaceHolderView r6, @NonNull CollapsingToolbarLayout r7, @NonNull FlexboxLayout r8, @NonNull YYImageView r9, @NonNull RoundedImageView r10, @NonNull RecycleImageView r11, @NonNull YYConstraintLayout r12, @NonNull YYConstraintLayout r13, @NonNull YYRecyclerView r14, @NonNull YYConstraintLayout r15, @NonNull RecycleImageView r16, @NonNull YYToolBar r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull YYTextView r23, @NonNull YYTextView r24, @NonNull YYTextView r25, @NonNull YYTextView r26, @NonNull YYTextView r27, @NonNull YYTextView r28, @NonNull YYView r29, @NonNull YYView r30, @NonNull YYView r31) {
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
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
        this.y = r26;
        this.z = r27;
        this.A = r28;
        this.B = r29;
        this.C = r30;
        this.D = r31;
    }

    @NonNull
    public static j a(@NonNull View r33) {
        int r1 = R.id.appbarLayout;
        AppBarLayout r5 = (AppBarLayout) androidx.viewbinding.b.a(r33, R.id.appbarLayout);
        if (r5 == null) goto L61;
        r1 = R.id.backIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.backIv);
        if (r6 == null) goto L61;
        r1 = R.id.bbsHolderView;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r33, R.id.bbsHolderView);
        if (r7 == null) goto L61;
        r1 = R.id.collapsingToolbar;
        CollapsingToolbarLayout r8 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r33, R.id.collapsingToolbar);
        if (r8 == null) goto L61;
        r1 = R.id.flexbox_layout;
        FlexboxLayout r9 = (FlexboxLayout) androidx.viewbinding.b.a(r33, R.id.flexbox_layout);
        if (r9 == null) goto L61;
        r1 = R.id.img_arrow;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r33, R.id.img_arrow);
        if (r10 == null) goto L61;
        r1 = R.id.img_avatar;
        RoundedImageView r11 = (RoundedImageView) androidx.viewbinding.b.a(r33, R.id.img_avatar);
        if (r11 == null) goto L61;
        r1 = R.id.img_cover;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.img_cover);
        if (r12 == null) goto L61;
        r1 = R.id.layout_group_info;
        YYConstraintLayout r13 = (YYConstraintLayout) androidx.viewbinding.b.a(r33, R.id.layout_group_info);
        if (r13 == null) goto L61;
        r1 = R.id.layout_group_notice;
        YYConstraintLayout r14 = (YYConstraintLayout) androidx.viewbinding.b.a(r33, R.id.layout_group_notice);
        if (r14 == null) goto L61;
        r1 = R.id.list_admin;
        YYRecyclerView r15 = (YYRecyclerView) androidx.viewbinding.b.a(r33, R.id.list_admin);
        if (r15 == null) goto L61;
        r1 = R.id.memberContainer;
        YYConstraintLayout r16 = (YYConstraintLayout) androidx.viewbinding.b.a(r33, R.id.memberContainer);
        if (r16 == null) goto L61;
        r1 = R.id.shareIv;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r33, R.id.shareIv);
        if (r17 == null) goto L61;
        r1 = R.id.toolBar;
        YYToolBar r18 = (YYToolBar) androidx.viewbinding.b.a(r33, R.id.toolBar);
        if (r18 == null) goto L61;
        r1 = R.id.topBarTitleTv;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.topBarTitleTv);
        if (r19 == null) goto L61;
        r1 = R.id.tv_group_admin;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_admin);
        if (r20 == null) goto L61;
        r1 = R.id.tv_group_announcement;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_announcement);
        if (r21 == null) goto L61;
        r1 = R.id.tv_group_id;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_id);
        if (r22 == null) goto L61;
        r1 = R.id.tv_group_join;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_join);
        if (r23 == null) goto L61;
        r1 = R.id.tv_group_label;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_label);
        if (r24 == null) goto L61;
        r1 = R.id.tv_group_manager_count;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_manager_count);
        if (r25 == null) goto L61;
        r1 = R.id.tv_group_message;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_message);
        if (r26 == null) goto L61;
        r1 = R.id.tv_group_name;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_name);
        if (r27 == null) goto L61;
        r1 = R.id.tv_group_notice;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_notice);
        if (r28 == null) goto L61;
        r1 = R.id.tv_group_user_count;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r33, R.id.tv_group_user_count);
        if (r29 == null) goto L61;
        r1 = R.id.view_line;
        YYView r30 = (YYView) androidx.viewbinding.b.a(r33, R.id.view_line);
        if (r30 == null) goto L61;
        r1 = R.id.view_line_1;
        YYView r31 = (YYView) androidx.viewbinding.b.a(r33, R.id.view_line_1);
        if (r31 == null) goto L61;
        r1 = R.id.view_line_gray;
        YYView r32 = (YYView) androidx.viewbinding.b.a(r33, R.id.view_line_gray);
        if (r32 == null) goto L61;
        return new j((CoordinatorLayout) r33, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32);
    L61:
        throw new NullPointerException("Missing required view with ID: ".concat(r33.getResources().getResourceName(r1)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_general_info_page, r3, false);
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
