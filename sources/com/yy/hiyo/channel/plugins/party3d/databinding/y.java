package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYProgressBar d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final YYTextView j;

    private y(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYProgressBar r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6, @NonNull YYView r7, @NonNull YYSvgaImageView r8, @NonNull YYTextView r9) {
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
    public static y a(@NonNull View r12) {
        int r0 = R.id.bgTopView;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r12, R.id.bgTopView);
        if (r4 == null) goto L21;
        r0 = R.id.briefTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.briefTv);
        if (r5 == null) goto L21;
        r0 = R.id.downloadPb;
        YYProgressBar r6 = (YYProgressBar) androidx.viewbinding.b.a(r12, R.id.downloadPb);
        if (r6 == null) goto L21;
        r0 = R.id.downloadProcessTip;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.downloadProcessTip);
        if (r7 == null) goto L21;
        r0 = R.id.game_load_page;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.game_load_page);
        if (r8 == null) goto L21;
        r0 = R.id.game_load_pure_page;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r12, R.id.game_load_pure_page);
        if (r9 == null) goto L21;
        r0 = R.id.svg_back;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.svg_back);
        if (r10 == null) goto L21;
        r0 = R.id.tvLoadTips;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvLoadTips);
        if (r11 == null) goto L21;
        return new y((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_new_3d_loading, r3, false);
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
