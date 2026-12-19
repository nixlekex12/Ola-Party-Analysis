package com.yy.hiyo.linkmic.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYTextView j;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYView r6, @NonNull YYImageView r7, @NonNull YYView r8, @NonNull YYTextView r9) {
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
        int r0 = R.id.anchor_settings_back_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.anchor_settings_back_iv);
        if (r4 == null) goto L21;
        r0 = R.id.anchor_settings_pay_ry;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.anchor_settings_pay_ry);
        if (r5 == null) goto L21;
        r0 = R.id.anchor_settings_pay_title_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.anchor_settings_pay_title_tv);
        if (r6 == null) goto L21;
        r0 = R.id.anchor_settings_title_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.anchor_settings_title_tv);
        if (r7 == null) goto L21;
        r0 = R.id.bottom_divide_line;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r12, R.id.bottom_divide_line);
        if (r8 == null) goto L21;
        r0 = R.id.invited_switch;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.invited_switch);
        if (r9 == null) goto L21;
        r0 = R.id.top_divide_line;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r12, R.id.top_divide_line);
        if (r10 == null) goto L21;
        r0 = R.id.tv_switch;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_switch);
        if (r11 == null) goto L21;
        return new c((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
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
