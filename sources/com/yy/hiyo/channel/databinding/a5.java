package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class a5 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final Space f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final CircleImageView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYSvgaImageView l;

    @NonNull
    public final YYSvgaImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    private a5(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull RecycleImageView r5, @NonNull CircleImageView r6, @NonNull Space r7, @NonNull CircleImageView r8, @NonNull CircleImageView r9, @NonNull CircleImageView r10, @NonNull CircleImageView r11, @NonNull CircleImageView r12, @NonNull YYSvgaImageView r13, @NonNull YYSvgaImageView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21) {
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
    public static a5 a(@NonNull View r23) {
        int r1 = R.id.divideLine;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r23, R.id.divideLine);
        if (r5 == null) goto L41;
        r1 = R.id.imgPlugin;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.imgPlugin);
        if (r6 == null) goto L41;
        r1 = R.id.ivAvatar;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivAvatar);
        if (r7 == null) goto L41;
        r1 = R.id.ivAvatarEndMargin;
        Space r8 = (Space) androidx.viewbinding.b.a(r23, R.id.ivAvatarEndMargin);
        if (r8 == null) goto L41;
        r1 = R.id.ivThreeAvatarA;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivThreeAvatarA);
        if (r9 == null) goto L41;
        r1 = R.id.ivThreeAvatarB;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivThreeAvatarB);
        if (r10 == null) goto L41;
        r1 = R.id.ivThreeAvatarC;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivThreeAvatarC);
        if (r11 == null) goto L41;
        r1 = R.id.ivTwoAvatarA;
        CircleImageView r12 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivTwoAvatarA);
        if (r12 == null) goto L41;
        r1 = R.id.ivTwoAvatarB;
        CircleImageView r13 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.ivTwoAvatarB);
        if (r13 == null) goto L41;
        r1 = R.id.memberSvga;
        YYSvgaImageView r14 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.memberSvga);
        if (r14 == null) goto L41;
        r1 = R.id.onlineSvga;
        YYSvgaImageView r15 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.onlineSvga);
        if (r15 == null) goto L41;
        r1 = R.id.tvFriend;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvFriend);
        if (r16 == null) goto L41;
        r1 = R.id.tvName;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvName);
        if (r17 == null) goto L41;
        r1 = R.id.tvNotify;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvNotify);
        if (r18 == null) goto L41;
        r1 = R.id.tvNotifyComplete;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvNotifyComplete);
        if (r19 == null) goto L41;
        r1 = R.id.tvPlugin;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvPlugin);
        if (r20 == null) goto L41;
        r1 = R.id.tvRoomCount;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvRoomCount);
        if (r21 == null) goto L41;
        r1 = R.id.tvRoomName;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tvRoomName);
        if (r22 == null) goto L41;
        return new a5((YYConstraintLayout) r23, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L41:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_voice_room_history_item_channel_new, r3, false);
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
