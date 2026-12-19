package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.comment.ExplicitCommentListView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.BbsDetailScrollView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.NewPostDetailBottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BannerSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPagerSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.KtvSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.TextSectionView;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 implements androidx.viewbinding.a {

    @NonNull
    private final BbsDetailScrollView a;

    @NonNull
    public final BannerSectionView b;

    @NonNull
    public final DoubleClickToLikeRelativeLayout c;

    @NonNull
    public final ExplicitCommentListView d;

    @NonNull
    public final ImageListViewPagerSectionView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final KtvSectionView h;

    @NonNull
    public final NewPostDetailBottomView i;

    @NonNull
    public final BbsDetailScrollView j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final TagViewNewStyle l;

    @NonNull
    public final TagView m;

    @NonNull
    public final TextSectionView n;

    private h1(@NonNull BbsDetailScrollView r1, @NonNull BannerSectionView r2, @NonNull DoubleClickToLikeRelativeLayout r3, @NonNull ExplicitCommentListView r4, @NonNull ImageListViewPagerSectionView r5, @NonNull YYView r6, @NonNull KtvSectionView r7, @NonNull NewPostDetailBottomView r8, @NonNull BbsDetailScrollView r9, @NonNull YYLinearLayout r10, @NonNull TagViewNewStyle r11, @NonNull TagView r12, @NonNull TextSectionView r13) {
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
        this.l = r11;
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static h1 a(@NonNull View r17) {
        int r1 = R.id.bannerSectionView;
        BannerSectionView r5 = (BannerSectionView) androidx.viewbinding.b.a(r17, R.id.bannerSectionView);
        if (r5 == null) goto L27;
        r1 = R.id.doubleClickLayout;
        DoubleClickToLikeRelativeLayout r6 = (DoubleClickToLikeRelativeLayout) androidx.viewbinding.b.a(r17, R.id.doubleClickLayout);
        if (r6 == null) goto L27;
        r1 = R.id.explicitCommentList;
        ExplicitCommentListView r7 = (ExplicitCommentListView) androidx.viewbinding.b.a(r17, R.id.explicitCommentList);
        if (r7 == null) goto L27;
        r1 = R.id.imageListViewPagerSectionView;
        ImageListViewPagerSectionView r8 = (ImageListViewPagerSectionView) androidx.viewbinding.b.a(r17, R.id.imageListViewPagerSectionView);
        if (r8 == null) goto L27;
        r1 = R.id.itemBlank;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r17, R.id.itemBlank);
        if (r9 == null) goto L27;
        r1 = R.id.ktvSectionView;
        KtvSectionView r10 = (KtvSectionView) androidx.viewbinding.b.a(r17, R.id.ktvSectionView);
        if (r10 == null) goto L27;
        r1 = R.id.postDetailBottom;
        NewPostDetailBottomView r11 = (NewPostDetailBottomView) androidx.viewbinding.b.a(r17, R.id.postDetailBottom);
        if (r11 == null) goto L27;
        BbsDetailScrollView r12 = (BbsDetailScrollView) r17;
        r1 = R.id.postDetailRootContainer;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.postDetailRootContainer);
        if (r13 == null) goto L27;
        r1 = R.id.tagNewStyleView;
        TagViewNewStyle r14 = (TagViewNewStyle) androidx.viewbinding.b.a(r17, R.id.tagNewStyleView);
        if (r14 == null) goto L27;
        r1 = R.id.tagView;
        TagView r15 = (TagView) androidx.viewbinding.b.a(r17, R.id.tagView);
        if (r15 == null) goto L27;
        r1 = R.id.textSectionView;
        TextSectionView r16 = (TextSectionView) androidx.viewbinding.b.a(r17, R.id.textSectionView);
        if (r16 == null) goto L27;
        return new h1(r12, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_post_detail_item_normal, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BbsDetailScrollView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
