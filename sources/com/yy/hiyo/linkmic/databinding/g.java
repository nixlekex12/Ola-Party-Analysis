package com.yy.hiyo.linkmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYTextView l;

    private g(@NonNull YYFrameLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYConstraintLayout r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10, @NonNull YYTextView r11) {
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
    }

    @NonNull
    public static g a(@NonNull View r14) {
        int r0 = R.id.audience_pay_btn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.audience_pay_btn);
        if (r4 == null) goto L25;
        r0 = R.id.audience_pay_btn_tips;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.audience_pay_btn_tips);
        if (r5 == null) goto L25;
        r0 = R.id.audience_pay_no_tips_iv;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.audience_pay_no_tips_iv);
        if (r6 == null) goto L25;
        r0 = R.id.audience_pay_no_tips_ly;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.audience_pay_no_tips_ly);
        if (r7 == null) goto L25;
        r0 = R.id.audience_pay_no_tips_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.audience_pay_no_tips_tv);
        if (r8 == null) goto L25;
        r0 = R.id.audience_pay_price_iv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.audience_pay_price_iv);
        if (r9 == null) goto L25;
        r0 = R.id.audience_pay_price_ly;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.audience_pay_price_ly);
        if (r10 == null) goto L25;
        r0 = R.id.audience_pay_price_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.audience_pay_price_tv);
        if (r11 == null) goto L25;
        r0 = R.id.audience_pay_top_close_iv;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.audience_pay_top_close_iv);
        if (r12 == null) goto L25;
        r0 = R.id.audience_pay_top_title_tv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.audience_pay_top_title_tv);
        if (r13 == null) goto L25;
        return new g((YYFrameLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.link_mic_audience_link_dialog, r3, false);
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
