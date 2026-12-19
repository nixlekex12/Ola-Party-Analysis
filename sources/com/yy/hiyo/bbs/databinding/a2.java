package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.TopContributionView;
import com.yy.hiyo.bbs.bussiness.videolist.RankingListView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class a2 implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYTextView B;

    @NonNull
    public final YYView C;

    @NonNull
    public final YYImageView D;

    @NonNull
    public final YYImageView E;

    @NonNull
    public final CheckedTextView F;

    @NonNull
    public final YYTextView G;

    @NonNull
    public final YYConstraintLayout H;

    @NonNull
    public final YYImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYTextView f914J;

    @NonNull
    public final YYView K;

    @NonNull
    public final YYImageView L;

    @NonNull
    public final YYTextView M;

    @NonNull
    public final YYToolBar N;

    @NonNull
    public final TopContributionView O;

    @NonNull
    public final YYViewPager P;

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final AppBarLayout c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final CollapsingToolbarLayout i;

    @NonNull
    public final CommonStatusLayout j;

    @NonNull
    public final YYPlaceHolderView k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final RankingListView q;

    @NonNull
    public final YYView r;

    @NonNull
    public final SlidingTabLayout s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYRelativeLayout u;

    @NonNull
    public final YYRelativeLayout v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final RoundConerImageView x;

    @NonNull
    public final CircleImageView y;

    @NonNull
    public final YYTextView z;

    private a2(@NonNull CoordinatorLayout r3, @NonNull YYTextView r4, @NonNull AppBarLayout r5, @NonNull CircleImageView r6, @NonNull CircleImageView r7, @NonNull CircleImageView r8, @NonNull YYTextView r9, @NonNull CollapsingToolbarLayout r10, @NonNull CommonStatusLayout r11, @NonNull YYPlaceHolderView r12, @NonNull YYLinearLayout r13, @NonNull RecycleImageView r14, @NonNull RecycleImageView r15, @NonNull RecycleImageView r16, @NonNull YYTextView r17, @NonNull RankingListView r18, @NonNull YYView r19, @NonNull SlidingTabLayout r20, @NonNull YYTextView r21, @NonNull YYRelativeLayout r22, @NonNull YYRelativeLayout r23, @NonNull YYTextView r24, @NonNull RoundConerImageView r25, @NonNull CircleImageView r26, @NonNull YYTextView r27, @NonNull YYTextView r28, @NonNull YYTextView r29, @NonNull YYView r30, @NonNull YYImageView r31, @NonNull YYImageView r32, @NonNull CheckedTextView r33, @NonNull YYTextView r34, @NonNull YYConstraintLayout r35, @NonNull YYImageView r36, @NonNull YYTextView r37, @NonNull YYView r38, @NonNull YYImageView r39, @NonNull YYTextView r40, @NonNull YYToolBar r41, @NonNull TopContributionView r42, @NonNull YYViewPager r43) {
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
        this.E = r32;
        this.F = r33;
        this.G = r34;
        this.H = r35;
        this.I = r36;
        this.f914J = r37;
        this.K = r38;
        this.L = r39;
        this.M = r40;
        this.N = r41;
        this.O = r42;
        this.P = r43;
    }

    @NonNull
    public static a2 a(@NonNull View r45) {
        int r1 = R.id.activityName;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.activityName);
        if (r5 == null) goto L85;
        r1 = R.id.appbarLayout;
        AppBarLayout r6 = (AppBarLayout) androidx.viewbinding.b.a(r45, R.id.appbarLayout);
        if (r6 == null) goto L85;
        r1 = R.id.avatarIv1;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r45, R.id.avatarIv1);
        if (r7 == null) goto L85;
        r1 = R.id.avatarIv2;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r45, R.id.avatarIv2);
        if (r8 == null) goto L85;
        r1 = R.id.avatarIv3;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r45, R.id.avatarIv3);
        if (r9 == null) goto L85;
        r1 = R.id.btnActivityJoin;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.btnActivityJoin);
        if (r10 == null) goto L85;
        r1 = R.id.collapToolbar;
        CollapsingToolbarLayout r11 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r45, R.id.collapToolbar);
        if (r11 == null) goto L85;
        r1 = R.id.commonStatusLayout;
        CommonStatusLayout r12 = (CommonStatusLayout) androidx.viewbinding.b.a(r45, R.id.commonStatusLayout);
        if (r12 == null) goto L85;
        r1 = R.id.contentHolder;
        YYPlaceHolderView r13 = (YYPlaceHolderView) androidx.viewbinding.b.a(r45, R.id.contentHolder);
        if (r13 == null) goto L85;
        r1 = R.id.createGroup;
        YYLinearLayout r14 = (YYLinearLayout) androidx.viewbinding.b.a(r45, R.id.createGroup);
        if (r14 == null) goto L85;
        r1 = R.id.createPostIv;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r45, R.id.createPostIv);
        if (r15 == null) goto L85;
        r1 = R.id.headAlphaBgIv;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r45, R.id.headAlphaBgIv);
        if (r16 == null) goto L85;
        r1 = R.id.headBgIv;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r45, R.id.headBgIv);
        if (r17 == null) goto L85;
        r1 = R.id.joinedCounts;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.joinedCounts);
        if (r18 == null) goto L85;
        r1 = R.id.rlvRanking;
        RankingListView r19 = (RankingListView) androidx.viewbinding.b.a(r45, R.id.rlvRanking);
        if (r19 == null) goto L85;
        r1 = R.id.tabDivider;
        YYView r20 = (YYView) androidx.viewbinding.b.a(r45, R.id.tabDivider);
        if (r20 == null) goto L85;
        r1 = R.id.tabLayout;
        SlidingTabLayout r21 = (SlidingTabLayout) androidx.viewbinding.b.a(r45, R.id.tabLayout);
        if (r21 == null) goto L85;
        r1 = R.id.tagActivityCount;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagActivityCount);
        if (r22 == null) goto L85;
        r1 = R.id.tagActivityLayout;
        YYRelativeLayout r23 = (YYRelativeLayout) androidx.viewbinding.b.a(r45, R.id.tagActivityLayout);
        if (r23 == null) goto L85;
        r1 = R.id.tagActivityLayoutNew;
        YYRelativeLayout r24 = (YYRelativeLayout) androidx.viewbinding.b.a(r45, R.id.tagActivityLayoutNew);
        if (r24 == null) goto L85;
        r1 = R.id.tagActivityName;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagActivityName);
        if (r25 == null) goto L85;
        r1 = R.id.tagCover;
        RoundConerImageView r26 = (RoundConerImageView) androidx.viewbinding.b.a(r45, R.id.tagCover);
        if (r26 == null) goto L85;
        r1 = R.id.tagCreatorAvatar;
        CircleImageView r27 = (CircleImageView) androidx.viewbinding.b.a(r45, R.id.tagCreatorAvatar);
        if (r27 == null) goto L85;
        r1 = R.id.tagCreatorDesc;
        YYTextView r28 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagCreatorDesc);
        if (r28 == null) goto L85;
        r1 = R.id.tagCreatorName;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagCreatorName);
        if (r29 == null) goto L85;
        r1 = R.id.tagDescTv;
        YYTextView r30 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagDescTv);
        if (r30 == null) goto L85;
        r1 = R.id.tagDummyTitle;
        YYView r31 = (YYView) androidx.viewbinding.b.a(r45, R.id.tagDummyTitle);
        if (r31 == null) goto L85;
        r1 = R.id.tagEditBtn;
        YYImageView r32 = (YYImageView) androidx.viewbinding.b.a(r45, R.id.tagEditBtn);
        if (r32 == null) goto L85;
        r1 = R.id.tagEditQuest;
        YYImageView r33 = (YYImageView) androidx.viewbinding.b.a(r45, R.id.tagEditQuest);
        if (r33 == null) goto L85;
        r1 = R.id.tagFollowBtn;
        CheckedTextView r34 = (CheckedTextView) androidx.viewbinding.b.a(r45, R.id.tagFollowBtn);
        if (r34 == null) goto L85;
        r1 = R.id.tagGroup;
        YYTextView r35 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagGroup);
        if (r35 == null) goto L85;
        r1 = R.id.tagInfoCl;
        YYConstraintLayout r36 = (YYConstraintLayout) androidx.viewbinding.b.a(r45, R.id.tagInfoCl);
        if (r36 == null) goto L85;
        r1 = R.id.tagMoreOption;
        YYImageView r37 = (YYImageView) androidx.viewbinding.b.a(r45, R.id.tagMoreOption);
        if (r37 == null) goto L85;
        r1 = R.id.tagPostAndFollowNum;
        YYTextView r38 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagPostAndFollowNum);
        if (r38 == null) goto L85;
        r1 = R.id.tagScrim;
        YYView r39 = (YYView) androidx.viewbinding.b.a(r45, R.id.tagScrim);
        if (r39 == null) goto L85;
        r1 = R.id.tagShareBtn;
        YYImageView r40 = (YYImageView) androidx.viewbinding.b.a(r45, R.id.tagShareBtn);
        if (r40 == null) goto L85;
        r1 = R.id.tagTitle;
        YYTextView r41 = (YYTextView) androidx.viewbinding.b.a(r45, R.id.tagTitle);
        if (r41 == null) goto L85;
        r1 = R.id.toolBar;
        YYToolBar r42 = (YYToolBar) androidx.viewbinding.b.a(r45, R.id.toolBar);
        if (r42 == null) goto L85;
        r1 = R.id.topContributionView;
        TopContributionView r43 = (TopContributionView) androidx.viewbinding.b.a(r45, R.id.topContributionView);
        if (r43 == null) goto L85;
        r1 = R.id.viewPager;
        YYViewPager r44 = (YYViewPager) androidx.viewbinding.b.a(r45, R.id.viewPager);
        if (r44 == null) goto L85;
        return new a2((CoordinatorLayout) r45, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44);
    L85:
        throw new NullPointerException("Missing required view with ID: ".concat(r45.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_tag_details_page, r3, false);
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
