package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.textview.MarqueeTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final Group d;

    @NonNull
    public final Group f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final Guideline i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final CircleImageView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final RecycleImageView p;

    @NonNull
    public final RecycleImageView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final MarqueeTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final Guideline w;

    private v0(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull YYView r5, @NonNull Group r6, @NonNull Group r7, @NonNull Guideline r8, @NonNull Guideline r9, @NonNull Guideline r10, @NonNull YYSvgaImageView r11, @NonNull CircleImageView r12, @NonNull CircleImageView r13, @NonNull RecycleImageView r14, @NonNull RecycleImageView r15, @NonNull YYImageView r16, @NonNull RecycleImageView r17, @NonNull RecycleImageView r18, @NonNull YYTextView r19, @NonNull MarqueeTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull YYTextView r23, @NonNull Guideline r24) {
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
    }

    @NonNull
    public static v0 a(@NonNull View r26) {
        int r1 = R.id.bgTopRightLabel;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r26, R.id.bgTopRightLabel);
        if (r5 == null) goto L47;
        r1 = R.id.bottomBar;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r26, R.id.bottomBar);
        if (r6 == null) goto L47;
        r1 = R.id.groupLabel;
        Group r7 = (Group) androidx.viewbinding.b.a(r26, R.id.groupLabel);
        if (r7 == null) goto L47;
        r1 = R.id.groupTopRightLabel;
        Group r8 = (Group) androidx.viewbinding.b.a(r26, R.id.groupTopRightLabel);
        if (r8 == null) goto L47;
        r1 = R.id.horizontal_guide_line;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r26, R.id.horizontal_guide_line);
        if (r9 == null) goto L47;
        r1 = R.id.horizontal_guide_line_2;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r26, R.id.horizontal_guide_line_2);
        if (r10 == null) goto L47;
        r1 = R.id.horizontal_guide_line_3;
        Guideline r11 = (Guideline) androidx.viewbinding.b.a(r26, R.id.horizontal_guide_line_3);
        if (r11 == null) goto L47;
        r1 = R.id.ivAnim;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r26, R.id.ivAnim);
        if (r12 == null) goto L47;
        r1 = R.id.ivAvatar;
        CircleImageView r13 = (CircleImageView) androidx.viewbinding.b.a(r26, R.id.ivAvatar);
        if (r13 == null) goto L47;
        r1 = R.id.ivAvatarShadow;
        CircleImageView r14 = (CircleImageView) androidx.viewbinding.b.a(r26, R.id.ivAvatarShadow);
        if (r14 == null) goto L47;
        r1 = R.id.ivBackground;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r26, R.id.ivBackground);
        if (r15 == null) goto L47;
        r1 = R.id.ivFlag;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r26, R.id.ivFlag);
        if (r16 == null) goto L47;
        r1 = R.id.ivOnlineIcon;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r26, R.id.ivOnlineIcon);
        if (r17 == null) goto L47;
        r1 = R.id.ivTag;
        RecycleImageView r18 = (RecycleImageView) androidx.viewbinding.b.a(r26, R.id.ivTag);
        if (r18 == null) goto L47;
        r1 = R.id.rivLabel;
        RecycleImageView r19 = (RecycleImageView) androidx.viewbinding.b.a(r26, R.id.rivLabel);
        if (r19 == null) goto L47;
        r1 = R.id.tvLabel;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.tvLabel);
        if (r20 == null) goto L47;
        r1 = R.id.tvMusicInfo;
        MarqueeTextView r21 = (MarqueeTextView) androidx.viewbinding.b.a(r26, R.id.tvMusicInfo);
        if (r21 == null) goto L47;
        r1 = R.id.tvName;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.tvName);
        if (r22 == null) goto L47;
        r1 = R.id.tvOnlineCount;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.tvOnlineCount);
        if (r23 == null) goto L47;
        r1 = R.id.tvTopRightLabel;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.tvTopRightLabel);
        if (r24 == null) goto L47;
        r1 = R.id.vertical_guide_line;
        Guideline r25 = (Guideline) androidx.viewbinding.b.a(r26, R.id.vertical_guide_line);
        if (r25 == null) goto L47;
        return new v0((YYConstraintLayout) r26, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25);
    L47:
        throw new NullPointerException("Missing required view with ID: ".concat(r26.getResources().getResourceName(r1)));
    }

    @NonNull
    public static v0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_ktv_room, r3, false);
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
