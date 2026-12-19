package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYProgressBar c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final YYSvgaImageView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private g(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYProgressBar r3, @NonNull YYConstraintLayout r4, @NonNull YYImageView r5, @NonNull YYSvgaImageView r6, @NonNull YYSvgaImageView r7, @NonNull YYSvgaImageView r8, @NonNull YYSvgaImageView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    public static g a(@NonNull View r14) {
        int r0 = R.id.noSingerView;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.noSingerView);
        if (r4 == null) goto L25;
        r0 = R.id.popularSeekBar;
        YYProgressBar r5 = (YYProgressBar) androidx.viewbinding.b.a(r14, R.id.popularSeekBar);
        if (r5 == null) goto L25;
        r0 = R.id.progressLayout;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.progressLayout);
        if (r6 == null) goto L25;
        r0 = R.id.seekbarBg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.seekbarBg);
        if (r7 == null) goto L25;
        r0 = R.id.svgaSwipe;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.svgaSwipe);
        if (r8 == null) goto L25;
        r0 = R.id.svgaTop;
        YYSvgaImageView r9 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.svgaTop);
        if (r9 == null) goto L25;
        r0 = R.id.svgaTwinklight;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.svgaTwinklight);
        if (r10 == null) goto L25;
        r0 = R.id.svgaUpgrade;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.svgaUpgrade);
        if (r11 == null) goto L25;
        r0 = R.id.tvLetter;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvLetter);
        if (r12 == null) goto L25;
        r0 = R.id.tvTargetScore;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvTargetScore);
        if (r13 == null) goto L25;
        return new g((YYFrameLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ktv3d_popular_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
