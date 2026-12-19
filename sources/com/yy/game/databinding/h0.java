package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYProgressBar h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final YYTextView k;

    private h0(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull RecycleImageView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYProgressBar r7, @NonNull YYTextView r8, @NonNull YYSvgaImageView r9, @NonNull YYTextView r10) {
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
    public static h0 a(@NonNull View r13) {
        int r0 = R.id.apertureSvgaImageView;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.apertureSvgaImageView);
        if (r4 == null) goto L23;
        r0 = R.id.backgroundView;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.backgroundView);
        if (r5 == null) goto L23;
        r0 = R.id.gameIconView;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.gameIconView);
        if (r6 == null) goto L23;
        r0 = R.id.gameNameView;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.gameNameView);
        if (r7 == null) goto L23;
        r0 = R.id.playView;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.playView);
        if (r8 == null) goto L23;
        r0 = R.id.progressView;
        YYProgressBar r9 = (YYProgressBar) androidx.viewbinding.b.a(r13, R.id.progressView);
        if (r9 == null) goto L23;
        r0 = R.id.randomTextView;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.randomTextView);
        if (r10 == null) goto L23;
        r0 = R.id.svgaImageView;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.svgaImageView);
        if (r11 == null) goto L23;
        r0 = R.id.tagView;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tagView);
        if (r12 == null) goto L23;
        return new h0(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_recommend_game_float, r2);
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
