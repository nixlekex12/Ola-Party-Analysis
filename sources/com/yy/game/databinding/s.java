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
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final YYProgressBar c;

    @NonNull
    public final RoundConerImageView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final ViewFlipper g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    private s(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull YYProgressBar r3, @NonNull RoundConerImageView r4, @NonNull YYSvgaImageView r5, @NonNull ViewFlipper r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static s a(@NonNull View r12) {
        int r0 = R.id.centerGuideLine;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r12, R.id.centerGuideLine);
        if (r4 == null) goto L21;
        r0 = R.id.loadingProgress;
        YYProgressBar r5 = (YYProgressBar) androidx.viewbinding.b.a(r12, R.id.loadingProgress);
        if (r5 == null) goto L21;
        r0 = R.id.rcivGameIcon;
        RoundConerImageView r6 = (RoundConerImageView) androidx.viewbinding.b.a(r12, R.id.rcivGameIcon);
        if (r6 == null) goto L21;
        r0 = R.id.svgaLoading;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.svgaLoading);
        if (r7 == null) goto L21;
        r0 = R.id.tipsFlipper;
        ViewFlipper r8 = (ViewFlipper) androidx.viewbinding.b.a(r12, R.id.tipsFlipper);
        if (r8 == null) goto L21;
        r0 = R.id.tvBgQueue;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvBgQueue);
        if (r9 == null) goto L21;
        r0 = R.id.tvGameName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvGameName);
        if (r10 == null) goto L21;
        r0 = R.id.viewLine;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.viewLine);
        if (r11 == null) goto L21;
        return new s((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_cloud_game_loading_page, r3, false);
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
