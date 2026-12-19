package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class q0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYImageView n;

    private q0(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYConstraintLayout r9, @NonNull YYConstraintLayout r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYImageView r13) {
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
    public static q0 a(@NonNull View r15) {
        int r0 = R.id.bean_balance_tv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.bean_balance_tv);
        if (r2 == null) goto L29;
        r0 = R.id.bean_tv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.bean_tv);
        if (r3 == null) goto L29;
        r0 = R.id.icon_bean;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.icon_bean);
        if (r4 == null) goto L29;
        r0 = R.id.icon_bean_label;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.icon_bean_label);
        if (r5 == null) goto L29;
        r0 = R.id.icon_super_bean;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.icon_super_bean);
        if (r6 == null) goto L29;
        r0 = R.id.icon_super_bean_label;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.icon_super_bean_label);
        if (r7 == null) goto L29;
        r0 = R.id.jump_bean_img;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.jump_bean_img);
        if (r8 == null) goto L29;
        r0 = R.id.ll_bean;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.ll_bean);
        if (r9 == null) goto L29;
        r0 = R.id.ll_super_bean;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.ll_super_bean);
        if (r10 == null) goto L29;
        r0 = R.id.super_bean_balance_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.super_bean_balance_tv);
        if (r11 == null) goto L29;
        r0 = R.id.super_bean_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.super_bean_tv);
        if (r12 == null) goto L29;
        r0 = R.id.super_jump_bean_img;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.super_jump_bean_img);
        if (r13 == null) goto L29;
        return new q0(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_recharge_super_bean, r2);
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
