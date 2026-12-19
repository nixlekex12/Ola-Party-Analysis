package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class j5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final NiceImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYConstraintLayout o;

    @NonNull
    public final YYConstraintLayout p;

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

    private j5(@NonNull View r3, @NonNull YYConstraintLayout r4, @NonNull YYConstraintLayout r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYView r9, @NonNull YYView r10, @NonNull RecycleImageView r11, @NonNull NiceImageView r12, @NonNull YYImageView r13, @NonNull YYImageView r14, @NonNull YYImageView r15, @NonNull YYConstraintLayout r16, @NonNull YYConstraintLayout r17, @NonNull RecycleImageView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22) {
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
    public static j5 a(@NonNull View r22) {
        int r0 = R.id.channel_container;
        YYConstraintLayout r2 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.channel_container);
        if (r2 == null) goto L43;
        r0 = R.id.createBg;
        YYConstraintLayout r3 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.createBg);
        if (r3 == null) goto L43;
        r0 = R.id.createBtn1;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.createBtn1);
        if (r4 == null) goto L43;
        r0 = R.id.createBtn2;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.createBtn2);
        if (r5 == null) goto L43;
        r0 = R.id.create_party_container;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.create_party_container);
        if (r6 == null) goto L43;
        r0 = R.id.divide_line;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r22, R.id.divide_line);
        if (r7 == null) goto L43;
        r0 = R.id.divide_line1;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r22, R.id.divide_line1);
        if (r8 == null) goto L43;
        r0 = R.id.enterBtn;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.enterBtn);
        if (r9 == null) goto L43;
        r0 = R.id.iv_cover;
        NiceImageView r10 = (NiceImageView) androidx.viewbinding.b.a(r22, R.id.iv_cover);
        if (r10 == null) goto L43;
        r0 = R.id.iv_family;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.iv_family);
        if (r11 == null) goto L43;
        r0 = R.id.iv_live;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.iv_live);
        if (r12 == null) goto L43;
        r0 = R.id.iv_party;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.iv_party);
        if (r13 == null) goto L43;
        r0 = R.id.live_container;
        YYConstraintLayout r14 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.live_container);
        if (r14 == null) goto L43;
        r0 = R.id.party_container;
        YYConstraintLayout r15 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.party_container);
        if (r15 == null) goto L43;
        r0 = R.id.partyIcon;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.partyIcon);
        if (r16 == null) goto L43;
        r0 = R.id.tv_goto_live;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_goto_live);
        if (r17 == null) goto L43;
        r0 = R.id.tv_goto_party;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_goto_party);
        if (r18 == null) goto L43;
        r0 = R.id.tv_member_count;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_member_count);
        if (r19 == null) goto L43;
        r0 = R.id.tv_name;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_name);
        if (r20 == null) goto L43;
        return new j5(r22, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.tab_created_channel, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
