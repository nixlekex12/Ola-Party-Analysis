package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.widget.SmallGameEmptySeatView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h1 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final CircleImageView j;

    @NonNull
    public final SmallGameEmptySeatView k;

    @NonNull
    public final YYRelativeLayout l;

    @NonNull
    public final RoundImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    private h1(@NonNull YYRelativeLayout r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull CircleImageView r7, @NonNull CircleImageView r8, @NonNull CircleImageView r9, @NonNull CircleImageView r10, @NonNull CircleImageView r11, @NonNull SmallGameEmptySeatView r12, @NonNull YYRelativeLayout r13, @NonNull RoundImageView r14, @NonNull RecycleImageView r15, @NonNull YYLinearLayout r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19) {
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
    }

    @NonNull
    public static h1 a(@NonNull View r21) {
        int r1 = R.id.civAvatar1;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar1);
        if (r5 == null) goto L37;
        r1 = R.id.civAvatar2;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar2);
        if (r6 == null) goto L37;
        r1 = R.id.civAvatar3;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar3);
        if (r7 == null) goto L37;
        r1 = R.id.civAvatar4;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar4);
        if (r8 == null) goto L37;
        r1 = R.id.civAvatar5;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar5);
        if (r9 == null) goto L37;
        r1 = R.id.civAvatar6;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar6);
        if (r10 == null) goto L37;
        r1 = R.id.civAvatar7;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar7);
        if (r11 == null) goto L37;
        r1 = R.id.civAvatar8;
        CircleImageView r12 = (CircleImageView) androidx.viewbinding.b.a(r21, R.id.civAvatar8);
        if (r12 == null) goto L37;
        r1 = R.id.civEmpty;
        SmallGameEmptySeatView r13 = (SmallGameEmptySeatView) androidx.viewbinding.b.a(r21, R.id.civEmpty);
        if (r13 == null) goto L37;
        r1 = R.id.content_container;
        YYRelativeLayout r14 = (YYRelativeLayout) androidx.viewbinding.b.a(r21, R.id.content_container);
        if (r14 == null) goto L37;
        r1 = R.id.ivCover;
        RoundImageView r15 = (RoundImageView) androidx.viewbinding.b.a(r21, R.id.ivCover);
        if (r15 == null) goto L37;
        r1 = R.id.ivTag;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.ivTag);
        if (r16 == null) goto L37;
        r1 = R.id.llOnline;
        YYLinearLayout r17 = (YYLinearLayout) androidx.viewbinding.b.a(r21, R.id.llOnline);
        if (r17 == null) goto L37;
        r1 = R.id.tvOnSeat;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tvOnSeat);
        if (r18 == null) goto L37;
        r1 = R.id.tvOnSeatTip;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tvOnSeatTip);
        if (r19 == null) goto L37;
        r1 = R.id.tvRoomName;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tvRoomName);
        if (r20 == null) goto L37;
        return new h1((YYRelativeLayout) r21, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r21.getResources().getResourceName(r1)));
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_ludo_group, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
