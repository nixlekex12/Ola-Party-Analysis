package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressDiscountView;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemBottomLabel;
import com.duowan.hiyo.dress.innner.business.paint.ui.TabPaletteEnterView;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class y1 implements androidx.viewbinding.a {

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
    public final YYTextView j;

    @NonNull
    public final TabPaletteEnterView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final RecycleImageView n;

    private y1(@NonNull ConstraintLayout r1, @NonNull Space r2, @NonNull DressItemBottomLabel r3, @NonNull DressDiscountView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull DressLabelView r8, @NonNull YYTextView r9, @NonNull TabPaletteEnterView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull RecycleImageView r13) {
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
    public static y1 a(@NonNull View r17) {
        int r1 = R.id.bottomHeight;
        Space r5 = (Space) androidx.viewbinding.b.a(r17, R.id.bottomHeight);
        if (r5 == null) goto L29;
        r1 = R.id.bottomLabel;
        DressItemBottomLabel r6 = (DressItemBottomLabel) androidx.viewbinding.b.a(r17, R.id.bottomLabel);
        if (r6 == null) goto L29;
        r1 = R.id.discountText;
        DressDiscountView r7 = (DressDiscountView) androidx.viewbinding.b.a(r17, R.id.discountText);
        if (r7 == null) goto L29;
        r1 = R.id.dressIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.dressIcon);
        if (r8 == null) goto L29;
        r1 = R.id.dressItemBg;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.dressItemBg);
        if (r9 == null) goto L29;
        r1 = R.id.isBuyIcon;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.isBuyIcon);
        if (r10 == null) goto L29;
        r1 = R.id.label;
        DressLabelView r11 = (DressLabelView) androidx.viewbinding.b.a(r17, R.id.label);
        if (r11 == null) goto L29;
        r1 = R.id.originPriceText;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.originPriceText);
        if (r12 == null) goto L29;
        r1 = R.id.paint_enter_view;
        TabPaletteEnterView r13 = (TabPaletteEnterView) androidx.viewbinding.b.a(r17, R.id.paint_enter_view);
        if (r13 == null) goto L29;
        r1 = R.id.priceText;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.priceText);
        if (r14 == null) goto L29;
        r1 = R.id.timeOutText;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.timeOutText);
        if (r15 == null) goto L29;
        r1 = R.id.wishListDressIcon;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.wishListDressIcon);
        if (r16 == null) goto L29;
        return new y1((ConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static y1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.mall_list_item_view, r3, false);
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
