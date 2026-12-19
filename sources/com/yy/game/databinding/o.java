package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYProgressBar d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private o(@NonNull YYConstraintLayout r1, @NonNull YYSvgaImageView r2, @NonNull RoundImageView r3, @NonNull YYProgressBar r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull RoundImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static o a(@NonNull View r12) {
        int r0 = R.id.apertureSvgaImageView;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.apertureSvgaImageView);
        if (r4 == null) goto L21;
        r0 = R.id.coverBgView;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.coverBgView);
        if (r5 == null) goto L21;
        r0 = R.id.downloadingView;
        YYProgressBar r6 = (YYProgressBar) androidx.viewbinding.b.a(r12, R.id.downloadingView);
        if (r6 == null) goto L21;
        r0 = R.id.gameIconView;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.gameIconView);
        if (r7 == null) goto L21;
        r0 = R.id.gameNameView;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.gameNameView);
        if (r8 == null) goto L21;
        r0 = R.id.mIvGameBgColor;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.mIvGameBgColor);
        if (r9 == null) goto L21;
        r0 = R.id.randomTextView;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.randomTextView);
        if (r10 == null) goto L21;
        r0 = R.id.tagView;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tagView);
        if (r11 == null) goto L21;
        return new o((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_recommend_game_list, r3, false);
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
