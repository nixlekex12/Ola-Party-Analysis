package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.textfield.TextInputLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.HGTitleBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final FrameLayout d;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextInputLayout h;

    @NonNull
    public final TextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final FrameLayout l;

    @NonNull
    public final TextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final SVGAImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final ScrollView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final HGTitleBar t;

    private a(@NonNull FrameLayout r3, @NonNull LinearLayout r4, @NonNull LinearLayout r5, @NonNull FrameLayout r6, @NonNull LinearLayout r7, @NonNull TextView r8, @NonNull TextInputLayout r9, @NonNull TextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull FrameLayout r13, @NonNull TextView r14, @NonNull YYTextView r15, @NonNull SVGAImageView r16, @NonNull YYTextView r17, @NonNull ScrollView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull HGTitleBar r21) {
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
    public static a a(@NonNull View r23) {
        int r1 = R.id.ad_configs;
        LinearLayout r5 = (LinearLayout) androidx.viewbinding.b.a(r23, R.id.ad_configs);
        if (r5 == null) goto L41;
        r1 = R.id.ad_configs_app;
        LinearLayout r6 = (LinearLayout) androidx.viewbinding.b.a(r23, R.id.ad_configs_app);
        if (r6 == null) goto L41;
        r1 = R.id.ad_content;
        FrameLayout r7 = (FrameLayout) androidx.viewbinding.b.a(r23, R.id.ad_content);
        if (r7 == null) goto L41;
        r1 = R.id.ad_detail_container;
        LinearLayout r8 = (LinearLayout) androidx.viewbinding.b.a(r23, R.id.ad_detail_container);
        if (r8 == null) goto L41;
        r1 = R.id.ad_detail_info;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r23, R.id.ad_detail_info);
        if (r9 == null) goto L41;
        r1 = R.id.ad_id_text;
        TextInputLayout r10 = (TextInputLayout) androidx.viewbinding.b.a(r23, R.id.ad_id_text);
        if (r10 == null) goto L41;
        r1 = R.id.ad_info;
        TextView r11 = (TextView) androidx.viewbinding.b.a(r23, R.id.ad_info);
        if (r11 == null) goto L41;
        r1 = R.id.cacheAdBtn;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.cacheAdBtn);
        if (r12 == null) goto L41;
        r1 = R.id.closeBtn;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.closeBtn);
        if (r13 == null) goto L41;
        r1 = R.id.container_overlay;
        FrameLayout r14 = (FrameLayout) androidx.viewbinding.b.a(r23, R.id.container_overlay);
        if (r14 == null) goto L41;
        r1 = R.id.device_info;
        TextView r15 = (TextView) androidx.viewbinding.b.a(r23, R.id.device_info);
        if (r15 == null) goto L41;
        r1 = R.id.getAdConfigBtn;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.getAdConfigBtn);
        if (r16 == null) goto L41;
        r1 = R.id.loading;
        SVGAImageView r17 = (SVGAImageView) androidx.viewbinding.b.a(r23, R.id.loading);
        if (r17 == null) goto L41;
        r1 = R.id.openAdInspector;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.openAdInspector);
        if (r18 == null) goto L41;
        r1 = R.id.scroll_xxxx;
        ScrollView r19 = (ScrollView) androidx.viewbinding.b.a(r23, R.id.scroll_xxxx);
        if (r19 == null) goto L41;
        r1 = R.id.setTestDevice;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.setTestDevice);
        if (r20 == null) goto L41;
        r1 = R.id.showAdBtn;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.showAdBtn);
        if (r21 == null) goto L41;
        r1 = R.id.title;
        HGTitleBar r22 = (HGTitleBar) androidx.viewbinding.b.a(r23, R.id.title);
        if (r22 == null) goto L41;
        return new a((FrameLayout) r23, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L41:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.ad_test_window, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public FrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
