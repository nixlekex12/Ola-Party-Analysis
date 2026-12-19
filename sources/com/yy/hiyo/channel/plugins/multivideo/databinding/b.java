package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RoundImageView h;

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
    public final Guideline o;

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

    private b(@NonNull YYConstraintLayout r3, @NonNull Guideline r4, @NonNull YYView r5, @NonNull YYView r6, @NonNull RoundImageView r7, @NonNull RoundImageView r8, @NonNull RoundImageView r9, @NonNull RoundImageView r10, @NonNull RoundImageView r11, @NonNull RoundImageView r12, @NonNull RoundImageView r13, @NonNull RoundImageView r14, @NonNull RoundImageView r15, @NonNull Guideline r16, @NonNull YYView r17, @NonNull Guideline r18, @NonNull YYView r19, @NonNull YYTextView r20, @NonNull YYTextView r21) {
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
    public static b a(@NonNull View r23) {
        int r1 = R.id.bottomHLine;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r23, R.id.bottomHLine);
        if (r5 == null) goto L41;
        r1 = R.id.bottomHWhiteLeftLine;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r23, R.id.bottomHWhiteLeftLine);
        if (r6 == null) goto L41;
        r1 = R.id.bottomHWhiteRightLine;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r23, R.id.bottomHWhiteRightLine);
        if (r7 == null) goto L41;
        r1 = R.id.iv_card_bg;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_card_bg);
        if (r8 == null) goto L41;
        r1 = R.id.iv_header_big_six;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_header_big_six);
        if (r9 == null) goto L41;
        r1 = R.id.iv_header_small_five;
        RoundImageView r10 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_header_small_five);
        if (r10 == null) goto L41;
        r1 = R.id.iv_header_small_four;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_header_small_four);
        if (r11 == null) goto L41;
        r1 = R.id.iv_header_small_one;
        RoundImageView r12 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_header_small_one);
        if (r12 == null) goto L41;
        r1 = R.id.iv_header_small_six;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_header_small_six);
        if (r13 == null) goto L41;
        r1 = R.id.iv_header_small_three;
        RoundImageView r14 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_header_small_three);
        if (r14 == null) goto L41;
        r1 = R.id.iv_header_small_two;
        RoundImageView r15 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_header_small_two);
        if (r15 == null) goto L41;
        r1 = R.id.iv_im_bg;
        RoundImageView r16 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.iv_im_bg);
        if (r16 == null) goto L41;
        r1 = R.id.midVLine;
        Guideline r17 = (Guideline) androidx.viewbinding.b.a(r23, R.id.midVLine);
        if (r17 == null) goto L41;
        r1 = R.id.midVWhiteLine;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r23, R.id.midVWhiteLine);
        if (r18 == null) goto L41;
        r1 = R.id.topHLine;
        Guideline r19 = (Guideline) androidx.viewbinding.b.a(r23, R.id.topHLine);
        if (r19 == null) goto L41;
        r1 = R.id.topHWhiteLine;
        YYView r20 = (YYView) androidx.viewbinding.b.a(r23, R.id.topHWhiteLine);
        if (r20 == null) goto L41;
        r1 = R.id.tv_player_num;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_player_num);
        if (r21 == null) goto L41;
        r1 = R.id.tv_room_name;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_room_name);
        if (r22 == null) goto L41;
        return new b((YYConstraintLayout) r23, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L41:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_multi_video_room_more_player, r3, false);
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
