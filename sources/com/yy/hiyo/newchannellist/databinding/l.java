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
import com.yy.hiyo.newchannellist.v5.listui.holder.RoomFrameView;
import com.yy.hiyo.newchannellist.v5.tag.ChannelListLabelView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final ChannelListLabelView b;

    @NonNull
    public final YYPlaceHolderView c;

    @NonNull
    public final RoomFrameView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RoundedImageView i;

    @NonNull
    public final RoundedImageView j;

    @NonNull
    public final RoundedImageView k;

    @NonNull
    public final RoundedImageView l;

    @NonNull
    public final RoundedImageView m;

    @NonNull
    public final RoundedImageView n;

    @NonNull
    public final RoundedImageView o;

    @NonNull
    public final YYView p;

    @NonNull
    public final YYConstraintLayout q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYView u;

    private l(@NonNull YYConstraintLayout r3, @NonNull ChannelListLabelView r4, @NonNull YYPlaceHolderView r5, @NonNull RoomFrameView r6, @NonNull YYView r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull RoundedImageView r10, @NonNull RoundedImageView r11, @NonNull RoundedImageView r12, @NonNull RoundedImageView r13, @NonNull RoundedImageView r14, @NonNull RoundedImageView r15, @NonNull RoundedImageView r16, @NonNull YYView r17, @NonNull YYConstraintLayout r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYView r22) {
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
    public static l a(@NonNull View r24) {
        int r1 = R.id.channelListLabelManager;
        ChannelListLabelView r5 = (ChannelListLabelView) androidx.viewbinding.b.a(r24, R.id.channelListLabelManager);
        if (r5 == null) goto L43;
        r1 = R.id.coverView;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r24, R.id.coverView);
        if (r6 == null) goto L43;
        r1 = R.id.frame;
        RoomFrameView r7 = (RoomFrameView) androidx.viewbinding.b.a(r24, R.id.frame);
        if (r7 == null) goto L43;
        r1 = R.id.hor_guide_line;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r24, R.id.hor_guide_line);
        if (r8 == null) goto L43;
        r1 = R.id.imgReasion;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.imgReasion);
        if (r9 == null) goto L43;
        r1 = R.id.ivFlag;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.ivFlag);
        if (r10 == null) goto L43;
        r1 = R.id.iv_header_big;
        RoundedImageView r11 = (RoundedImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_big);
        if (r11 == null) goto L43;
        r1 = R.id.iv_header_big_one;
        RoundedImageView r12 = (RoundedImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_big_one);
        if (r12 == null) goto L43;
        r1 = R.id.iv_header_big_two;
        RoundedImageView r13 = (RoundedImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_big_two);
        if (r13 == null) goto L43;
        r1 = R.id.iv_header_small_four;
        RoundedImageView r14 = (RoundedImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_four);
        if (r14 == null) goto L43;
        r1 = R.id.iv_header_small_one;
        RoundedImageView r15 = (RoundedImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_one);
        if (r15 == null) goto L43;
        r1 = R.id.iv_header_small_three;
        RoundedImageView r16 = (RoundedImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_three);
        if (r16 == null) goto L43;
        r1 = R.id.iv_header_small_two;
        RoundedImageView r17 = (RoundedImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_two);
        if (r17 == null) goto L43;
        r1 = R.id.leftGuideLine;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r24, R.id.leftGuideLine);
        if (r18 == null) goto L43;
        r1 = R.id.reasonLy;
        YYConstraintLayout r19 = (YYConstraintLayout) androidx.viewbinding.b.a(r24, R.id.reasonLy);
        if (r19 == null) goto L43;
        r1 = R.id.tvOnlineCount;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvOnlineCount);
        if (r20 == null) goto L43;
        r1 = R.id.tvReasion;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvReasion);
        if (r21 == null) goto L43;
        r1 = R.id.tvRoomName;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvRoomName);
        if (r22 == null) goto L43;
        r1 = R.id.vertical_guide_line;
        YYView r23 = (YYView) androidx.viewbinding.b.a(r24, R.id.vertical_guide_line);
        if (r23 == null) goto L43;
        return new l((YYConstraintLayout) r24, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r1)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_multi, r3, false);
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
