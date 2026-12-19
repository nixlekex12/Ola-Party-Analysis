package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final RoundConerImageView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final ViewFlipper f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private t(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull RoundConerImageView r3, @NonNull YYSvgaImageView r4, @NonNull ViewFlipper r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static t a(@NonNull View r13) {
        int r0 = R.id.centerGuideLine;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r13, R.id.centerGuideLine);
        if (r4 == null) goto L23;
        r0 = R.id.rcivGameIcon;
        RoundConerImageView r5 = (RoundConerImageView) androidx.viewbinding.b.a(r13, R.id.rcivGameIcon);
        if (r5 == null) goto L23;
        r0 = R.id.svgaLoading;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.svgaLoading);
        if (r6 == null) goto L23;
        r0 = R.id.tipsFlipper;
        ViewFlipper r7 = (ViewFlipper) androidx.viewbinding.b.a(r13, R.id.tipsFlipper);
        if (r7 == null) goto L23;
        r0 = R.id.tvBgQueue;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvBgQueue);
        if (r8 == null) goto L23;
        r0 = R.id.tvExitQueue;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvExitQueue);
        if (r9 == null) goto L23;
        r0 = R.id.tvGameName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvGameName);
        if (r10 == null) goto L23;
        r0 = R.id.tvRankNum;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvRankNum);
        if (r11 == null) goto L23;
        r0 = R.id.tvWaitTime;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvWaitTime);
        if (r12 == null) goto L23;
        return new t((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_cloud_game_queue, r3, false);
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
