package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.wallet.prop.common.pannel.ui.decs.GradientTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class c0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final GradientTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final Barrier i;

    @NonNull
    public final Barrier j;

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

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYLinearLayout r;

    @NonNull
    public final YYTextView s;

    private c0(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull YYView r5, @NonNull YYConstraintLayout r6, @NonNull GradientTextView r7, @NonNull RecycleImageView r8, @NonNull YYImageView r9, @NonNull Barrier r10, @NonNull Barrier r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYLinearLayout r19, @NonNull YYTextView r20) {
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
    public static c0 a(@NonNull View r22) {
        int r1 = R.id.bgAct;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.bgAct);
        if (r5 == null) goto L37;
        r1 = R.id.bg_gift_decs;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r22, R.id.bg_gift_decs);
        if (r6 == null) goto L37;
        YYConstraintLayout r7 = (YYConstraintLayout) r22;
        r1 = R.id.gradientView;
        GradientTextView r8 = (GradientTextView) androidx.viewbinding.b.a(r22, R.id.gradientView);
        if (r8 == null) goto L37;
        r1 = R.id.imgLeft;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.imgLeft);
        if (r9 == null) goto L37;
        r1 = R.id.iv_arrow;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.iv_arrow);
        if (r10 == null) goto L37;
        r1 = R.id.leftBarrier;
        Barrier r11 = (Barrier) androidx.viewbinding.b.a(r22, R.id.leftBarrier);
        if (r11 == null) goto L37;
        r1 = R.id.rightBarrier;
        Barrier r12 = (Barrier) androidx.viewbinding.b.a(r22, R.id.rightBarrier);
        if (r12 == null) goto L37;
        r1 = R.id.tvAvct;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvAvct);
        if (r13 == null) goto L37;
        r1 = R.id.tv_desc;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_desc);
        if (r14 == null) goto L37;
        r1 = R.id.tvHour;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvHour);
        if (r15 == null) goto L37;
        r1 = R.id.tv_left;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_left);
        if (r16 == null) goto L37;
        r1 = R.id.tvMinute;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvMinute);
        if (r17 == null) goto L37;
        r1 = R.id.tv_pool_size;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_pool_size);
        if (r18 == null) goto L37;
        r1 = R.id.tvSecond;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvSecond);
        if (r19 == null) goto L37;
        r1 = R.id.tvTimerLy;
        YYLinearLayout r20 = (YYLinearLayout) androidx.viewbinding.b.a(r22, R.id.tvTimerLy);
        if (r20 == null) goto L37;
        r1 = R.id.tvTopAct;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvTopAct);
        if (r21 == null) goto L37;
        return new c0(r7, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_panel_desc, r3, false);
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
