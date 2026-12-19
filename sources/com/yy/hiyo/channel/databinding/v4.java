package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.component.theme.view.ThemeCropWebPImageView;
import com.yy.weight.RoundFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class v4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RoundFrameLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final ThemeCropWebPImageView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final ThemeCropWebPImageView m;

    private v4(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull RoundFrameLayout r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYSvgaImageView r6, @NonNull ThemeCropWebPImageView r7, @NonNull YYSvgaImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull ThemeCropWebPImageView r12) {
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
    public static v4 a(@NonNull View r15) {
        int r0 = R.id.bgBtn;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r15, R.id.bgBtn);
        if (r4 == null) goto L27;
        r0 = R.id.coverView;
        RoundFrameLayout r5 = (RoundFrameLayout) androidx.viewbinding.b.a(r15, R.id.coverView);
        if (r5 == null) goto L27;
        r0 = R.id.diamondImg;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.diamondImg);
        if (r6 == null) goto L27;
        r0 = R.id.expandImg;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.expandImg);
        if (r7 == null) goto L27;
        r0 = R.id.loadingView;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.loadingView);
        if (r8 == null) goto L27;
        r0 = R.id.previewView;
        ThemeCropWebPImageView r9 = (ThemeCropWebPImageView) androidx.viewbinding.b.a(r15, R.id.previewView);
        if (r9 == null) goto L27;
        r0 = R.id.svgaView;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.svgaView);
        if (r10 == null) goto L27;
        r0 = R.id.tvName;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvName);
        if (r11 == null) goto L27;
        r0 = R.id.tvPrice;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvPrice);
        if (r12 == null) goto L27;
        r0 = R.id.tvUser;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvUser);
        if (r13 == null) goto L27;
        r0 = R.id.webpView;
        ThemeCropWebPImageView r14 = (ThemeCropWebPImageView) androidx.viewbinding.b.a(r15, R.id.webpView);
        if (r14 == null) goto L27;
        return new v4((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_theme_dialog, r3, false);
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
