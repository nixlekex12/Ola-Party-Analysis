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
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final Group d;

    @NonNull
    public final Group f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final CircleImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final RoundImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final RecycleImageView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    private q0(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull RoundImageView r5, @NonNull Group r6, @NonNull Group r7, @NonNull Guideline r8, @NonNull Guideline r9, @NonNull CircleImageView r10, @NonNull CircleImageView r11, @NonNull RecycleImageView r12, @NonNull RecycleImageView r13, @NonNull RoundImageView r14, @NonNull YYImageView r15, @NonNull RecycleImageView r16, @NonNull RecycleImageView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21) {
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
    public static q0 a(@NonNull View r23) {
        int r1 = R.id.bgTopRightLabel;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.bgTopRightLabel);
        if (r5 == null) goto L41;
        r1 = R.id.gameTag;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.gameTag);
        if (r6 == null) goto L41;
        r1 = R.id.groupLabel;
        Group r7 = (Group) androidx.viewbinding.b.a(r23, R.id.groupLabel);
        if (r7 == null) goto L41;
        r1 = R.id.groupTopRightLabel;
        Group r8 = (Group) androidx.viewbinding.b.a(r23, R.id.groupTopRightLabel);
        if (r8 == null) goto L41;
        r1 = R.id.horizontal_guide_line;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r23, R.id.horizontal_guide_line);
        if (r9 == null) goto L41;
        r1 = R.id.horizontal_guide_line_2;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r23, R.id.horizontal_guide_line_2);
        if (r10 == null) goto L41;
        r1 = R.id.ivAvatar;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivAvatar);
        if (r11 == null) goto L41;
        r1 = R.id.ivAvatarShadow;
        CircleImageView r12 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivAvatarShadow);
        if (r12 == null) goto L41;
        r1 = R.id.ivBackground;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.ivBackground);
        if (r13 == null) goto L41;
        r1 = R.id.ivFlag;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.ivFlag);
        if (r14 == null) goto L41;
        r1 = R.id.ivGameCover;
        RoundImageView r15 = (RoundImageView) androidx.viewbinding.b.a(r23, R.id.ivGameCover);
        if (r15 == null) goto L41;
        r1 = R.id.ivOnlineIcon;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.ivOnlineIcon);
        if (r16 == null) goto L41;
        r1 = R.id.ivTag;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.ivTag);
        if (r17 == null) goto L41;
        r1 = R.id.rivLabel;
        RecycleImageView r18 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.rivLabel);
        if (r18 == null) goto L41;
        r1 = R.id.tvLabel;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvLabel);
        if (r19 == null) goto L41;
        r1 = R.id.tvName;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvName);
        if (r20 == null) goto L41;
        r1 = R.id.tvOnlineCount;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvOnlineCount);
        if (r21 == null) goto L41;
        r1 = R.id.tvTopRightLabel;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvTopRightLabel);
        if (r22 == null) goto L41;
        return new q0((YYConstraintLayout) r23, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L41:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static q0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_game_room, r3, false);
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
