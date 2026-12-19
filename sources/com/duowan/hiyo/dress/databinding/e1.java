package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.widget.DressCurrencyLayout;
import com.duowan.hiyo.dress.innner.widget.DressPriceView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class e1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final DressPriceView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final DressCurrencyLayout f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private e1(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull DressPriceView r3, @NonNull YYConstraintLayout r4, @NonNull DressCurrencyLayout r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static e1 a(@NonNull View r11) {
        int r0 = R.id.bottomDivider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r11, R.id.bottomDivider);
        if (r4 == null) goto L17;
        r0 = R.id.couponView;
        DressPriceView r5 = (DressPriceView) androidx.viewbinding.b.a(r11, R.id.couponView);
        if (r5 == null) goto L17;
        YYConstraintLayout r6 = (YYConstraintLayout) r11;
        r0 = R.id.layout_currency;
        DressCurrencyLayout r7 = (DressCurrencyLayout) androidx.viewbinding.b.a(r11, R.id.layout_currency);
        if (r7 == null) goto L17;
        r0 = R.id.rv_product_list;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.rv_product_list);
        if (r8 == null) goto L17;
        r0 = R.id.tv_btn_buy;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_btn_buy);
        if (r9 == null) goto L17;
        r0 = R.id.tv_shopping_cart_title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_shopping_cart_title);
        if (r10 == null) goto L17;
        return new e1(r6, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_mall_shopping_cart, r3, false);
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
