package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.wallet.activity.ui.ActivityIconView;

/* JADX INFO: loaded from: classes9.dex */
public final class o0 implements androidx.viewbinding.a {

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
    public final YYView g;

    @NonNull
    public final YYRecyclerView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final ActivityIconView m;

    @NonNull
    public final YYView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    private o0(@NonNull View r3, @NonNull YYConstraintLayout r4, @NonNull YYConstraintLayout r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYView r8, @NonNull YYRecyclerView r9, @NonNull YYImageView r10, @NonNull YYImageView r11, @NonNull YYConstraintLayout r12, @NonNull YYImageView r13, @NonNull ActivityIconView r14, @NonNull YYView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19) {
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
    }

    @NonNull
    public static o0 a(@NonNull View r19) {
        int r0 = R.id.cl_amount;
        YYConstraintLayout r2 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.cl_amount);
        if (r2 == null) goto L37;
        r0 = R.id.cl_recharge;
        YYConstraintLayout r3 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.cl_recharge);
        if (r3 == null) goto L37;
        r0 = R.id.diamondArrow;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.diamondArrow);
        if (r4 == null) goto L37;
        r0 = R.id.gift_arrow;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.gift_arrow);
        if (r5 == null) goto L37;
        r0 = R.id.giftExpandMask;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r19, R.id.giftExpandMask);
        if (r6 == null) goto L37;
        r0 = R.id.giftNumList;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r19, R.id.giftNumList);
        if (r7 == null) goto L37;
        r0 = R.id.iv_arrow;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.iv_arrow);
        if (r8 == null) goto L37;
        r0 = R.id.iv_icon_diamond;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.iv_icon_diamond);
        if (r9 == null) goto L37;
        r0 = R.id.iv_icon_diamond_ly;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.iv_icon_diamond_ly);
        if (r10 == null) goto L37;
        r0 = R.id.packUpArrow;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.packUpArrow);
        if (r11 == null) goto L37;
        r0 = R.id.recharge_activity_entry;
        ActivityIconView r12 = (ActivityIconView) androidx.viewbinding.b.a(r19, R.id.recharge_activity_entry);
        if (r12 == null) goto L37;
        r0 = R.id.redPoint;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r19, R.id.redPoint);
        if (r13 == null) goto L37;
        r0 = R.id.tv_amount;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_amount);
        if (r14 == null) goto L37;
        r0 = R.id.tv_balance;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_balance);
        if (r15 == null) goto L37;
        r0 = R.id.tv_btn_send;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_btn_send);
        if (r16 == null) goto L37;
        r0 = R.id.tv_recharge_guide;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_recharge_guide);
        if (r17 == null) goto L37;
        return new o0(r19, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_new_gift_panel_bottom_buttons, r2);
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
