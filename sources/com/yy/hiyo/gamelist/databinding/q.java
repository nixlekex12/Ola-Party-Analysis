package com.yy.hiyo.gamelist.databinding;

import android.view.View;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.FlowLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final FlowLayout d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final YYFrameLayout i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final YYPlaceHolderView k;

    @NonNull
    public final Space l;

    @NonNull
    public final YYTextView m;

    private q(@NonNull YYRelativeLayout r1, @NonNull RoundImageView r2, @NonNull RoundImageView r3, @NonNull FlowLayout r4, @NonNull YYPlaceHolderView r5, @NonNull RecycleImageView r6, @NonNull RoundImageView r7, @NonNull YYFrameLayout r8, @NonNull YYSvgaImageView r9, @NonNull YYPlaceHolderView r10, @NonNull Space r11, @NonNull YYTextView r12) {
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
    public static q a(@NonNull View r15) {
        int r0 = R.id.betaIcon;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.betaIcon);
        if (r4 == null) goto L27;
        r0 = R.id.bottom_card_bg;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.bottom_card_bg);
        if (r5 == null) goto L27;
        r0 = R.id.flowLayout;
        FlowLayout r6 = (FlowLayout) androidx.viewbinding.b.a(r15, R.id.flowLayout);
        if (r6 == null) goto L27;
        r0 = R.id.game_download_view_holder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.game_download_view_holder);
        if (r7 == null) goto L27;
        r0 = R.id.icon_arrow;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.icon_arrow);
        if (r8 == null) goto L27;
        r0 = R.id.icon_card_bg;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.icon_card_bg);
        if (r9 == null) goto L27;
        r0 = R.id.icon_layout;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r15, R.id.icon_layout);
        if (r10 == null) goto L27;
        r0 = R.id.svga;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.svga);
        if (r11 == null) goto L27;
        r0 = R.id.svga_bg;
        YYPlaceHolderView r12 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.svga_bg);
        if (r12 == null) goto L27;
        r0 = R.id.top_line;
        Space r13 = (Space) androidx.viewbinding.b.a(r15, R.id.top_line);
        if (r13 == null) goto L27;
        r0 = R.id.tv_name;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_name);
        if (r14 == null) goto L27;
        return new q((YYRelativeLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
