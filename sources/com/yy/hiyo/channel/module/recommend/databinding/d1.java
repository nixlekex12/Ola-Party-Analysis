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
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.textview.MarqueeTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final Group c;

    @NonNull
    public final Group d;

    @NonNull
    public final Guideline f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final Guideline i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final YYSvgaImageView k;

    @NonNull
    public final CircleImageView l;

    @NonNull
    public final CircleImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final YYImageView p;

    @NonNull
    public final CircleImageView q;

    @NonNull
    public final RecycleImageView r;

    @NonNull
    public final RecycleImageView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final MarqueeTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final Guideline y;

    private d1(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull Group r5, @NonNull Group r6, @NonNull Guideline r7, @NonNull Guideline r8, @NonNull Guideline r9, @NonNull Guideline r10, @NonNull YYSvgaImageView r11, @NonNull YYSvgaImageView r12, @NonNull CircleImageView r13, @NonNull CircleImageView r14, @NonNull RecycleImageView r15, @NonNull RecycleImageView r16, @NonNull YYImageView r17, @NonNull CircleImageView r18, @NonNull RecycleImageView r19, @NonNull RecycleImageView r20, @NonNull YYTextView r21, @NonNull MarqueeTextView r22, @NonNull YYTextView r23, @NonNull YYTextView r24, @NonNull YYTextView r25, @NonNull Guideline r26) {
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
    public static d1 a(@NonNull View r28) {
        int r1 = R.id.bgTopRightLabel;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r28, R.id.bgTopRightLabel);
        if (r5 == null) goto L51;
        r1 = R.id.groupLabel;
        Group r6 = (Group) androidx.viewbinding.b.a(r28, R.id.groupLabel);
        if (r6 == null) goto L51;
        r1 = R.id.groupTopRightLabel;
        Group r7 = (Group) androidx.viewbinding.b.a(r28, R.id.groupTopRightLabel);
        if (r7 == null) goto L51;
        r1 = R.id.horizontal_guide_line;
        Guideline r8 = (Guideline) androidx.viewbinding.b.a(r28, R.id.horizontal_guide_line);
        if (r8 == null) goto L51;
        r1 = R.id.horizontal_guide_line_2;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r28, R.id.horizontal_guide_line_2);
        if (r9 == null) goto L51;
        r1 = R.id.horizontal_guide_line_3;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r28, R.id.horizontal_guide_line_3);
        if (r10 == null) goto L51;
        r1 = R.id.horizontal_guide_line_4;
        Guideline r11 = (Guideline) androidx.viewbinding.b.a(r28, R.id.horizontal_guide_line_4);
        if (r11 == null) goto L51;
        r1 = R.id.ivAnim;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r28, R.id.ivAnim);
        if (r12 == null) goto L51;
        r1 = R.id.ivAnim2;
        YYSvgaImageView r13 = (YYSvgaImageView) androidx.viewbinding.b.a(r28, R.id.ivAnim2);
        if (r13 == null) goto L51;
        r1 = R.id.ivAvatar;
        CircleImageView r14 = (CircleImageView) androidx.viewbinding.b.a(r28, R.id.ivAvatar);
        if (r14 == null) goto L51;
        r1 = R.id.ivAvatarShadow;
        CircleImageView r15 = (CircleImageView) androidx.viewbinding.b.a(r28, R.id.ivAvatarShadow);
        if (r15 == null) goto L51;
        r1 = R.id.ivBackground;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r28, R.id.ivBackground);
        if (r16 == null) goto L51;
        r1 = R.id.ivFlag;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r28, R.id.ivFlag);
        if (r17 == null) goto L51;
        r1 = R.id.ivOnlineIcon;
        YYImageView r18 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.ivOnlineIcon);
        if (r18 == null) goto L51;
        r1 = R.id.ivSmallAvatar;
        CircleImageView r19 = (CircleImageView) androidx.viewbinding.b.a(r28, R.id.ivSmallAvatar);
        if (r19 == null) goto L51;
        r1 = R.id.ivTag;
        RecycleImageView r20 = (RecycleImageView) androidx.viewbinding.b.a(r28, R.id.ivTag);
        if (r20 == null) goto L51;
        r1 = R.id.rivLabel;
        RecycleImageView r21 = (RecycleImageView) androidx.viewbinding.b.a(r28, R.id.rivLabel);
        if (r21 == null) goto L51;
        r1 = R.id.tvLabel;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvLabel);
        if (r22 == null) goto L51;
        r1 = R.id.tvMusicInfo;
        MarqueeTextView r23 = (MarqueeTextView) androidx.viewbinding.b.a(r28, R.id.tvMusicInfo);
        if (r23 == null) goto L51;
        r1 = R.id.tvName;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvName);
        if (r24 == null) goto L51;
        r1 = R.id.tvOnlineCount;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvOnlineCount);
        if (r25 == null) goto L51;
        r1 = R.id.tvTopRightLabel;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvTopRightLabel);
        if (r26 == null) goto L51;
        r1 = R.id.vertical_guide_line;
        Guideline r27 = (Guideline) androidx.viewbinding.b.a(r28, R.id.vertical_guide_line);
        if (r27 == null) goto L51;
        return new d1((YYConstraintLayout) r28, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r28.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_recommend_ktv, r3, false);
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
