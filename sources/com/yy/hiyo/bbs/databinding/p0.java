package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.FamilyTopView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.NearByView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.QualityCommentView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.bbs.widget.ticker.DoubleClickGuideAnimView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 implements androidx.viewbinding.a {

    @NonNull
    private final DoubleClickToLikeRelativeLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final BottomView c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final DoubleClickGuideAnimView g;

    @NonNull
    public final DoubleClickToLikeRelativeLayout h;

    @NonNull
    public final YYPlaceHolderView i;

    @NonNull
    public final YYPlaceHolderView j;

    @NonNull
    public final YYPlaceHolderView k;

    @NonNull
    public final YYPlaceHolderView l;

    @NonNull
    public final c2 m;

    @NonNull
    public final NearByView n;

    @NonNull
    public final QualityCommentView o;

    @NonNull
    public final YYLinearLayout p;

    @NonNull
    public final TagViewNewStyle q;

    @NonNull
    public final TagView r;

    @NonNull
    public final YYPlaceHolderView s;

    @NonNull
    public final FamilyTopView t;

    @NonNull
    public final TopView u;

    @NonNull
    public final YYPlaceHolderView v;

    private p0(@NonNull DoubleClickToLikeRelativeLayout r3, @NonNull YYPlaceHolderView r4, @NonNull BottomView r5, @NonNull YYPlaceHolderView r6, @NonNull YYPlaceHolderView r7, @NonNull DoubleClickGuideAnimView r8, @NonNull DoubleClickToLikeRelativeLayout r9, @NonNull YYPlaceHolderView r10, @NonNull YYPlaceHolderView r11, @NonNull YYPlaceHolderView r12, @NonNull YYPlaceHolderView r13, @NonNull c2 r14, @NonNull NearByView r15, @NonNull QualityCommentView r16, @NonNull YYLinearLayout r17, @NonNull TagViewNewStyle r18, @NonNull TagView r19, @NonNull YYPlaceHolderView r20, @NonNull FamilyTopView r21, @NonNull TopView r22, @NonNull YYPlaceHolderView r23) {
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
    }

    @NonNull
    public static p0 a(@NonNull View r25) {
        int r1 = R.id.bannerSectionViewHolder;
        YYPlaceHolderView r5 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.bannerSectionViewHolder);
        if (r5 == null) goto L43;
        r1 = R.id.bottomView;
        BottomView r6 = (BottomView) androidx.viewbinding.b.a(r25, R.id.bottomView);
        if (r6 == null) goto L43;
        r1 = R.id.channelPartyViewHolder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.channelPartyViewHolder);
        if (r7 == null) goto L43;
        r1 = R.id.channelSectionViewHolder;
        YYPlaceHolderView r8 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.channelSectionViewHolder);
        if (r8 == null) goto L43;
        r1 = R.id.doubleClickGuideAnimView;
        DoubleClickGuideAnimView r9 = (DoubleClickGuideAnimView) androidx.viewbinding.b.a(r25, R.id.doubleClickGuideAnimView);
        if (r9 == null) goto L43;
        DoubleClickToLikeRelativeLayout r10 = (DoubleClickToLikeRelativeLayout) r25;
        r1 = R.id.familyPartyViewHolder;
        YYPlaceHolderView r11 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.familyPartyViewHolder);
        if (r11 == null) goto L43;
        r1 = R.id.imageSectionViewHolder;
        YYPlaceHolderView r12 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.imageSectionViewHolder);
        if (r12 == null) goto L43;
        r1 = R.id.imageVideoSectionViewHolder;
        YYPlaceHolderView r13 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.imageVideoSectionViewHolder);
        if (r13 == null) goto L43;
        r1 = R.id.ktvSectionViewHolder;
        YYPlaceHolderView r14 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.ktvSectionViewHolder);
        if (r14 == null) goto L43;
        r1 = R.id.layoutCover;
        View r2 = androidx.viewbinding.b.a(r25, R.id.layoutCover);
        if (r2 == null) goto L43;
        c2 r15 = c2.a(r2);
        r1 = R.id.lcpiv_nearby;
        NearByView r16 = (NearByView) androidx.viewbinding.b.a(r25, R.id.lcpiv_nearby);
        if (r16 == null) goto L43;
        r1 = R.id.quality_comment_view;
        QualityCommentView r17 = (QualityCommentView) androidx.viewbinding.b.a(r25, R.id.quality_comment_view);
        if (r17 == null) goto L43;
        r1 = R.id.rootView;
        YYLinearLayout r18 = (YYLinearLayout) androidx.viewbinding.b.a(r25, R.id.rootView);
        if (r18 == null) goto L43;
        r1 = R.id.tagNewStyleView;
        TagViewNewStyle r19 = (TagViewNewStyle) androidx.viewbinding.b.a(r25, R.id.tagNewStyleView);
        if (r19 == null) goto L43;
        r1 = R.id.tagView;
        TagView r20 = (TagView) androidx.viewbinding.b.a(r25, R.id.tagView);
        if (r20 == null) goto L43;
        r1 = R.id.textSectionViewHolder;
        YYPlaceHolderView r21 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.textSectionViewHolder);
        if (r21 == null) goto L43;
        r1 = R.id.topFamilyView;
        FamilyTopView r22 = (FamilyTopView) androidx.viewbinding.b.a(r25, R.id.topFamilyView);
        if (r22 == null) goto L43;
        r1 = R.id.topView;
        TopView r23 = (TopView) androidx.viewbinding.b.a(r25, R.id.topView);
        if (r23 == null) goto L43;
        r1 = R.id.videoSectionViewHolder;
        YYPlaceHolderView r24 = (YYPlaceHolderView) androidx.viewbinding.b.a(r25, R.id.videoSectionViewHolder);
        if (r24 == null) goto L43;
        return new p0(r10, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r25.getResources().getResourceName(r1)));
    }

    @NonNull
    public static p0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_common_post_item_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public DoubleClickToLikeRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
