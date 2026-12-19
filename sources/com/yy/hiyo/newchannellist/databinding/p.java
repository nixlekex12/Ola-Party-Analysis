package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.newchannellist.v5.listui.holder.RoomFrameView;
import com.yy.hiyo.newchannellist.v5.tag.ChannelListLabelView;
import com.yy.weight.RoundFrameLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    public final YYConstraintLayout A;

    @NonNull
    public final Guideline B;

    @NonNull
    public final YYView C;

    @NonNull
    public final Guideline D;

    @NonNull
    public final Guideline E;

    @NonNull
    public final YYView F;

    @NonNull
    public final YYView G;

    @NonNull
    public final YYView H;

    @NonNull
    public final Guideline I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYView f992J;

    @NonNull
    public final YYView K;

    @NonNull
    public final YYConstraintLayout L;

    @NonNull
    public final RoundFrameLayout M;

    @NonNull
    public final Guideline N;

    @NonNull
    public final YYTextView O;

    @NonNull
    public final AppCompatTextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final ChannelListLabelView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final RoundedImageView d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final RoomFrameView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final RoundImageView k;

    @NonNull
    public final RoundImageView l;

    @NonNull
    public final RoundImageView m;

    @NonNull
    public final RoundImageView n;

    @NonNull
    public final RoundImageView o;

    @NonNull
    public final RoundImageView p;

    @NonNull
    public final RoundImageView q;

    @NonNull
    public final RoundImageView r;

    @NonNull
    public final RoundImageView s;

    @NonNull
    public final RoundImageView t;

    @NonNull
    public final RoundImageView u;

    @NonNull
    public final RoundImageView v;

    @NonNull
    public final RoundImageView w;

    @NonNull
    public final RoundImageView x;

    @NonNull
    public final YYView y;

    @NonNull
    public final Guideline z;

    private p(@NonNull YYConstraintLayout r3, @NonNull ChannelListLabelView r4, @NonNull YYSvgaImageView r5, @NonNull RoundedImageView r6, @NonNull YYPlaceHolderView r7, @NonNull RoomFrameView r8, @NonNull RecycleImageView r9, @NonNull RoundImageView r10, @NonNull RoundImageView r11, @NonNull RoundImageView r12, @NonNull RoundImageView r13, @NonNull RoundImageView r14, @NonNull RoundImageView r15, @NonNull RoundImageView r16, @NonNull RoundImageView r17, @NonNull RoundImageView r18, @NonNull RoundImageView r19, @NonNull RoundImageView r20, @NonNull RoundImageView r21, @NonNull RoundImageView r22, @NonNull RoundImageView r23, @NonNull RoundImageView r24, @NonNull RoundImageView r25, @NonNull YYView r26, @NonNull Guideline r27, @NonNull YYConstraintLayout r28, @NonNull Guideline r29, @NonNull YYView r30, @NonNull Guideline r31, @NonNull Guideline r32, @NonNull YYView r33, @NonNull YYView r34, @NonNull YYView r35, @NonNull Guideline r36, @NonNull YYView r37, @NonNull YYView r38, @NonNull YYConstraintLayout r39, @NonNull RoundFrameLayout r40, @NonNull Guideline r41, @NonNull YYTextView r42, @NonNull AppCompatTextView r43, @NonNull TextView r44) {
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
        this.f992J = r37;
        this.K = r38;
        this.L = r39;
        this.M = r40;
        this.N = r41;
        this.O = r42;
        this.P = r43;
        this.Q = r44;
    }

    @NonNull
    public static p a(@NonNull View r46) {
        int r1 = R.id.channelListLabelManager;
        ChannelListLabelView r5 = (ChannelListLabelView) androidx.viewbinding.b.a(r46, R.id.channelListLabelManager);
        if (r5 == null) goto L87;
        r1 = R.id.coverSvga;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r46, R.id.coverSvga);
        if (r6 == null) goto L87;
        r1 = R.id.coverView;
        RoundedImageView r7 = (RoundedImageView) androidx.viewbinding.b.a(r46, R.id.coverView);
        if (r7 == null) goto L87;
        r1 = R.id.empty_holder;
        YYPlaceHolderView r8 = (YYPlaceHolderView) androidx.viewbinding.b.a(r46, R.id.empty_holder);
        if (r8 == null) goto L87;
        r1 = R.id.frame;
        RoomFrameView r9 = (RoomFrameView) androidx.viewbinding.b.a(r46, R.id.frame);
        if (r9 == null) goto L87;
        r1 = R.id.ivFlag;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r46, R.id.ivFlag);
        if (r10 == null) goto L87;
        r1 = R.id.iv_header_big_one;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_big_one);
        if (r11 == null) goto L87;
        r1 = R.id.iv_header_big_only_one;
        RoundImageView r12 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_big_only_one);
        if (r12 == null) goto L87;
        r1 = R.id.iv_header_big_three;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_big_three);
        if (r13 == null) goto L87;
        r1 = R.id.iv_header_big_two;
        RoundImageView r14 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_big_two);
        if (r14 == null) goto L87;
        r1 = R.id.iv_header_more_big_five;
        RoundImageView r15 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_big_five);
        if (r15 == null) goto L87;
        r1 = R.id.iv_header_more_big_four;
        RoundImageView r16 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_big_four);
        if (r16 == null) goto L87;
        r1 = R.id.iv_header_more_small_five;
        RoundImageView r17 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_small_five);
        if (r17 == null) goto L87;
        r1 = R.id.iv_header_more_small_four;
        RoundImageView r18 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_small_four);
        if (r18 == null) goto L87;
        r1 = R.id.iv_header_more_small_one;
        RoundImageView r19 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_small_one);
        if (r19 == null) goto L87;
        r1 = R.id.iv_header_more_small_six;
        RoundImageView r20 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_small_six);
        if (r20 == null) goto L87;
        r1 = R.id.iv_header_more_small_three;
        RoundImageView r21 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_small_three);
        if (r21 == null) goto L87;
        r1 = R.id.iv_header_more_small_two;
        RoundImageView r22 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_more_small_two);
        if (r22 == null) goto L87;
        r1 = R.id.iv_header_small_four;
        RoundImageView r23 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_small_four);
        if (r23 == null) goto L87;
        r1 = R.id.iv_header_small_one;
        RoundImageView r24 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_small_one);
        if (r24 == null) goto L87;
        r1 = R.id.iv_header_small_three;
        RoundImageView r25 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_small_three);
        if (r25 == null) goto L87;
        r1 = R.id.iv_header_small_two;
        RoundImageView r26 = (RoundImageView) androidx.viewbinding.b.a(r46, R.id.iv_header_small_two);
        if (r26 == null) goto L87;
        r1 = R.id.leftGuideLine;
        YYView r27 = (YYView) androidx.viewbinding.b.a(r46, R.id.leftGuideLine);
        if (r27 == null) goto L87;
        r1 = R.id.leftMoreVLine;
        Guideline r28 = (Guideline) androidx.viewbinding.b.a(r46, R.id.leftMoreVLine);
        if (r28 == null) goto L87;
        r1 = R.id.lessAvatar;
        YYConstraintLayout r29 = (YYConstraintLayout) androidx.viewbinding.b.a(r46, R.id.lessAvatar);
        if (r29 == null) goto L87;
        r1 = R.id.midHLine;
        Guideline r30 = (Guideline) androidx.viewbinding.b.a(r46, R.id.midHLine);
        if (r30 == null) goto L87;
        r1 = R.id.midHWhiteLine;
        YYView r31 = (YYView) androidx.viewbinding.b.a(r46, R.id.midHWhiteLine);
        if (r31 == null) goto L87;
        r1 = R.id.midMoreHLine;
        Guideline r32 = (Guideline) androidx.viewbinding.b.a(r46, R.id.midMoreHLine);
        if (r32 == null) goto L87;
        r1 = R.id.midMoreVLine;
        Guideline r33 = (Guideline) androidx.viewbinding.b.a(r46, R.id.midMoreVLine);
        if (r33 == null) goto L87;
        r1 = R.id.midMoreVWhiteBottomLeftLine;
        YYView r34 = (YYView) androidx.viewbinding.b.a(r46, R.id.midMoreVWhiteBottomLeftLine);
        if (r34 == null) goto L87;
        r1 = R.id.midMoreVWhiteBottomLine;
        YYView r35 = (YYView) androidx.viewbinding.b.a(r46, R.id.midMoreVWhiteBottomLine);
        if (r35 == null) goto L87;
        r1 = R.id.midMoreVWhiteBottomRightLine;
        YYView r36 = (YYView) androidx.viewbinding.b.a(r46, R.id.midMoreVWhiteBottomRightLine);
        if (r36 == null) goto L87;
        r1 = R.id.midVLine;
        Guideline r37 = (Guideline) androidx.viewbinding.b.a(r46, R.id.midVLine);
        if (r37 == null) goto L87;
        r1 = R.id.midVWhiteBottomLine;
        YYView r38 = (YYView) androidx.viewbinding.b.a(r46, R.id.midVWhiteBottomLine);
        if (r38 == null) goto L87;
        r1 = R.id.midVWhiteTopLine;
        YYView r39 = (YYView) androidx.viewbinding.b.a(r46, R.id.midVWhiteTopLine);
        if (r39 == null) goto L87;
        r1 = R.id.moreAvatar;
        YYConstraintLayout r40 = (YYConstraintLayout) androidx.viewbinding.b.a(r46, R.id.moreAvatar);
        if (r40 == null) goto L87;
        r1 = R.id.multipleCoverContainer;
        RoundFrameLayout r41 = (RoundFrameLayout) androidx.viewbinding.b.a(r46, R.id.multipleCoverContainer);
        if (r41 == null) goto L87;
        r1 = R.id.rightMoreVLine;
        Guideline r42 = (Guideline) androidx.viewbinding.b.a(r46, R.id.rightMoreVLine);
        if (r42 == null) goto L87;
        r1 = R.id.tvOnlineCount;
        YYTextView r43 = (YYTextView) androidx.viewbinding.b.a(r46, R.id.tvOnlineCount);
        if (r43 == null) goto L87;
        r1 = R.id.tvReasion;
        AppCompatTextView r44 = (AppCompatTextView) androidx.viewbinding.b.a(r46, R.id.tvReasion);
        if (r44 == null) goto L87;
        r1 = R.id.tvRoomName;
        TextView r45 = (TextView) androidx.viewbinding.b.a(r46, R.id.tvRoomName);
        if (r45 == null) goto L87;
        return new p((YYConstraintLayout) r46, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45);
    L87:
        throw new NullPointerException("Missing required view with ID: ".concat(r46.getResources().getResourceName(r1)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_party, r3, false);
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
