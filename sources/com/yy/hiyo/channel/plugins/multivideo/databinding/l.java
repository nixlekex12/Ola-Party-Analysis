package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final YYView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYConstraintLayout l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYView n;

    private l(@NonNull View r1, @NonNull YYView r2, @NonNull YYView r3, @NonNull Guideline r4, @NonNull YYView r5, @NonNull CircleImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYTextView r8, @NonNull YYView r9, @NonNull CircleImageView r10, @NonNull YYConstraintLayout r11, @NonNull YYTextView r12, @NonNull YYView r13) {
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
    public static l a(@NonNull View r15) {
        int r0 = R.id.bottomGradientView;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r15, R.id.bottomGradientView);
        if (r2 == null) goto L29;
        r0 = R.id.divider;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r15, R.id.divider);
        if (r3 == null) goto L29;
        r0 = R.id.midGuideline;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r15, R.id.midGuideline);
        if (r4 == null) goto L29;
        r0 = R.id.seat1Bg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r15, R.id.seat1Bg);
        if (r5 == null) goto L29;
        r0 = R.id.seat1Iv;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.seat1Iv);
        if (r6 == null) goto L29;
        r0 = R.id.seat1Layout;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.seat1Layout);
        if (r7 == null) goto L29;
        r0 = R.id.seat1Tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.seat1Tv);
        if (r8 == null) goto L29;
        r0 = R.id.seat2Bg;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r15, R.id.seat2Bg);
        if (r9 == null) goto L29;
        r0 = R.id.seat2Iv;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.seat2Iv);
        if (r10 == null) goto L29;
        r0 = R.id.seat2Layout;
        YYConstraintLayout r11 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.seat2Layout);
        if (r11 == null) goto L29;
        r0 = R.id.seat2Tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.seat2Tv);
        if (r12 == null) goto L29;
        r0 = R.id.topGradientView;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r15, R.id.topGradientView);
        if (r13 == null) goto L29;
        return new l(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_empty_seat, r2);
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
