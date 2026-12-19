package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.plugins.family.home.view.ActView;
import com.yy.hiyo.channel.plugins.family.home.view.FamilyInfoVIew;
import com.yy.hiyo.channel.plugins.family.home.view.MemberView;
import com.yy.hiyo.channel.plugins.family.home.view.NoticeView;
import com.yy.hiyo.channel.plugins.family.home.view.PostView;
import com.yy.hiyo.channel.plugins.family.home.view.TreasuryView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final ActView b;

    @NonNull
    public final AppBarLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYView g;

    @NonNull
    public final CollapsingToolbarLayout h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final FamilyInfoVIew l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final YYFrameLayout n;

    @NonNull
    public final View o;

    @NonNull
    public final MemberView p;

    @NonNull
    public final Space q;

    @NonNull
    public final NoticeView r;

    @NonNull
    public final PostView s;

    @NonNull
    public final RecycleImageView t;

    @NonNull
    public final RecycleImageView u;

    @NonNull
    public final CommonStatusLayout v;

    @NonNull
    public final YYToolBar w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final TreasuryView y;

    @NonNull
    public final YYTextView z;

    private f(@NonNull View r3, @NonNull ActView r4, @NonNull AppBarLayout r5, @NonNull RecycleImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYView r8, @NonNull CollapsingToolbarLayout r9, @NonNull YYConstraintLayout r10, @NonNull RecycleImageView r11, @NonNull YYFrameLayout r12, @NonNull FamilyInfoVIew r13, @NonNull RecycleImageView r14, @NonNull YYFrameLayout r15, @NonNull View r16, @NonNull MemberView r17, @NonNull Space r18, @NonNull NoticeView r19, @NonNull PostView r20, @NonNull RecycleImageView r21, @NonNull RecycleImageView r22, @NonNull CommonStatusLayout r23, @NonNull YYToolBar r24, @NonNull YYTextView r25, @NonNull TreasuryView r26, @NonNull YYTextView r27) {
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
    }

    @NonNull
    public static f a(@NonNull View r27) {
        int r0 = R.id.actView;
        ActView r2 = (ActView) androidx.viewbinding.b.a(r27, R.id.actView);
        if (r2 == null) goto L53;
        r0 = R.id.appbarLayout;
        AppBarLayout r3 = (AppBarLayout) androidx.viewbinding.b.a(r27, R.id.appbarLayout);
        if (r3 == null) goto L53;
        r0 = R.id.backIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.backIv);
        if (r4 == null) goto L53;
        r0 = R.id.bottomLayout;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r27, R.id.bottomLayout);
        if (r5 == null) goto L53;
        r0 = R.id.btnJoin;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r27, R.id.btnJoin);
        if (r6 == null) goto L53;
        r0 = R.id.collapsingToolbar;
        CollapsingToolbarLayout r7 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r27, R.id.collapsingToolbar);
        if (r7 == null) goto L53;
        r0 = R.id.contentLayout;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r27, R.id.contentLayout);
        if (r8 == null) goto L53;
        r0 = R.id.coverIv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.coverIv);
        if (r9 == null) goto L53;
        r0 = R.id.coverView;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r27, R.id.coverView);
        if (r10 == null) goto L53;
        r0 = R.id.familyInfoView;
        FamilyInfoVIew r11 = (FamilyInfoVIew) androidx.viewbinding.b.a(r27, R.id.familyInfoView);
        if (r11 == null) goto L53;
        r0 = R.id.mallIv;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.mallIv);
        if (r12 == null) goto L53;
        r0 = R.id.mallLayout;
        YYFrameLayout r13 = (YYFrameLayout) androidx.viewbinding.b.a(r27, R.id.mallLayout);
        if (r13 == null) goto L53;
        r0 = R.id.mallRedDot;
        View r14 = androidx.viewbinding.b.a(r27, R.id.mallRedDot);
        if (r14 == null) goto L53;
        r0 = R.id.memberView;
        MemberView r15 = (MemberView) androidx.viewbinding.b.a(r27, R.id.memberView);
        if (r15 == null) goto L53;
        r0 = R.id.memberViewFeatureGuide;
        Space r16 = (Space) androidx.viewbinding.b.a(r27, R.id.memberViewFeatureGuide);
        if (r16 == null) goto L53;
        r0 = R.id.noticeView;
        NoticeView r17 = (NoticeView) androidx.viewbinding.b.a(r27, R.id.noticeView);
        if (r17 == null) goto L53;
        r0 = R.id.postView;
        PostView r18 = (PostView) androidx.viewbinding.b.a(r27, R.id.postView);
        if (r18 == null) goto L53;
        r0 = R.id.settingIv;
        RecycleImageView r19 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.settingIv);
        if (r19 == null) goto L53;
        r0 = R.id.shareIv;
        RecycleImageView r20 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.shareIv);
        if (r20 == null) goto L53;
        r0 = R.id.statusLayout;
        CommonStatusLayout r21 = (CommonStatusLayout) androidx.viewbinding.b.a(r27, R.id.statusLayout);
        if (r21 == null) goto L53;
        r0 = R.id.toolBar;
        YYToolBar r22 = (YYToolBar) androidx.viewbinding.b.a(r27, R.id.toolBar);
        if (r22 == null) goto L53;
        r0 = R.id.topBarTitleTv;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.topBarTitleTv);
        if (r23 == null) goto L53;
        r0 = R.id.treasuryView;
        TreasuryView r24 = (TreasuryView) androidx.viewbinding.b.a(r27, R.id.treasuryView);
        if (r24 == null) goto L53;
        r0 = R.id.tvJoin;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.tvJoin);
        if (r25 == null) goto L53;
        return new f(r27, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25);
    L53:
        throw new NullPointerException("Missing required view with ID: ".concat(r27.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_family_home_page_window, r2);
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
