package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.BbsDetailRecyclerView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.PostDetailBottomView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.PostDetailTopAnimationView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.widget.PostDetailGuideView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final PostDetailBottomView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYFrameLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final PostDetailTopAnimationView k;

    @NonNull
    public final TopView l;

    @NonNull
    public final TopView m;

    @NonNull
    public final TopView n;

    @NonNull
    public final PostDetailGuideView o;

    @NonNull
    public final BbsDetailRecyclerView p;

    @NonNull
    public final CommonStatusLayout q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    private j1(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull SmartRefreshLayout r5, @NonNull PostDetailBottomView r6, @NonNull RecycleImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYFrameLayout r9, @NonNull YYTextView r10, @NonNull YYView r11, @NonNull PostDetailTopAnimationView r12, @NonNull TopView r13, @NonNull TopView r14, @NonNull TopView r15, @NonNull PostDetailGuideView r16, @NonNull BbsDetailRecyclerView r17, @NonNull CommonStatusLayout r18, @NonNull YYTextView r19, @NonNull YYTextView r20) {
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
    public static j1 a(@NonNull View r22) {
        int r1 = R.id.backIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.backIv);
        if (r5 == null) goto L37;
        r1 = R.id.lyRefresh;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r22, R.id.lyRefresh);
        if (r6 == null) goto L37;
        r1 = R.id.postDetailBottomView;
        PostDetailBottomView r7 = (PostDetailBottomView) androidx.viewbinding.b.a(r22, R.id.postDetailBottomView);
        if (r7 == null) goto L37;
        r1 = R.id.postDetailMore;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.postDetailMore);
        if (r8 == null) goto L37;
        YYConstraintLayout r9 = (YYConstraintLayout) r22;
        r1 = R.id.postDetailShadowTop;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.postDetailShadowTop);
        if (r10 == null) goto L37;
        r1 = R.id.postDetailSlideUpGuideTips;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.postDetailSlideUpGuideTips);
        if (r11 == null) goto L37;
        r1 = R.id.postDetailStatusBar;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r22, R.id.postDetailStatusBar);
        if (r12 == null) goto L37;
        r1 = R.id.postDetailTopView;
        PostDetailTopAnimationView r13 = (PostDetailTopAnimationView) androidx.viewbinding.b.a(r22, R.id.postDetailTopView);
        if (r13 == null) goto L37;
        r1 = R.id.postDetailTopViewCur;
        TopView r14 = (TopView) androidx.viewbinding.b.a(r22, R.id.postDetailTopViewCur);
        if (r14 == null) goto L37;
        r1 = R.id.postDetailTopViewNext;
        TopView r15 = (TopView) androidx.viewbinding.b.a(r22, R.id.postDetailTopViewNext);
        if (r15 == null) goto L37;
        r1 = R.id.postDetailTopViewPre;
        TopView r16 = (TopView) androidx.viewbinding.b.a(r22, R.id.postDetailTopViewPre);
        if (r16 == null) goto L37;
        r1 = R.id.postGuideView;
        PostDetailGuideView r17 = (PostDetailGuideView) androidx.viewbinding.b.a(r22, R.id.postGuideView);
        if (r17 == null) goto L37;
        r1 = R.id.postRecycleView;
        BbsDetailRecyclerView r18 = (BbsDetailRecyclerView) androidx.viewbinding.b.a(r22, R.id.postRecycleView);
        if (r18 == null) goto L37;
        r1 = R.id.statusLayout;
        CommonStatusLayout r19 = (CommonStatusLayout) androidx.viewbinding.b.a(r22, R.id.statusLayout);
        if (r19 == null) goto L37;
        r1 = R.id.tv_tag_view;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_tag_view);
        if (r20 == null) goto L37;
        r1 = R.id.tv_tag_view2;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_tag_view2);
        if (r21 == null) goto L37;
        return new j1(r9, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static j1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_post_detail_v2, r3, false);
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
