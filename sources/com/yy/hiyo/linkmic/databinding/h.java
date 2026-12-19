package com.yy.hiyo.linkmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final RoundConerImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYFrameLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYPlaceHolderView i;

    @NonNull
    public final RecycleImageView j;

    private h(@NonNull YYFrameLayout r1, @NonNull CircleImageView r2, @NonNull YYSvgaImageView r3, @NonNull RoundConerImageView r4, @NonNull YYView r5, @NonNull YYFrameLayout r6, @NonNull YYTextView r7, @NonNull YYPlaceHolderView r8, @NonNull RecycleImageView r9) {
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
    public static h a(@NonNull View r12) {
        int r0 = R.id.avatarIcon;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.avatarIcon);
        if (r4 == null) goto L19;
        r0 = R.id.avatarSvga;
        YYSvgaImageView r5 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.avatarSvga);
        if (r5 == null) goto L19;
        r0 = R.id.blurBackground;
        RoundConerImageView r6 = (RoundConerImageView) androidx.viewbinding.b.a(r12, R.id.blurBackground);
        if (r6 == null) goto L19;
        r0 = R.id.blurMask;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r12, R.id.blurMask);
        if (r7 == null) goto L19;
        YYFrameLayout r8 = (YYFrameLayout) r12;
        r0 = R.id.nickText;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.nickText);
        if (r9 == null) goto L19;
        r0 = R.id.optionsHolder;
        YYPlaceHolderView r10 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.optionsHolder);
        if (r10 == null) goto L19;
        r0 = R.id.optionsIcon;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.optionsIcon);
        if (r11 == null) goto L19;
        return new h(r8, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.link_mic_audio_linker_view, r3, false);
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
