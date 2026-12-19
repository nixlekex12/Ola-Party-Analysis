package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.bbs.bussiness.common.LiveRoomStreamCardView;
import com.yy.hiyo.bbs.bussiness.common.RoomCardView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.FamilyGroupView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.NewPostDetailBottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewPostDetail;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BannerSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ChannelPartySectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.FamilyPartySectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPagerSectionViewNew;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.KtvSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.TextSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionViewV1;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.bbs.widget.ticker.DoubleClickGuideAnimView;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 implements androidx.viewbinding.a {

    @NonNull
    private final DoubleClickToLikeRelativeLayout a;

    @NonNull
    public final BannerSectionView b;

    @NonNull
    public final NewPostDetailBottomView c;

    @NonNull
    public final ChannelPartySectionView d;

    @NonNull
    public final DoubleClickGuideAnimView f;

    @NonNull
    public final DoubleClickToLikeRelativeLayout g;

    @NonNull
    public final FamilyGroupView h;

    @NonNull
    public final FamilyPartySectionView i;

    @NonNull
    public final ImageListViewPagerSectionViewNew j;

    @NonNull
    public final KtvSectionView k;

    @NonNull
    public final c2 l;

    @NonNull
    public final YYRelativeLayout m;

    @NonNull
    public final YYLinearLayout n;

    @NonNull
    public final RoomCardView o;

    @NonNull
    public final LiveRoomStreamCardView p;

    @NonNull
    public final TagViewPostDetail q;

    @NonNull
    public final TagView r;

    @NonNull
    public final TextSectionView s;

    @NonNull
    public final VideoSectionViewV1 t;

    private o0(@NonNull DoubleClickToLikeRelativeLayout r3, @NonNull BannerSectionView r4, @NonNull NewPostDetailBottomView r5, @NonNull ChannelPartySectionView r6, @NonNull DoubleClickGuideAnimView r7, @NonNull DoubleClickToLikeRelativeLayout r8, @NonNull FamilyGroupView r9, @NonNull FamilyPartySectionView r10, @NonNull ImageListViewPagerSectionViewNew r11, @NonNull KtvSectionView r12, @NonNull c2 r13, @NonNull YYRelativeLayout r14, @NonNull YYLinearLayout r15, @NonNull RoomCardView r16, @NonNull LiveRoomStreamCardView r17, @NonNull TagViewPostDetail r18, @NonNull TagView r19, @NonNull TextSectionView r20, @NonNull VideoSectionViewV1 r21) {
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
    }

    @NonNull
    public static o0 a(@NonNull View r23) {
        int r1 = R.id.bannerSectionView;
        BannerSectionView r5 = (BannerSectionView) androidx.viewbinding.b.a(r23, R.id.bannerSectionView);
        if (r5 == null) goto L39;
        r1 = R.id.bottomV1;
        NewPostDetailBottomView r6 = (NewPostDetailBottomView) androidx.viewbinding.b.a(r23, R.id.bottomV1);
        if (r6 == null) goto L39;
        r1 = R.id.channelPartySectionView;
        ChannelPartySectionView r7 = (ChannelPartySectionView) androidx.viewbinding.b.a(r23, R.id.channelPartySectionView);
        if (r7 == null) goto L39;
        r1 = R.id.doubleClickGuideAnimView;
        DoubleClickGuideAnimView r8 = (DoubleClickGuideAnimView) androidx.viewbinding.b.a(r23, R.id.doubleClickGuideAnimView);
        if (r8 == null) goto L39;
        DoubleClickToLikeRelativeLayout r9 = (DoubleClickToLikeRelativeLayout) r23;
        r1 = R.id.familyGroupView;
        FamilyGroupView r10 = (FamilyGroupView) androidx.viewbinding.b.a(r23, R.id.familyGroupView);
        if (r10 == null) goto L39;
        r1 = R.id.familyPartySectionView;
        FamilyPartySectionView r11 = (FamilyPartySectionView) androidx.viewbinding.b.a(r23, R.id.familyPartySectionView);
        if (r11 == null) goto L39;
        r1 = R.id.imageListViewPagerSectionView;
        ImageListViewPagerSectionViewNew r12 = (ImageListViewPagerSectionViewNew) androidx.viewbinding.b.a(r23, R.id.imageListViewPagerSectionView);
        if (r12 == null) goto L39;
        r1 = R.id.ktvSectionView;
        KtvSectionView r13 = (KtvSectionView) androidx.viewbinding.b.a(r23, R.id.ktvSectionView);
        if (r13 == null) goto L39;
        r1 = R.id.layoutCover;
        View r2 = androidx.viewbinding.b.a(r23, R.id.layoutCover);
        if (r2 == null) goto L39;
        c2 r14 = c2.a(r2);
        r1 = R.id.rl_viewpager;
        YYRelativeLayout r15 = (YYRelativeLayout) androidx.viewbinding.b.a(r23, R.id.rl_viewpager);
        if (r15 == null) goto L39;
        r1 = R.id.rootView;
        YYLinearLayout r16 = (YYLinearLayout) androidx.viewbinding.b.a(r23, R.id.rootView);
        if (r16 == null) goto L39;
        r1 = R.id.shared_channel_section;
        RoomCardView r17 = (RoomCardView) androidx.viewbinding.b.a(r23, R.id.shared_channel_section);
        if (r17 == null) goto L39;
        r1 = R.id.shared_live_channel_section;
        LiveRoomStreamCardView r18 = (LiveRoomStreamCardView) androidx.viewbinding.b.a(r23, R.id.shared_live_channel_section);
        if (r18 == null) goto L39;
        r1 = R.id.tagNewStyleView;
        TagViewPostDetail r19 = (TagViewPostDetail) androidx.viewbinding.b.a(r23, R.id.tagNewStyleView);
        if (r19 == null) goto L39;
        r1 = R.id.tagView;
        TagView r20 = (TagView) androidx.viewbinding.b.a(r23, R.id.tagView);
        if (r20 == null) goto L39;
        r1 = R.id.textSectionView;
        TextSectionView r21 = (TextSectionView) androidx.viewbinding.b.a(r23, R.id.textSectionView);
        if (r21 == null) goto L39;
        r1 = R.id.videoSectionView;
        VideoSectionViewV1 r22 = (VideoSectionViewV1) androidx.viewbinding.b.a(r23, R.id.videoSectionView);
        if (r22 == null) goto L39;
        return new o0(r9, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_common_post_item_detail, r3, false);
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
