package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private p(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull YYView r8, @NonNull YYImageView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    }

    @NonNull
    public static p a(@NonNull View r14) {
        int r0 = R.id.avatarImg;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.avatarImg);
        if (r4 == null) goto L25;
        r0 = R.id.bottomBgImg;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.bottomBgImg);
        if (r5 == null) goto L25;
        r0 = R.id.nickTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.nickTv);
        if (r6 == null) goto L25;
        r0 = R.id.ruleContentTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.ruleContentTv);
        if (r7 == null) goto L25;
        r0 = R.id.ruleTitleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.ruleTitleTv);
        if (r8 == null) goto L25;
        r0 = R.id.topBgImg;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.topBgImg);
        if (r9 == null) goto L25;
        r0 = R.id.topLine;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r14, R.id.topLine);
        if (r10 == null) goto L25;
        r0 = R.id.totalImg;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.totalImg);
        if (r11 == null) goto L25;
        r0 = R.id.totalTitleTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.totalTitleTv);
        if (r12 == null) goto L25;
        r0 = R.id.totalTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.totalTv);
        if (r13 == null) goto L25;
        return new p((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_calculator_float_game_rank, r3, false);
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
