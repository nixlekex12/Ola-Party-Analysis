package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.plugintools.throwthunder.ui.ThrowThunderSeatAnimView;

/* JADX INFO: loaded from: classes9.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final ThrowThunderSeatAnimView h;

    @NonNull
    public final HeadFrameImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final q l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYImageView s;

    @NonNull
    public final Space t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYConstraintLayout v;

    @NonNull
    public final YYImageView w;

    @NonNull
    public final YYTextView x;

    private p(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull ThrowThunderSeatAnimView r9, @NonNull HeadFrameImageView r10, @NonNull YYImageView r11, @NonNull YYTextView r12, @NonNull q r13, @NonNull YYImageView r14, @NonNull YYImageView r15, @NonNull YYTextView r16, @NonNull YYView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYImageView r20, @NonNull Space r21, @NonNull YYTextView r22, @NonNull YYConstraintLayout r23, @NonNull YYImageView r24, @NonNull YYTextView r25) {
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
    }

    @NonNull
    public static p a(@NonNull View r27) {
        int r1 = R.id.bgImg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.bgImg);
        if (r5 == null) goto L49;
        r1 = R.id.closeBg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.closeBg);
        if (r6 == null) goto L49;
        r1 = R.id.closeImg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.closeImg);
        if (r7 == null) goto L49;
        r1 = R.id.closeTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.closeTv);
        if (r8 == null) goto L49;
        r1 = R.id.contentOneTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.contentOneTv);
        if (r9 == null) goto L49;
        r1 = R.id.headAnimView;
        ThrowThunderSeatAnimView r10 = (ThrowThunderSeatAnimView) androidx.viewbinding.b.a(r27, R.id.headAnimView);
        if (r10 == null) goto L49;
        r1 = R.id.headImg;
        HeadFrameImageView r11 = (HeadFrameImageView) androidx.viewbinding.b.a(r27, R.id.headImg);
        if (r11 == null) goto L49;
        r1 = R.id.leftImg;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.leftImg);
        if (r12 == null) goto L49;
        r1 = R.id.nickTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.nickTv);
        if (r13 == null) goto L49;
        r1 = R.id.operateRankLy;
        View r2 = androidx.viewbinding.b.a(r27, R.id.operateRankLy);
        if (r2 == null) goto L49;
        q r14 = q.a(r2);
        r1 = R.id.playAgainBg;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.playAgainBg);
        if (r15 == null) goto L49;
        r1 = R.id.playAgainImg;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.playAgainImg);
        if (r16 == null) goto L49;
        r1 = R.id.playAgainTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.playAgainTv);
        if (r17 == null) goto L49;
        r1 = R.id.punishBg;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r27, R.id.punishBg);
        if (r18 == null) goto L49;
        r1 = R.id.punishHelpCharmTv;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.punishHelpCharmTv);
        if (r19 == null) goto L49;
        r1 = R.id.punishHelpTv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.punishHelpTv);
        if (r20 == null) goto L49;
        r1 = R.id.punishSendGiftIv;
        YYImageView r21 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.punishSendGiftIv);
        if (r21 == null) goto L49;
        r1 = R.id.punish_space;
        Space r22 = (Space) androidx.viewbinding.b.a(r27, R.id.punish_space);
        if (r22 == null) goto L49;
        r1 = R.id.punishTv;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.punishTv);
        if (r23 == null) goto L49;
        r1 = R.id.punishUserLy;
        YYConstraintLayout r24 = (YYConstraintLayout) androidx.viewbinding.b.a(r27, R.id.punishUserLy);
        if (r24 == null) goto L49;
        r1 = R.id.rightImg;
        YYImageView r25 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.rightImg);
        if (r25 == null) goto L49;
        r1 = R.id.titleTv;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.titleTv);
        if (r26 == null) goto L49;
        return new p((YYConstraintLayout) r27, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    L49:
        throw new NullPointerException("Missing required view with ID: ".concat(r27.getResources().getResourceName(r1)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_throw_thunder_operate_panel, r3, false);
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
