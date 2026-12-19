package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class d3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final HeadFrameImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final HagoOfficialLabel f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYRelativeLayout i;

    @NonNull
    public final YYLinearLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYView m;

    @NonNull
    public final YYRelativeLayout n;

    @NonNull
    public final Guideline o;

    @NonNull
    public final YYConstraintLayout p;

    @NonNull
    public final YYView q;

    @NonNull
    public final RecycleImageView r;

    @NonNull
    public final RecycleImageView s;

    private d3(@NonNull View r3, @NonNull HeadFrameImageView r4, @NonNull YYSvgaImageView r5, @NonNull YYRelativeLayout r6, @NonNull HagoOfficialLabel r7, @NonNull YYLinearLayout r8, @NonNull RecycleImageView r9, @NonNull YYRelativeLayout r10, @NonNull YYLinearLayout r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYView r14, @NonNull YYRelativeLayout r15, @NonNull Guideline r16, @NonNull YYConstraintLayout r17, @NonNull YYView r18, @NonNull RecycleImageView r19, @NonNull RecycleImageView r20) {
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
    public static d3 a(@NonNull View r20) {
        int r0 = R.id.avatarIv;
        HeadFrameImageView r2 = (HeadFrameImageView) androidx.viewbinding.b.a(r20, R.id.avatarIv);
        if (r2 == null) goto L39;
        r0 = R.id.avatarSvga;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r20, R.id.avatarSvga);
        if (r3 == null) goto L39;
        r0 = R.id.constraintLayout;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r20, R.id.constraintLayout);
        if (r4 == null) goto L39;
        r0 = R.id.hagoOfficialIv;
        HagoOfficialLabel r5 = (HagoOfficialLabel) androidx.viewbinding.b.a(r20, R.id.hagoOfficialIv);
        if (r5 == null) goto L39;
        r0 = R.id.honorLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r20, R.id.honorLayout);
        if (r6 == null) goto L39;
        r0 = R.id.influenceIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.influenceIv);
        if (r7 == null) goto L39;
        r0 = R.id.llChat;
        YYRelativeLayout r8 = (YYRelativeLayout) androidx.viewbinding.b.a(r20, R.id.llChat);
        if (r8 == null) goto L39;
        r0 = R.id.llFollow;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r20, R.id.llFollow);
        if (r9 == null) goto L39;
        r0 = R.id.newProfileMusic;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.newProfileMusic);
        if (r10 == null) goto L39;
        r0 = R.id.nickTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.nickTv);
        if (r11 == null) goto L39;
        r0 = R.id.parentStartSpace;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r20, R.id.parentStartSpace);
        if (r12 == null) goto L39;
        r0 = R.id.rl_follow_and_chat;
        YYRelativeLayout r13 = (YYRelativeLayout) androidx.viewbinding.b.a(r20, R.id.rl_follow_and_chat);
        if (r13 == null) goto L39;
        r0 = R.id.top_guide_line;
        Guideline r14 = (Guideline) androidx.viewbinding.b.a(r20, R.id.top_guide_line);
        if (r14 == null) goto L39;
        r0 = R.id.userStyleGroup;
        YYConstraintLayout r15 = (YYConstraintLayout) androidx.viewbinding.b.a(r20, R.id.userStyleGroup);
        if (r15 == null) goto L39;
        r0 = R.id.viewOnline;
        YYView r16 = (YYView) androidx.viewbinding.b.a(r20, R.id.viewOnline);
        if (r16 == null) goto L39;
        r0 = R.id.vipIv;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.vipIv);
        if (r17 == null) goto L39;
        r0 = R.id.vpt_bbs_logo;
        RecycleImageView r18 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.vpt_bbs_logo);
        if (r18 == null) goto L39;
        return new d3(r20, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_post_detail_user_info, r2);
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
