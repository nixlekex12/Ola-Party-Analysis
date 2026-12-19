package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.bussiness.videolist.RankingListView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class t3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final Barrier c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final y2 g;

    @NonNull
    public final Group h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final RoundConerImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final RankingListView o;

    @NonNull
    public final YYRecyclerView p;

    @NonNull
    public final SmartRefreshLayout q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    private t3(@NonNull YYConstraintLayout r3, @NonNull Barrier r4, @NonNull Barrier r5, @NonNull CircleImageView r6, @NonNull CommonStatusLayout r7, @NonNull y2 r8, @NonNull Group r9, @NonNull YYImageView r10, @NonNull RecycleImageView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull RoundConerImageView r14, @NonNull RecycleImageView r15, @NonNull RankingListView r16, @NonNull YYRecyclerView r17, @NonNull SmartRefreshLayout r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22) {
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
    }

    @NonNull
    public static t3 a(@NonNull View r24) {
        int r1 = R.id.barrierAvatarBottom;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r24, R.id.barrierAvatarBottom);
        if (r5 == null) goto L43;
        r1 = R.id.barrierAvatarTop;
        Barrier r6 = (Barrier) androidx.viewbinding.b.a(r24, R.id.barrierAvatarTop);
        if (r6 == null) goto L43;
        r1 = R.id.civCircleAvatar;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r24, R.id.civCircleAvatar);
        if (r7 == null) goto L43;
        r1 = R.id.cslStatus;
        CommonStatusLayout r8 = (CommonStatusLayout) androidx.viewbinding.b.a(r24, R.id.cslStatus);
        if (r8 == null) goto L43;
        r1 = R.id.downloadLoading;
        View r2 = androidx.viewbinding.b.a(r24, R.id.downloadLoading);
        if (r2 == null) goto L43;
        y2 r9 = y2.a(r2);
        r1 = R.id.groupSquareAvatar;
        Group r10 = (Group) androidx.viewbinding.b.a(r24, R.id.groupSquareAvatar);
        if (r10 == null) goto L43;
        r1 = R.id.ivBack;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivBack);
        if (r11 == null) goto L43;
        r1 = R.id.ivHeaderBg;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.ivHeaderBg);
        if (r12 == null) goto L43;
        r1 = R.id.ivShare;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivShare);
        if (r13 == null) goto L43;
        r1 = R.id.ivTag;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivTag);
        if (r14 == null) goto L43;
        r1 = R.id.rcivSquareAvatar;
        RoundConerImageView r15 = (RoundConerImageView) androidx.viewbinding.b.a(r24, R.id.rcivSquareAvatar);
        if (r15 == null) goto L43;
        r1 = R.id.rivGameIcon;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.rivGameIcon);
        if (r16 == null) goto L43;
        r1 = R.id.rlvRanking;
        RankingListView r17 = (RankingListView) androidx.viewbinding.b.a(r24, R.id.rlvRanking);
        if (r17 == null) goto L43;
        r1 = R.id.rvVideoList;
        YYRecyclerView r18 = (YYRecyclerView) androidx.viewbinding.b.a(r24, R.id.rvVideoList);
        if (r18 == null) goto L43;
        r1 = R.id.srlRefresh;
        SmartRefreshLayout r19 = (SmartRefreshLayout) androidx.viewbinding.b.a(r24, R.id.srlRefresh);
        if (r19 == null) goto L43;
        r1 = R.id.tvBtn;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvBtn);
        if (r20 == null) goto L43;
        r1 = R.id.tvDesc;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvDesc);
        if (r21 == null) goto L43;
        r1 = R.id.tvTag;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvTag);
        if (r22 == null) goto L43;
        r1 = R.id.tvTitle;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvTitle);
        if (r23 == null) goto L43;
        return new t3((YYConstraintLayout) r24, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r1)));
    }

    @NonNull
    public static t3 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static t3 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_video_list, r3, false);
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
