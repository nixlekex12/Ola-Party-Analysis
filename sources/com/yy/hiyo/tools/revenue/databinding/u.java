package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final RoundImageView l;

    @NonNull
    public final YYTextView m;

    private u(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10, @NonNull RoundImageView r11, @NonNull YYTextView r12) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
    }

    @NonNull
    public static u a(@NonNull View r15) {
        int r0 = R.id.avatarIv;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.avatarIv);
        if (r4 == null) goto L25;
        r0 = R.id.channelContainer;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r15, R.id.channelContainer);
        if (r5 == null) goto L25;
        r0 = R.id.channelCoverIv;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.channelCoverIv);
        if (r6 == null) goto L25;
        r0 = R.id.channelMembersTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channelMembersTv);
        if (r7 == null) goto L25;
        r0 = R.id.channelNameTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channelNameTv);
        if (r8 == null) goto L25;
        r0 = R.id.closeIv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.closeIv);
        if (r9 == null) goto L25;
        YYConstraintLayout r10 = (YYConstraintLayout) r15;
        r0 = R.id.joinTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.joinTv);
        if (r11 == null) goto L25;
        r0 = R.id.memberIcon;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.memberIcon);
        if (r12 == null) goto L25;
        r0 = R.id.rootBgView;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.rootBgView);
        if (r13 == null) goto L25;
        r0 = R.id.titleTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.titleTv);
        if (r14 == null) goto L25;
        return new u(r10, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_float_view_join_fans_channel, r3, false);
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
