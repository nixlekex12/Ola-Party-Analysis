package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.channel.base.widget.SvgaProgressView;
import com.yy.hiyo.pk.video.business.progress.IntegalView;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final ScanAnimLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final IntegalView g;

    @NonNull
    public final YYSvgaImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final YYSvgaImageView m;

    @NonNull
    public final IntegalView n;

    @NonNull
    public final SvgaProgressView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final RecycleImageView t;

    @NonNull
    public final RecycleImageView u;

    @NonNull
    public final RecycleImageView v;

    @NonNull
    public final RecycleImageView w;

    private s(@NonNull View r3, @NonNull RecycleImageView r4, @NonNull ScanAnimLayout r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull IntegalView r8, @NonNull YYSvgaImageView r9, @NonNull RecycleImageView r10, @NonNull RecycleImageView r11, @NonNull RecycleImageView r12, @NonNull YYLinearLayout r13, @NonNull YYSvgaImageView r14, @NonNull IntegalView r15, @NonNull SvgaProgressView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull RecycleImageView r21, @NonNull RecycleImageView r22, @NonNull RecycleImageView r23, @NonNull RecycleImageView r24) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
    }

    @NonNull
    public static s a(@NonNull View r24) {
        int r0 = R.id.activityProgressAreaIv;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.activityProgressAreaIv);
        if (r2 == null) goto L47;
        r0 = R.id.activityProgressAreaLayout;
        ScanAnimLayout r3 = (ScanAnimLayout) androidx.viewbinding.b.a(r24, R.id.activityProgressAreaLayout);
        if (r3 == null) goto L47;
        r0 = R.id.activityProgressIconIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.activityProgressIconIv);
        if (r4 == null) goto L47;
        r0 = R.id.activityProgressLightIconIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.activityProgressLightIconIv);
        if (r5 == null) goto L47;
        r0 = R.id.left_integal;
        IntegalView r6 = (IntegalView) androidx.viewbinding.b.a(r24, R.id.left_integal);
        if (r6 == null) goto L47;
        r0 = R.id.lighting_svga;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.lighting_svga);
        if (r7 == null) goto L47;
        r0 = R.id.pkGiftReductionAreaIv;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.pkGiftReductionAreaIv);
        if (r8 == null) goto L47;
        r0 = R.id.pk_progressbar_other_iv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.pk_progressbar_other_iv);
        if (r9 == null) goto L47;
        r0 = R.id.pk_progressbar_owner_iv;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.pk_progressbar_owner_iv);
        if (r10 == null) goto L47;
        r0 = R.id.pk_timer_ly;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r24, R.id.pk_timer_ly);
        if (r11 == null) goto L47;
        r0 = R.id.progress_last_timer_v;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r24, R.id.progress_last_timer_v);
        if (r12 == null) goto L47;
        r0 = R.id.right_integal;
        IntegalView r13 = (IntegalView) androidx.viewbinding.b.a(r24, R.id.right_integal);
        if (r13 == null) goto L47;
        r0 = R.id.svgaProgress;
        SvgaProgressView r14 = (SvgaProgressView) androidx.viewbinding.b.a(r24, R.id.svgaProgress);
        if (r14 == null) goto L47;
        r0 = R.id.tv_minute1;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_minute1);
        if (r15 == null) goto L47;
        r0 = R.id.tv_minute2;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_minute2);
        if (r16 == null) goto L47;
        r0 = R.id.tv_second1;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_second1);
        if (r17 == null) goto L47;
        r0 = R.id.tv_second2;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_second2);
        if (r18 == null) goto L47;
        r0 = R.id.video_pk_other_bottom_flag_iv;
        RecycleImageView r19 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.video_pk_other_bottom_flag_iv);
        if (r19 == null) goto L47;
        r0 = R.id.video_pk_other_flag_iv;
        RecycleImageView r20 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.video_pk_other_flag_iv);
        if (r20 == null) goto L47;
        r0 = R.id.video_pk_owner_bottom_flag_iv;
        RecycleImageView r21 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.video_pk_owner_bottom_flag_iv);
        if (r21 == null) goto L47;
        r0 = R.id.video_pk_owner_flag_iv;
        RecycleImageView r22 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.video_pk_owner_flag_iv);
        if (r22 == null) goto L47;
        return new s(r24, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L47:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_progress_view, r2);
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
