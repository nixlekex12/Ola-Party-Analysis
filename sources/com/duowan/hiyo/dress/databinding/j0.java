package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private j0(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYImageView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYImageView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
    public static j0 a(@NonNull View r16) {
        int r0 = R.id.couponArea;
        YYConstraintLayout r2 = (YYConstraintLayout) androidx.viewbinding.b.a(r16, R.id.couponArea);
        if (r2 == null) goto L31;
        r0 = R.id.couponIcon;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.couponIcon);
        if (r3 == null) goto L31;
        r0 = R.id.couponsName;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.couponsName);
        if (r4 == null) goto L31;
        r0 = R.id.discountPrice;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.discountPrice);
        if (r5 == null) goto L31;
        r0 = R.id.discountPriceIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.discountPriceIcon);
        if (r6 == null) goto L31;
        r0 = R.id.moreIcon;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.moreIcon);
        if (r7 == null) goto L31;
        r0 = R.id.originPrice;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.originPrice);
        if (r8 == null) goto L31;
        r0 = R.id.originPriceIcon;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.originPriceIcon);
        if (r9 == null) goto L31;
        r0 = R.id.originPriceTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.originPriceTitle);
        if (r10 == null) goto L31;
        r0 = R.id.totalPrice;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.totalPrice);
        if (r11 == null) goto L31;
        r0 = R.id.totalPriceIcon;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.totalPriceIcon);
        if (r12 == null) goto L31;
        r0 = R.id.totalPriceLabel;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.totalPriceLabel);
        if (r13 == null) goto L31;
        r0 = R.id.totalPriceTxt;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.totalPriceTxt);
        if (r14 == null) goto L31;
        return new j0(r16, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r16.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_coupon_cart_view, r2);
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
