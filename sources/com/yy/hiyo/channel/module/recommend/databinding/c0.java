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
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.module.recommend.v2.widget.TopLeftTagView;
import com.yy.hiyo.channel.module.recommend.videoguide.GuideContainerView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final RoundImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final CircleImageView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final TopLeftTagView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final MarqueeTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final GuideContainerView x;

    private c0(@NonNull YYConstraintLayout r3, @NonNull Barrier r4, @NonNull YYSvgaImageView r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull RoundImageView r8, @NonNull RoundImageView r9, @NonNull RecycleImageView r10, @NonNull RoundImageView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull RoundImageView r14, @NonNull YYTextView r15, @NonNull RecycleImageView r16, @NonNull CircleImageView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull TopLeftTagView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull MarqueeTextView r23, @NonNull YYTextView r24, @NonNull GuideContainerView r25) {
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
    public static c0 a(@NonNull View r27) {
        int r1 = R.id.barrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r27, R.id.barrier);
        if (r5 == null) goto L49;
        r1 = R.id.carousel_flag_img;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r27, R.id.carousel_flag_img);
        if (r6 == null) goto L49;
        r1 = R.id.clrlc_samestate;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r27, R.id.clrlc_samestate);
        if (r7 == null) goto L49;
        r1 = R.id.deepLinkFlag;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.deepLinkFlag);
        if (r8 == null) goto L49;
        r1 = R.id.img_bg;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r27, R.id.img_bg);
        if (r9 == null) goto L49;
        r1 = R.id.img_office_flag;
        RoundImageView r10 = (RoundImageView) androidx.viewbinding.b.a(r27, R.id.img_office_flag);
        if (r10 == null) goto L49;
        r1 = R.id.ivFlag;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.ivFlag);
        if (r11 == null) goto L49;
        r1 = R.id.ivLiveCover;
        RoundImageView r12 = (RoundImageView) androidx.viewbinding.b.a(r27, R.id.ivLiveCover);
        if (r12 == null) goto L49;
        r1 = R.id.ivLiveIcon;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.ivLiveIcon);
        if (r13 == null) goto L49;
        r1 = R.id.ivPkFlag;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.ivPkFlag);
        if (r14 == null) goto L49;
        r1 = R.id.ivTag;
        RoundImageView r15 = (RoundImageView) androidx.viewbinding.b.a(r27, R.id.ivTag);
        if (r15 == null) goto L49;
        r1 = R.id.label_tv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.label_tv);
        if (r16 == null) goto L49;
        r1 = R.id.left_icon;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r27, R.id.left_icon);
        if (r17 == null) goto L49;
        r1 = R.id.ownerAvatar;
        CircleImageView r18 = (CircleImageView) androidx.viewbinding.b.a(r27, R.id.ownerAvatar);
        if (r18 == null) goto L49;
        r1 = R.id.ownerNick;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.ownerNick);
        if (r19 == null) goto L49;
        r1 = R.id.radioType;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.radioType);
        if (r20 == null) goto L49;
        r1 = R.id.top_left_tag;
        TopLeftTagView r21 = (TopLeftTagView) androidx.viewbinding.b.a(r27, R.id.top_left_tag);
        if (r21 == null) goto L49;
        r1 = R.id.tvName;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.tvName);
        if (r22 == null) goto L49;
        r1 = R.id.tvOnlineCount;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.tvOnlineCount);
        if (r23 == null) goto L49;
        r1 = R.id.tvSinging;
        MarqueeTextView r24 = (MarqueeTextView) androidx.viewbinding.b.a(r27, R.id.tvSinging);
        if (r24 == null) goto L49;
        r1 = R.id.userLinkMicFlag;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.userLinkMicFlag);
        if (r25 == null) goto L49;
        r1 = R.id.videoGuide;
        GuideContainerView r26 = (GuideContainerView) androidx.viewbinding.b.a(r27, R.id.videoGuide);
        if (r26 == null) goto L49;
        return new c0((YYConstraintLayout) r27, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    L49:
        throw new NullPointerException("Missing required view with ID: ".concat(r27.getResources().getResourceName(r1)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_radio_live_channel, r3, false);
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
