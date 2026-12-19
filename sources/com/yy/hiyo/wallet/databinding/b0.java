package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.wallet.activity.ui.ActivityIconView;

/* JADX INFO: loaded from: classes9.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final ActivityIconView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private b0(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYConstraintLayout r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYConstraintLayout r7, @NonNull ActivityIconView r8, @NonNull YYView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static b0 a(@NonNull View r15) {
        int r0 = R.id.cl_amount;
        YYConstraintLayout r2 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.cl_amount);
        if (r2 == null) goto L29;
        r0 = R.id.cl_recharge;
        YYConstraintLayout r3 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.cl_recharge);
        if (r3 == null) goto L29;
        r0 = R.id.gift_arrow;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.gift_arrow);
        if (r4 == null) goto L29;
        r0 = R.id.iv_arrow;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_arrow);
        if (r5 == null) goto L29;
        r0 = R.id.iv_icon_diamond;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_icon_diamond);
        if (r6 == null) goto L29;
        r0 = R.id.iv_icon_diamond_ly;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.iv_icon_diamond_ly);
        if (r7 == null) goto L29;
        r0 = R.id.recharge_activity_entry;
        ActivityIconView r8 = (ActivityIconView) androidx.viewbinding.b.a(r15, R.id.recharge_activity_entry);
        if (r8 == null) goto L29;
        r0 = R.id.redPoint;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r15, R.id.redPoint);
        if (r9 == null) goto L29;
        r0 = R.id.tv_amount;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_amount);
        if (r10 == null) goto L29;
        r0 = R.id.tv_balance;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_balance);
        if (r11 == null) goto L29;
        r0 = R.id.tv_btn_send;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_btn_send);
        if (r12 == null) goto L29;
        r0 = R.id.tv_recharge_guide;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_recharge_guide);
        if (r13 == null) goto L29;
        return new b0(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gift_panel_bottom_buttons, r2);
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
