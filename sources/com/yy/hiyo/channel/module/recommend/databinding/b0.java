package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.module.recommend.videoguide.GuideContainerView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final RoundImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final MarqueeTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final GuideContainerView t;

    private b0(@NonNull YYConstraintLayout r3, @NonNull Barrier r4, @NonNull YYSvgaImageView r5, @NonNull YYTextView r6, @NonNull RoundImageView r7, @NonNull RoundImageView r8, @NonNull RecycleImageView r9, @NonNull RoundImageView r10, @NonNull YYImageView r11, @NonNull YYImageView r12, @NonNull RoundImageView r13, @NonNull YYTextView r14, @NonNull RecycleImageView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull MarqueeTextView r19, @NonNull YYTextView r20, @NonNull GuideContainerView r21) {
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
    public static b0 a(@NonNull View r23) {
        int r1 = R.id.barrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r23, R.id.barrier);
        if (r5 == null) goto L41;
        r1 = R.id.carousel_flag_img;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.carousel_flag_img);
        if (r6 == null) goto L41;
        r1 = R.id.deepLinkFlag;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.deepLinkFlag);
        if (r7 == null) goto L41;
        r1 = R.id.img_bg;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.img_bg);
        if (r8 == null) goto L41;
        r1 = R.id.img_office_flag;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.img_office_flag);
        if (r9 == null) goto L41;
        r1 = R.id.ivFlag;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.ivFlag);
        if (r10 == null) goto L41;
        r1 = R.id.ivLiveCover;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.ivLiveCover);
        if (r11 == null) goto L41;
        r1 = R.id.ivLiveIcon;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.ivLiveIcon);
        if (r12 == null) goto L41;
        r1 = R.id.ivPkFlag;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.ivPkFlag);
        if (r13 == null) goto L41;
        r1 = R.id.ivTag;
        RoundImageView r14 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.ivTag);
        if (r14 == null) goto L41;
        r1 = R.id.label_tv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.label_tv);
        if (r15 == null) goto L41;
        r1 = R.id.left_icon;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.left_icon);
        if (r16 == null) goto L41;
        r1 = R.id.radioType;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.radioType);
        if (r17 == null) goto L41;
        r1 = R.id.tvName;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvName);
        if (r18 == null) goto L41;
        r1 = R.id.tvOnlineCount;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvOnlineCount);
        if (r19 == null) goto L41;
        r1 = R.id.tvSinging;
        MarqueeTextView r20 = (MarqueeTextView) androidx.viewbinding.b.a(r23, R.id.tvSinging);
        if (r20 == null) goto L41;
        r1 = R.id.userLinkMicFlag;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.userLinkMicFlag);
        if (r21 == null) goto L41;
        r1 = R.id.videoGuide;
        GuideContainerView r22 = (GuideContainerView) androidx.viewbinding.b.a(r23, R.id.videoGuide);
        if (r22 == null) goto L41;
        return new b0((YYConstraintLayout) r23, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L41:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_radio_common, r3, false);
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
