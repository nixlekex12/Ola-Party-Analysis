package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYRecyclerView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYConstraintLayout r;

    private i(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull Guideline r6, @NonNull YYView r7, @NonNull YYTextView r8, @NonNull RecycleImageView r9, @NonNull RecycleImageView r10, @NonNull RecycleImageView r11, @NonNull RecycleImageView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYRecyclerView r15, @NonNull YYTextView r16, @NonNull YYView r17, @NonNull YYTextView r18, @NonNull YYConstraintLayout r19) {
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
    public static i a(@NonNull View r21) {
        int r1 = R.id.bgBottom;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r21, R.id.bgBottom);
        if (r5 == null) goto L37;
        r1 = R.id.bottom_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.bottom_tv);
        if (r6 == null) goto L37;
        r1 = R.id.clockStartLine;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r21, R.id.clockStartLine);
        if (r7 == null) goto L37;
        r1 = R.id.divider;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r21, R.id.divider);
        if (r8 == null) goto L37;
        r1 = R.id.downTimeTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.downTimeTv);
        if (r9 == null) goto L37;
        r1 = R.id.icClosed;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.icClosed);
        if (r10 == null) goto L37;
        r1 = R.id.icJoin;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.icJoin);
        if (r11 == null) goto L37;
        r1 = R.id.icMore;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.icMore);
        if (r12 == null) goto L37;
        r1 = R.id.icTime;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.icTime);
        if (r13 == null) goto L37;
        r1 = R.id.joinNumTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.joinNumTv);
        if (r14 == null) goto L37;
        r1 = R.id.joinTipTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.joinTipTv);
        if (r15 == null) goto L37;
        r1 = R.id.recy;
        YYRecyclerView r16 = (YYRecyclerView) androidx.viewbinding.b.a(r21, R.id.recy);
        if (r16 == null) goto L37;
        r1 = R.id.ticketTip;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.ticketTip);
        if (r17 == null) goto L37;
        r1 = R.id.tipInfo;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r21, R.id.tipInfo);
        if (r18 == null) goto L37;
        r1 = R.id.title;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.title);
        if (r19 == null) goto L37;
        r1 = R.id.topCl;
        YYConstraintLayout r20 = (YYConstraintLayout) androidx.viewbinding.b.a(r21, R.id.topCl);
        if (r20 == null) goto L37;
        return new i((YYConstraintLayout) r21, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r21.getResources().getResourceName(r1)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_voter_panel, r3, false);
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
