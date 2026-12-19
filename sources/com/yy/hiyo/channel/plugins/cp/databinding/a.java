package com.yy.hiyo.channel.plugins.cp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.cp.room.panel.HeartSvgaView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final HeartSvgaView j;

    @NonNull
    public final YYSvgaImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYSvgaImageView o;

    private a(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYSvgaImageView r8, @NonNull HeartSvgaView r9, @NonNull YYSvgaImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYSvgaImageView r14) {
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
    public static a a(@NonNull View r16) {
        int r0 = R.id.addCountTv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.addCountTv);
        if (r2 == null) goto L31;
        r0 = R.id.alreadAccomPanyNameTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.alreadAccomPanyNameTv);
        if (r3 == null) goto L31;
        r0 = R.id.alreadAccomPanyTimeTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.alreadAccomPanyTimeTv);
        if (r4 == null) goto L31;
        r0 = R.id.bgImg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r16, R.id.bgImg);
        if (r5 == null) goto L31;
        r0 = R.id.cpActTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.cpActTv);
        if (r6 == null) goto L31;
        r0 = R.id.cpLevelTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.cpLevelTv);
        if (r7 == null) goto L31;
        r0 = R.id.floatingSvga;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r16, R.id.floatingSvga);
        if (r8 == null) goto L31;
        r0 = R.id.heartSvga;
        HeartSvgaView r9 = (HeartSvgaView) androidx.viewbinding.b.a(r16, R.id.heartSvga);
        if (r9 == null) goto L31;
        r0 = R.id.leftWaveSvga;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r16, R.id.leftWaveSvga);
        if (r10 == null) goto L31;
        r0 = R.id.needAccomPanyNameTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.needAccomPanyNameTv);
        if (r11 == null) goto L31;
        r0 = R.id.needAccomPanyTimeTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.needAccomPanyTimeTv);
        if (r12 == null) goto L31;
        r0 = R.id.progressTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.progressTv);
        if (r13 == null) goto L31;
        r0 = R.id.rightWaveSvga;
        YYSvgaImageView r14 = (YYSvgaImageView) androidx.viewbinding.b.a(r16, R.id.rightWaveSvga);
        if (r14 == null) goto L31;
        return new a(r16, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r16.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_cp_panel_view, r2);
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
