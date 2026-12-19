package com.yy.hiyo.driftbottle.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.driftbottle.ui.DriftBottleEditView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final DriftBottleEditView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYSvgaImageView m;

    @NonNull
    public final YYSvgaImageView n;

    @NonNull
    public final YYConstraintLayout o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYLinearLayout q;

    @NonNull
    public final YYConstraintLayout r;

    @NonNull
    public final YYImageView s;

    @NonNull
    public final YYTextView t;

    private c(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull DriftBottleEditView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull CircleImageView r9, @NonNull YYTextView r10, @NonNull YYView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYSvgaImageView r14, @NonNull YYSvgaImageView r15, @NonNull YYConstraintLayout r16, @NonNull YYTextView r17, @NonNull YYLinearLayout r18, @NonNull YYConstraintLayout r19, @NonNull YYImageView r20, @NonNull YYTextView r21) {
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
    }

    @NonNull
    public static c a(@NonNull View r23) {
        int r1 = R.id.drift_bottle_back_iv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_back_iv);
        if (r5 == null) goto L39;
        r1 = R.id.drift_bottle_edit_view;
        DriftBottleEditView r6 = (DriftBottleEditView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_edit_view);
        if (r6 == null) goto L39;
        r1 = R.id.drift_bottle_filter_iv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_filter_iv);
        if (r7 == null) goto L39;
        r1 = R.id.drift_bottle_free_time_tips_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_free_time_tips_tv);
        if (r8 == null) goto L39;
        r1 = R.id.drift_bottle_free_time_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_free_time_tv);
        if (r9 == null) goto L39;
        r1 = R.id.drift_bottle_header_receiver_iv;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_header_receiver_iv);
        if (r10 == null) goto L39;
        r1 = R.id.drift_bottle_header_receiver_num_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_header_receiver_num_tv);
        if (r11 == null) goto L39;
        r1 = R.id.drift_bottle_line_v;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_line_v);
        if (r12 == null) goto L39;
        r1 = R.id.drift_bottle_packs_time_tips_tv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_packs_time_tips_tv);
        if (r13 == null) goto L39;
        r1 = R.id.drift_bottle_packs_time_tv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_packs_time_tv);
        if (r14 == null) goto L39;
        r1 = R.id.drift_bottle_page_bg;
        YYSvgaImageView r15 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_page_bg);
        if (r15 == null) goto L39;
        r1 = R.id.drift_bottle_page_send_anim_v;
        YYSvgaImageView r16 = (YYSvgaImageView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_page_send_anim_v);
        if (r16 == null) goto L39;
        r1 = R.id.drift_bottle_size_ly;
        YYConstraintLayout r17 = (YYConstraintLayout) androidx.viewbinding.b.a(r23, R.id.drift_bottle_size_ly);
        if (r17 == null) goto L39;
        r1 = R.id.drift_bottle_title_tv;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.drift_bottle_title_tv);
        if (r18 == null) goto L39;
        r1 = R.id.lySuccessToast;
        YYLinearLayout r19 = (YYLinearLayout) androidx.viewbinding.b.a(r23, R.id.lySuccessToast);
        if (r19 == null) goto L39;
        YYConstraintLayout r20 = (YYConstraintLayout) r23;
        r1 = R.id.toastIcon;
        YYImageView r21 = (YYImageView) androidx.viewbinding.b.a(r23, R.id.toastIcon);
        if (r21 == null) goto L39;
        r1 = R.id.toastMsg;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.toastMsg);
        if (r22 == null) goto L39;
        return new c(r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_drift_bottle_window, r3, false);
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
