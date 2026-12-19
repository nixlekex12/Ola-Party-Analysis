package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYProgressBar j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYConstraintLayout l;

    @NonNull
    public final YYTextView m;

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

    private g(@NonNull YYConstraintLayout r3, @NonNull View r4, @NonNull YYImageView r5, @NonNull RoundImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull YYView r10, @NonNull YYProgressBar r11, @NonNull YYImageView r12, @NonNull YYConstraintLayout r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19) {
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
    public static g a(@NonNull View r20) {
        int r1 = R.id.divider;
        View r4 = androidx.viewbinding.b.a(r20, R.id.divider);
        if (r4 == null) goto L37;
        r1 = R.id.ivBadge;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.ivBadge);
        if (r5 == null) goto L37;
        r1 = R.id.ivCover;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.ivCover);
        if (r6 == null) goto L37;
        r1 = R.id.ivEnter;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.ivEnter);
        if (r7 == null) goto L37;
        r1 = R.id.ivMember;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.ivMember);
        if (r8 == null) goto L37;
        r1 = R.id.ivRank;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.ivRank);
        if (r9 == null) goto L37;
        r1 = R.id.levelFeatureGuide;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r20, R.id.levelFeatureGuide);
        if (r10 == null) goto L37;
        r1 = R.id.lvProgress;
        YYProgressBar r11 = (YYProgressBar) androidx.viewbinding.b.a(r20, R.id.lvProgress);
        if (r11 == null) goto L37;
        r1 = R.id.rankBg;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.rankBg);
        if (r12 == null) goto L37;
        r1 = R.id.rankLayout;
        YYConstraintLayout r13 = (YYConstraintLayout) androidx.viewbinding.b.a(r20, R.id.rankLayout);
        if (r13 == null) goto L37;
        r1 = R.id.tvCategory;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvCategory);
        if (r14 == null) goto L37;
        r1 = R.id.tvId;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvId);
        if (r15 == null) goto L37;
        r1 = R.id.tvLvName;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvLvName);
        if (r16 == null) goto L37;
        r1 = R.id.tvMember;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvMember);
        if (r17 == null) goto L37;
        r1 = R.id.tvName;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvName);
        if (r18 == null) goto L37;
        r1 = R.id.tvRank;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvRank);
        if (r19 == null) goto L37;
        return new g((YYConstraintLayout) r20, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_info_module_view, r3, false);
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
