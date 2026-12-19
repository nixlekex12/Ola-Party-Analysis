package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import com.duowan.hiyo.dress.innner.business.mall.panels.DressMountPriceItemView;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressDiscountView;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemBottomLabel;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class b2 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final Space b;

    @NonNull
    public final DressItemBottomLabel c;

    @NonNull
    public final DressDiscountView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final DressLabelView i;

    @NonNull
    public final DressMountPriceItemView j;

    @NonNull
    public final DressMountPriceItemView k;

    @NonNull
    public final RecycleImageView l;

    private b2(@NonNull ConstraintLayout r1, @NonNull Space r2, @NonNull DressItemBottomLabel r3, @NonNull DressDiscountView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull DressLabelView r8, @NonNull DressMountPriceItemView r9, @NonNull DressMountPriceItemView r10, @NonNull RecycleImageView r11) {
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
    public static b2 a(@NonNull View r14) {
        int r0 = R.id.bottomHeight;
        Space r4 = (Space) androidx.viewbinding.b.a(r14, R.id.bottomHeight);
        if (r4 == null) goto L25;
        r0 = R.id.bottomLabel;
        DressItemBottomLabel r5 = (DressItemBottomLabel) androidx.viewbinding.b.a(r14, R.id.bottomLabel);
        if (r5 == null) goto L25;
        r0 = R.id.discountText;
        DressDiscountView r6 = (DressDiscountView) androidx.viewbinding.b.a(r14, R.id.discountText);
        if (r6 == null) goto L25;
        r0 = R.id.dressIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.dressIcon);
        if (r7 == null) goto L25;
        r0 = R.id.dressItemBg;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.dressItemBg);
        if (r8 == null) goto L25;
        r0 = R.id.isBuyIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.isBuyIcon);
        if (r9 == null) goto L25;
        r0 = R.id.label;
        DressLabelView r10 = (DressLabelView) androidx.viewbinding.b.a(r14, R.id.label);
        if (r10 == null) goto L25;
        r0 = R.id.priceLeft;
        DressMountPriceItemView r11 = (DressMountPriceItemView) androidx.viewbinding.b.a(r14, R.id.priceLeft);
        if (r11 == null) goto L25;
        r0 = R.id.priceRight;
        DressMountPriceItemView r12 = (DressMountPriceItemView) androidx.viewbinding.b.a(r14, R.id.priceRight);
        if (r12 == null) goto L25;
        r0 = R.id.wishListDressIcon;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.wishListDressIcon);
        if (r13 == null) goto L25;
        return new b2((ConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.mall_mount_item_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
