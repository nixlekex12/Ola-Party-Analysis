package com.yy.hiyo.channel.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class e2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final d3 g;

    @NonNull
    public final YYProgressBar h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    private e2(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull d3 r6, @NonNull YYProgressBar r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15) {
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
        this.n = r13;
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static e2 a(@NonNull View r19) {
        int r1 = R.id.bg_big;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r19, R.id.bg_big);
        if (r5 == null) goto L33;
        r1 = R.id.bg_small;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r19, R.id.bg_small);
        if (r6 == null) goto L33;
        r1 = R.id.im_lv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.im_lv);
        if (r7 == null) goto L33;
        r1 = R.id.im_more;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.im_more);
        if (r8 == null) goto L33;
        r1 = R.id.layout_avatar_rank;
        View r2 = androidx.viewbinding.b.a(r19, R.id.layout_avatar_rank);
        if (r2 == null) goto L33;
        d3 r9 = d3.a(r2);
        r1 = R.id.pb_percent;
        YYProgressBar r10 = (YYProgressBar) androidx.viewbinding.b.a(r19, R.id.pb_percent);
        if (r10 == null) goto L33;
        r1 = R.id.tvFamilyLvTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvFamilyLvTitle);
        if (r11 == null) goto L33;
        r1 = R.id.tvFamilyRank;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvFamilyRank);
        if (r12 == null) goto L33;
        r1 = R.id.tvFamilyVault;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvFamilyVault);
        if (r13 == null) goto L33;
        r1 = R.id.tv_full_tip;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_full_tip);
        if (r14 == null) goto L33;
        r1 = R.id.tv_percent;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_percent);
        if (r15 == null) goto L33;
        r1 = R.id.tv_rank;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_rank);
        if (r16 == null) goto L33;
        r1 = R.id.tv_tip_contribution;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_tip_contribution);
        if (r17 == null) goto L33;
        r1 = R.id.tv_title;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_title);
        if (r18 == null) goto L33;
        return new e2((YYConstraintLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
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
