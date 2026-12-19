package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.widget.BigGameEmptySeatView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class r0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final BigGameEmptySeatView i;

    @NonNull
    public final Group j;

    @NonNull
    public final Group k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final RoundImageView m;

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
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    private r0(@NonNull YYConstraintLayout r3, @NonNull YYConstraintLayout r4, @NonNull RecycleImageView r5, @NonNull CircleImageView r6, @NonNull CircleImageView r7, @NonNull CircleImageView r8, @NonNull CircleImageView r9, @NonNull BigGameEmptySeatView r10, @NonNull Group r11, @NonNull Group r12, @NonNull RecycleImageView r13, @NonNull RoundImageView r14, @NonNull RecycleImageView r15, @NonNull YYImageView r16, @NonNull RecycleImageView r17, @NonNull RecycleImageView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22) {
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
    }

    @NonNull
    public static r0 a(@NonNull View r24) {
        int r1 = R.id.avatarContainer;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r24, R.id.avatarContainer);
        if (r5 == null) goto L43;
        r1 = R.id.bgTopRightLabel;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.bgTopRightLabel);
        if (r6 == null) goto L43;
        r1 = R.id.civAvatar1;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r24, R.id.civAvatar1);
        if (r7 == null) goto L43;
        r1 = R.id.civAvatar2;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r24, R.id.civAvatar2);
        if (r8 == null) goto L43;
        r1 = R.id.civAvatar3;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r24, R.id.civAvatar3);
        if (r9 == null) goto L43;
        r1 = R.id.civAvatar4;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r24, R.id.civAvatar4);
        if (r10 == null) goto L43;
        r1 = R.id.civBigEmpty;
        BigGameEmptySeatView r11 = (BigGameEmptySeatView) androidx.viewbinding.b.a(r24, R.id.civBigEmpty);
        if (r11 == null) goto L43;
        r1 = R.id.groupLabel;
        Group r12 = (Group) androidx.viewbinding.b.a(r24, R.id.groupLabel);
        if (r12 == null) goto L43;
        r1 = R.id.groupTopRightLabel;
        Group r13 = (Group) androidx.viewbinding.b.a(r24, R.id.groupTopRightLabel);
        if (r13 == null) goto L43;
        r1 = R.id.ivBackground;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.ivBackground);
        if (r14 == null) goto L43;
        r1 = R.id.ivCover;
        RoundImageView r15 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.ivCover);
        if (r15 == null) goto L43;
        r1 = R.id.ivFlag;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.ivFlag);
        if (r16 == null) goto L43;
        r1 = R.id.ivOnlineIcon;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivOnlineIcon);
        if (r17 == null) goto L43;
        r1 = R.id.ivTag;
        RecycleImageView r18 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.ivTag);
        if (r18 == null) goto L43;
        r1 = R.id.rivLabel;
        RecycleImageView r19 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.rivLabel);
        if (r19 == null) goto L43;
        r1 = R.id.tvLabel;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvLabel);
        if (r20 == null) goto L43;
        r1 = R.id.tvName;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvName);
        if (r21 == null) goto L43;
        r1 = R.id.tvOnlineCount;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvOnlineCount);
        if (r22 == null) goto L43;
        r1 = R.id.tvTopRightLabel;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvTopRightLabel);
        if (r23 == null) goto L43;
        return new r0((YYConstraintLayout) r24, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r1)));
    }

    @NonNull
    public static r0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_game_room_v2, r3, false);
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
