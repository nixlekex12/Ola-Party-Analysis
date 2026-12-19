package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.newchannellist.v5.listui.cover.mediaguide.VideoContainerView;
import com.yy.hiyo.newchannellist.v5.listui.holder.RoomFrameView;
import com.yy.hiyo.newchannellist.v5.tag.ChannelListLabelView;
import com.yy.hiyo.newchannellist.v5.tag.RecommendTagView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final ChannelListLabelView b;

    @NonNull
    public final RoundedImageView c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final RoomFrameView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final VideoContainerView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final RecommendTagView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private k(@NonNull YYConstraintLayout r1, @NonNull ChannelListLabelView r2, @NonNull RoundedImageView r3, @NonNull YYPlaceHolderView r4, @NonNull RoomFrameView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYView r8, @NonNull VideoContainerView r9, @NonNull YYConstraintLayout r10, @NonNull RecommendTagView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
        this.o = r14;
    }

    @NonNull
    public static k a(@NonNull View r18) {
        int r1 = R.id.channelListLabelManager;
        ChannelListLabelView r5 = (ChannelListLabelView) androidx.viewbinding.b.a(r18, R.id.channelListLabelManager);
        if (r5 == null) goto L31;
        r1 = R.id.coverView;
        RoundedImageView r6 = (RoundedImageView) androidx.viewbinding.b.a(r18, R.id.coverView);
        if (r6 == null) goto L31;
        r1 = R.id.empty_holder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r18, R.id.empty_holder);
        if (r7 == null) goto L31;
        r1 = R.id.frame;
        RoomFrameView r8 = (RoomFrameView) androidx.viewbinding.b.a(r18, R.id.frame);
        if (r8 == null) goto L31;
        r1 = R.id.imgReasion;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.imgReasion);
        if (r9 == null) goto L31;
        r1 = R.id.ivFlag;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.ivFlag);
        if (r10 == null) goto L31;
        r1 = R.id.leftGuideLine;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r18, R.id.leftGuideLine);
        if (r11 == null) goto L31;
        r1 = R.id.mPlayerContainer;
        VideoContainerView r12 = (VideoContainerView) androidx.viewbinding.b.a(r18, R.id.mPlayerContainer);
        if (r12 == null) goto L31;
        r1 = R.id.reasonLy;
        YYConstraintLayout r13 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.reasonLy);
        if (r13 == null) goto L31;
        r1 = R.id.top_left_tag;
        RecommendTagView r14 = (RecommendTagView) androidx.viewbinding.b.a(r18, R.id.top_left_tag);
        if (r14 == null) goto L31;
        r1 = R.id.tvOnlineCount;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvOnlineCount);
        if (r15 == null) goto L31;
        r1 = R.id.tvReasion;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvReasion);
        if (r16 == null) goto L31;
        r1 = R.id.tvRoomName;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvRoomName);
        if (r17 == null) goto L31;
        return new k((YYConstraintLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_live, r3, false);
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
