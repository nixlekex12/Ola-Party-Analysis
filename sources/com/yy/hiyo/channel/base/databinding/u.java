package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYRecyclerView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final SwitchMaterial n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    private u(@NonNull YYConstraintLayout r1, @NonNull YYRecyclerView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYView r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull YYImageView r9, @NonNull YYRecyclerView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull SwitchMaterial r13, @NonNull YYTextView r14, @NonNull YYTextView r15) {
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
        this.p = r15;
    }

    @NonNull
    public static u a(@NonNull View r19) {
        int r1 = R.id.audience_number_list;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r19, R.id.audience_number_list);
        if (r5 == null) goto L33;
        r1 = R.id.audience_subtitle;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.audience_subtitle);
        if (r6 == null) goto L33;
        r1 = R.id.audience_title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.audience_title);
        if (r7 == null) goto L33;
        r1 = R.id.btn_confirm;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.btn_confirm);
        if (r8 == null) goto L33;
        r1 = R.id.divider_1;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r19, R.id.divider_1);
        if (r9 == null) goto L33;
        r1 = R.id.divider_2;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r19, R.id.divider_2);
        if (r10 == null) goto L33;
        r1 = R.id.divider_3;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r19, R.id.divider_3);
        if (r11 == null) goto L33;
        r1 = R.id.iv_help;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.iv_help);
        if (r12 == null) goto L33;
        r1 = R.id.price_list;
        YYRecyclerView r13 = (YYRecyclerView) androidx.viewbinding.b.a(r19, R.id.price_list);
        if (r13 == null) goto L33;
        r1 = R.id.price_subtitle;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.price_subtitle);
        if (r14 == null) goto L33;
        r1 = R.id.price_title;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.price_title);
        if (r15 == null) goto L33;
        r1 = R.id.switch_btn;
        SwitchMaterial r16 = (SwitchMaterial) androidx.viewbinding.b.a(r19, R.id.switch_btn);
        if (r16 == null) goto L33;
        r1 = R.id.title;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.title);
        if (r17 == null) goto L33;
        r1 = R.id.tv_hint;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_hint);
        if (r18 == null) goto L33;
        return new u((YYConstraintLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.panel_paid_live_switch_config, r3, false);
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
