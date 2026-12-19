package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final Guideline n;

    @NonNull
    public final YYView o;

    @NonNull
    public final YYView p;

    @NonNull
    public final Guideline q;

    @NonNull
    public final YYView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    private f(@NonNull YYConstraintLayout r3, @NonNull RoundImageView r4, @NonNull RoundImageView r5, @NonNull RoundImageView r6, @NonNull RoundImageView r7, @NonNull RoundImageView r8, @NonNull RoundImageView r9, @NonNull RoundImageView r10, @NonNull YYImageView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull YYImageView r14, @NonNull Guideline r15, @NonNull YYView r16, @NonNull YYView r17, @NonNull Guideline r18, @NonNull YYView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22) {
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
    public static f a(@NonNull View r24) {
        int r1 = R.id.iv_card_bg;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.iv_card_bg);
        if (r5 == null) goto L43;
        r1 = R.id.iv_header_big_one;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_big_one);
        if (r6 == null) goto L43;
        r1 = R.id.iv_header_big_two;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_big_two);
        if (r7 == null) goto L43;
        r1 = R.id.iv_header_small_four;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_four);
        if (r8 == null) goto L43;
        r1 = R.id.iv_header_small_one;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_one);
        if (r9 == null) goto L43;
        r1 = R.id.iv_header_small_three;
        RoundImageView r10 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_three);
        if (r10 == null) goto L43;
        r1 = R.id.iv_header_small_two;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.iv_header_small_two);
        if (r11 == null) goto L43;
        r1 = R.id.iv_im_bg;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.iv_im_bg);
        if (r12 == null) goto L43;
        r1 = R.id.iv_make_friend_icon;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.iv_make_friend_icon);
        if (r13 == null) goto L43;
        r1 = R.id.iv_make_friend_more_icon;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.iv_make_friend_more_icon);
        if (r14 == null) goto L43;
        r1 = R.id.ivVideoIconBg;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivVideoIconBg);
        if (r15 == null) goto L43;
        r1 = R.id.midHLine;
        Guideline r16 = (Guideline) androidx.viewbinding.b.a(r24, R.id.midHLine);
        if (r16 == null) goto L43;
        r1 = R.id.midHWhiteLeftLine;
        YYView r17 = (YYView) androidx.viewbinding.b.a(r24, R.id.midHWhiteLeftLine);
        if (r17 == null) goto L43;
        r1 = R.id.midHWhiteRightLine;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r24, R.id.midHWhiteRightLine);
        if (r18 == null) goto L43;
        r1 = R.id.midVLine;
        Guideline r19 = (Guideline) androidx.viewbinding.b.a(r24, R.id.midVLine);
        if (r19 == null) goto L43;
        r1 = R.id.midVWhiteLine;
        YYView r20 = (YYView) androidx.viewbinding.b.a(r24, R.id.midVWhiteLine);
        if (r20 == null) goto L43;
        r1 = R.id.tv_join_tip;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_join_tip);
        if (r21 == null) goto L43;
        r1 = R.id.tv_player_num;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_player_num);
        if (r22 == null) goto L43;
        r1 = R.id.tv_room_name;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_room_name);
        if (r23 == null) goto L43;
        return new f((YYConstraintLayout) r24, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r1)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_group_multi_video_room_item, r3, false);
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
