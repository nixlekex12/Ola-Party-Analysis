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
import com.yy.weight.image.CircleImageView;
import com.yy.weight.rclayout.RCLinearLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class c1 implements androidx.viewbinding.a {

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
    public final CircleImageView h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final RCLinearLayout j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    private c1(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull Group r5, @NonNull Group r6, @NonNull Guideline r7, @NonNull Guideline r8, @NonNull CircleImageView r9, @NonNull CircleImageView r10, @NonNull RCLinearLayout r11, @NonNull RecycleImageView r12, @NonNull RecycleImageView r13, @NonNull YYImageView r14, @NonNull RecycleImageView r15, @NonNull RecycleImageView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20) {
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
    }

    @NonNull
    public static c1 a(@NonNull View r22) {
        int r1 = R.id.bgTopRightLabel;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.bgTopRightLabel);
        if (r5 == null) goto L39;
        r1 = R.id.groupLabel;
        Group r6 = (Group) androidx.viewbinding.b.a(r22, R.id.groupLabel);
        if (r6 == null) goto L39;
        r1 = R.id.groupTopRightLabel;
        Group r7 = (Group) androidx.viewbinding.b.a(r22, R.id.groupTopRightLabel);
        if (r7 == null) goto L39;
        r1 = R.id.horizontal_guide_line;
        Guideline r8 = (Guideline) androidx.viewbinding.b.a(r22, R.id.horizontal_guide_line);
        if (r8 == null) goto L39;
        r1 = R.id.horizontal_guide_line_3;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r22, R.id.horizontal_guide_line_3);
        if (r9 == null) goto L39;
        r1 = R.id.ivAvatar;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r22, R.id.ivAvatar);
        if (r10 == null) goto L39;
        r1 = R.id.ivAvatarShadow;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r22, R.id.ivAvatarShadow);
        if (r11 == null) goto L39;
        r1 = R.id.ivBackground;
        RCLinearLayout r12 = (RCLinearLayout) androidx.viewbinding.b.a(r22, R.id.ivBackground);
        if (r12 == null) goto L39;
        r1 = R.id.ivFlag;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.ivFlag);
        if (r13 == null) goto L39;
        r1 = R.id.ivGameCover;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.ivGameCover);
        if (r14 == null) goto L39;
        r1 = R.id.ivOnlineIcon;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.ivOnlineIcon);
        if (r15 == null) goto L39;
        r1 = R.id.ivTag;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.ivTag);
        if (r16 == null) goto L39;
        r1 = R.id.rivLabel;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.rivLabel);
        if (r17 == null) goto L39;
        r1 = R.id.tvLabel;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvLabel);
        if (r18 == null) goto L39;
        r1 = R.id.tvName;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvName);
        if (r19 == null) goto L39;
        r1 = R.id.tvOnlineCount;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvOnlineCount);
        if (r20 == null) goto L39;
        r1 = R.id.tvTopRightLabel;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvTopRightLabel);
        if (r21 == null) goto L39;
        return new c1((YYConstraintLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static c1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_recommend_game, r3, false);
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
