package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.channel.component.topact.ProgressView;
import com.yy.hiyo.channel.component.topact.RectFView;

/* JADX INFO: loaded from: classes7.dex */
public final class j1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final ScanAnimLayout g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final ProgressView j;

    @NonNull
    public final RectFView k;

    @NonNull
    public final YYSvgaImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private j1(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYView r5, @NonNull ScanAnimLayout r6, @NonNull RecycleImageView r7, @NonNull YYConstraintLayout r8, @NonNull ProgressView r9, @NonNull RectFView r10, @NonNull YYSvgaImageView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    }

    @NonNull
    public static j1 a(@NonNull View r17) {
        int r1 = R.id.bg_img;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.bg_img);
        if (r5 == null) goto L27;
        r1 = R.id.bg_img_alpha;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.bg_img_alpha);
        if (r6 == null) goto L27;
        r1 = R.id.bg_img_circle;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.bg_img_circle);
        if (r7 == null) goto L27;
        r1 = R.id.guide_line;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r17, R.id.guide_line);
        if (r8 == null) goto L27;
        r1 = R.id.happyTimeView;
        ScanAnimLayout r9 = (ScanAnimLayout) androidx.viewbinding.b.a(r17, R.id.happyTimeView);
        if (r9 == null) goto L27;
        r1 = R.id.icon_img;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.icon_img);
        if (r10 == null) goto L27;
        YYConstraintLayout r11 = (YYConstraintLayout) r17;
        r1 = R.id.progress;
        ProgressView r12 = (ProgressView) androidx.viewbinding.b.a(r17, R.id.progress);
        if (r12 == null) goto L27;
        r1 = R.id.rectf_view;
        RectFView r13 = (RectFView) androidx.viewbinding.b.a(r17, R.id.rectf_view);
        if (r13 == null) goto L27;
        r1 = R.id.svga_img;
        YYSvgaImageView r14 = (YYSvgaImageView) androidx.viewbinding.b.a(r17, R.id.svga_img);
        if (r14 == null) goto L27;
        r1 = R.id.tv_content;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_content);
        if (r15 == null) goto L27;
        r1 = R.id.tv_time;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_time);
        if (r16 == null) goto L27;
        return new j1(r11, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static j1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_anchortask_entrance, r3, false);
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
