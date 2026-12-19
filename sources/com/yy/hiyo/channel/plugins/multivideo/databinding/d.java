package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final Guideline f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYSvgaImageView o;

    private d(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYFrameLayout r3, @NonNull Guideline r4, @NonNull Guideline r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull RecycleImageView r10, @NonNull RecycleImageView r11, @NonNull RecycleImageView r12, @NonNull RecycleImageView r13, @NonNull YYSvgaImageView r14) {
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
        this.o = r14;
    }

    @NonNull
    public static d a(@NonNull View r15) {
        YYConstraintLayout r2 = (YYConstraintLayout) r15;
        int r0 = R.id.flVideoPreview;
        YYFrameLayout r3 = (YYFrameLayout) androidx.viewbinding.b.a(r15, R.id.flVideoPreview);
        if (r3 == null) goto L29;
        r0 = R.id.guideline1;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r15, R.id.guideline1);
        if (r4 == null) goto L29;
        r0 = R.id.guideline2;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r15, R.id.guideline2);
        if (r5 == null) goto L29;
        r0 = R.id.iv_header_big_one;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iv_header_big_one);
        if (r6 == null) goto L29;
        r0 = R.id.iv_header_mid_one;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iv_header_mid_one);
        if (r7 == null) goto L29;
        r0 = R.id.iv_header_mid_two;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iv_header_mid_two);
        if (r8 == null) goto L29;
        r0 = R.id.iv_header_small_four;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iv_header_small_four);
        if (r9 == null) goto L29;
        r0 = R.id.iv_header_small_one;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iv_header_small_one);
        if (r10 == null) goto L29;
        r0 = R.id.iv_header_small_three;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iv_header_small_three);
        if (r11 == null) goto L29;
        r0 = R.id.iv_header_small_two;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.iv_header_small_two);
        if (r12 == null) goto L29;
        r0 = R.id.ivNotMatchRoomBg;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.ivNotMatchRoomBg);
        if (r13 == null) goto L29;
        r0 = R.id.videoSvga;
        YYSvgaImageView r14 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.videoSvga);
        if (r14 == null) goto L29;
        return new d(r2, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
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
