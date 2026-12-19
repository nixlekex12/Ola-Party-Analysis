package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final YYView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final HeadFrameImageView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYImageView p;

    @NonNull
    public final YYImageView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYImageView v;

    @NonNull
    public final YYImageView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    private c(@NonNull YYConstraintLayout r3, @NonNull Barrier r4, @NonNull YYView r5, @NonNull RecycleImageView r6, @NonNull YYView r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull YYImageView r10, @NonNull YYTextView r11, @NonNull YYView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull HeadFrameImageView r15, @NonNull YYTextView r16, @NonNull YYImageView r17, @NonNull YYImageView r18, @NonNull YYTextView r19, @NonNull YYView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull YYImageView r23, @NonNull YYImageView r24, @NonNull YYTextView r25, @NonNull YYTextView r26) {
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
    }

    @NonNull
    public static c a(@NonNull View r28) {
        int r1 = R.id.barrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r28, R.id.barrier);
        if (r5 == null) goto L51;
        r1 = R.id.bgDefault;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r28, R.id.bgDefault);
        if (r6 == null) goto L51;
        r1 = R.id.bgImg;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r28, R.id.bgImg);
        if (r7 == null) goto L51;
        r1 = R.id.bottomLine;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r28, R.id.bottomLine);
        if (r8 == null) goto L51;
        r1 = R.id.closeBg;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.closeBg);
        if (r9 == null) goto L51;
        r1 = R.id.closeGameImg;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.closeGameImg);
        if (r10 == null) goto L51;
        r1 = R.id.closeImg;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.closeImg);
        if (r11 == null) goto L51;
        r1 = R.id.closeTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.closeTv);
        if (r12 == null) goto L51;
        r1 = R.id.groupBg;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r28, R.id.groupBg);
        if (r13 == null) goto L51;
        r1 = R.id.groupTitleTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.groupTitleTv);
        if (r14 == null) goto L51;
        r1 = R.id.groupTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.groupTv);
        if (r15 == null) goto L51;
        r1 = R.id.headImg;
        HeadFrameImageView r16 = (HeadFrameImageView) androidx.viewbinding.b.a(r28, R.id.headImg);
        if (r16 == null) goto L51;
        r1 = R.id.nickTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.nickTv);
        if (r17 == null) goto L51;
        r1 = R.id.playAgainBg;
        YYImageView r18 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.playAgainBg);
        if (r18 == null) goto L51;
        r1 = R.id.playAgainImg;
        YYImageView r19 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.playAgainImg);
        if (r19 == null) goto L51;
        r1 = R.id.playAgainTv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.playAgainTv);
        if (r20 == null) goto L51;
        r1 = R.id.punishBgImg;
        YYView r21 = (YYView) androidx.viewbinding.b.a(r28, R.id.punishBgImg);
        if (r21 == null) goto L51;
        r1 = R.id.punishContentTv;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.punishContentTv);
        if (r22 == null) goto L51;
        r1 = R.id.punishTitleTv;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.punishTitleTv);
        if (r23 == null) goto L51;
        r1 = R.id.punishTvBg;
        YYImageView r24 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.punishTvBg);
        if (r24 == null) goto L51;
        r1 = R.id.rankImg;
        YYImageView r25 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.rankImg);
        if (r25 == null) goto L51;
        r1 = R.id.resultTitleTv;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.resultTitleTv);
        if (r26 == null) goto L51;
        r1 = R.id.titleTv;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.titleTv);
        if (r27 == null) goto L51;
        return new c((YYConstraintLayout) r28, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r28.getResources().getResourceName(r1)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bomb_result_view, r3, false);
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
