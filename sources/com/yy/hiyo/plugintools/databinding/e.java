package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements androidx.viewbinding.a {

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
    public final HeadFrameImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYImageView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYImageView s;

    @NonNull
    public final YYTextView t;

    private e(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull HeadFrameImageView r9, @NonNull YYImageView r10, @NonNull YYTextView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull YYTextView r14, @NonNull YYView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYImageView r18, @NonNull YYTextView r19, @NonNull YYImageView r20, @NonNull YYTextView r21) {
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
    public static e a(@NonNull View r23) {
        int r1 = R.id.bgImg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.bgImg);
        if (r5 == null) goto L41;
        r1 = R.id.closeBg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.closeBg);
        if (r6 == null) goto L41;
        r1 = R.id.closeImg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.closeImg);
        if (r7 == null) goto L41;
        r1 = R.id.closeTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.closeTv);
        if (r8 == null) goto L41;
        r1 = R.id.contentTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.contentTv);
        if (r9 == null) goto L41;
        r1 = R.id.headImg;
        HeadFrameImageView r10 = (HeadFrameImageView) androidx.viewbinding.b.a(r23, R.id.headImg);
        if (r10 == null) goto L41;
        r1 = R.id.leftImg;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.leftImg);
        if (r11 == null) goto L41;
        r1 = R.id.nickTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.nickTv);
        if (r12 == null) goto L41;
        r1 = R.id.playAgainBg;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.playAgainBg);
        if (r13 == null) goto L41;
        r1 = R.id.playAgainImg;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.playAgainImg);
        if (r14 == null) goto L41;
        r1 = R.id.playAgainTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.playAgainTv);
        if (r15 == null) goto L41;
        r1 = R.id.punishBg;
        YYView r16 = (YYView) androidx.viewbinding.b.a(r23, R.id.punishBg);
        if (r16 == null) goto L41;
        r1 = R.id.punishContentTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.punishContentTv);
        if (r17 == null) goto L41;
        r1 = R.id.punishTv;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.punishTv);
        if (r18 == null) goto L41;
        r1 = R.id.punishTvBg;
        YYImageView r19 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.punishTvBg);
        if (r19 == null) goto L41;
        r1 = R.id.punishTypeTv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.punishTypeTv);
        if (r20 == null) goto L41;
        r1 = R.id.rightImg;
        YYImageView r21 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.rightImg);
        if (r21 == null) goto L41;
        r1 = R.id.titleTv;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.titleTv);
        if (r22 == null) goto L41;
        return new e((YYConstraintLayout) r23, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L41:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bud_redhead_operate_panel, r3, false);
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
