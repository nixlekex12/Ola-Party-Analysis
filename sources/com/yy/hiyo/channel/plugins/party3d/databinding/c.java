package com.yy.hiyo.channel.plugins.party3d.databinding;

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
import com.yy.hiyo.channel.component.topact.ProgressView;
import com.yy.weight.advance.MarqueeView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final ProgressView g;

    @NonNull
    public final YYSvgaImageView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final MarqueeView j;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull YYConstraintLayout r5, @NonNull ProgressView r6, @NonNull YYSvgaImageView r7, @NonNull YYSvgaImageView r8, @NonNull MarqueeView r9) {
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
    public static c a(@NonNull View r12) {
        int r0 = R.id.clickAreaView;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r12, R.id.clickAreaView);
        if (r4 == null) goto L19;
        r0 = R.id.doubleRatioTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.doubleRatioTv);
        if (r5 == null) goto L19;
        r0 = R.id.icon_img;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.icon_img);
        if (r6 == null) goto L19;
        YYConstraintLayout r7 = (YYConstraintLayout) r12;
        r0 = R.id.progress;
        ProgressView r8 = (ProgressView) androidx.viewbinding.b.a(r12, R.id.progress);
        if (r8 == null) goto L19;
        r0 = R.id.svgaBg;
        YYSvgaImageView r9 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.svgaBg);
        if (r9 == null) goto L19;
        r0 = R.id.svga_img;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.svga_img);
        if (r10 == null) goto L19;
        r0 = R.id.tv_content;
        MarqueeView r11 = (MarqueeView) androidx.viewbinding.b.a(r12, R.id.tv_content);
        if (r11 == null) goto L19;
        return new c(r7, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_3d_anchor_task_entrance_view, r3, false);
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
