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
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final FlowLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYView n;

    private y(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYLinearLayout r3, @NonNull RecycleImageView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull FlowLayout r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYView r13) {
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
    }

    @NonNull
    public static y a(@NonNull View r17) {
        int r1 = R.id.ageTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.ageTv);
        if (r5 == null) goto L29;
        r1 = R.id.genderAndAgeLy;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.genderAndAgeLy);
        if (r6 == null) goto L29;
        r1 = R.id.genderIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.genderIv);
        if (r7 == null) goto L29;
        r1 = R.id.headerIcon;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.headerIcon);
        if (r8 == null) goto L29;
        r1 = R.id.headerLogoTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.headerLogoTv);
        if (r9 == null) goto L29;
        r1 = R.id.iconDelIv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iconDelIv);
        if (r10 == null) goto L29;
        r1 = R.id.iconMoveIv;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iconMoveIv);
        if (r11 == null) goto L29;
        r1 = R.id.iconTopIv;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iconTopIv);
        if (r12 == null) goto L29;
        r1 = R.id.medalsFlowLayout;
        FlowLayout r13 = (FlowLayout) androidx.viewbinding.b.a(r17, R.id.medalsFlowLayout);
        if (r13 == null) goto L29;
        r1 = R.id.nickname;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.nickname);
        if (r14 == null) goto L29;
        r1 = R.id.sendGiftTotalValueTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.sendGiftTotalValueTv);
        if (r15 == null) goto L29;
        r1 = R.id.tvLine;
        YYView r16 = (YYView) androidx.viewbinding.b.a(r17, R.id.tvLine);
        if (r16 == null) goto L29;
        return new y((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pick_me_waiting_queue_item, r3, false);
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
