package com.duowan.hiyo.virtualscene.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements androidx.viewbinding.a {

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
    public final YYProgressBar j;

    @NonNull
    public final YYSvgaImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYProgressBar r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6, @NonNull YYView r7, @NonNull YYSvgaImageView r8, @NonNull YYProgressBar r9, @NonNull YYSvgaImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    }

    @NonNull
    public static a a(@NonNull View r15) {
        int r0 = R.id.bgTopView;
        YYView r4 = (YYView) b.a(r15, R.id.bgTopView);
        if (r4 == null) goto L27;
        r0 = R.id.briefTv;
        YYTextView r5 = (YYTextView) b.a(r15, R.id.briefTv);
        if (r5 == null) goto L27;
        r0 = R.id.downloadPb;
        YYProgressBar r6 = (YYProgressBar) b.a(r15, R.id.downloadPb);
        if (r6 == null) goto L27;
        r0 = R.id.downloadProcessTip;
        YYTextView r7 = (YYTextView) b.a(r15, R.id.downloadProcessTip);
        if (r7 == null) goto L27;
        r0 = R.id.game_load_page;
        RecycleImageView r8 = (RecycleImageView) b.a(r15, R.id.game_load_page);
        if (r8 == null) goto L27;
        r0 = R.id.game_load_pure_page;
        YYView r9 = (YYView) b.a(r15, R.id.game_load_pure_page);
        if (r9 == null) goto L27;
        r0 = R.id.loadGameSvga;
        YYSvgaImageView r10 = (YYSvgaImageView) b.a(r15, R.id.loadGameSvga);
        if (r10 == null) goto L27;
        r0 = R.id.loadPb;
        YYProgressBar r11 = (YYProgressBar) b.a(r15, R.id.loadPb);
        if (r11 == null) goto L27;
        r0 = R.id.svg_back;
        YYSvgaImageView r12 = (YYSvgaImageView) b.a(r15, R.id.svg_back);
        if (r12 == null) goto L27;
        r0 = R.id.tvLoadPercent;
        YYTextView r13 = (YYTextView) b.a(r15, R.id.tvLoadPercent);
        if (r13 == null) goto L27;
        r0 = R.id.tvLoadTips;
        YYTextView r14 = (YYTextView) b.a(r15, R.id.tvLoadTips);
        if (r14 == null) goto L27;
        return new a((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.virtualscene_loading_layout, r3, false);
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
