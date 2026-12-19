package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemTimeout;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class x1 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final DressLabelView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final DressItemTimeout l;

    private x1(@NonNull ConstraintLayout r1, @NonNull YYTextView r2, @NonNull DressLabelView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull DressItemTimeout r11) {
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
    public static x1 a(@NonNull View r14) {
        int r0 = R.id.couponsDiscount;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.couponsDiscount);
        if (r4 == null) goto L25;
        r0 = R.id.label;
        DressLabelView r5 = (DressLabelView) androidx.viewbinding.b.a(r14, R.id.label);
        if (r5 == null) goto L25;
        r0 = R.id.limitLabel;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.limitLabel);
        if (r6 == null) goto L25;
        r0 = R.id.product_from_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.product_from_tv);
        if (r7 == null) goto L25;
        r0 = R.id.product_icon_iv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.product_icon_iv);
        if (r8 == null) goto L25;
        r0 = R.id.product_name_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.product_name_tv);
        if (r9 == null) goto L25;
        r0 = R.id.product_price_icon;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.product_price_icon);
        if (r10 == null) goto L25;
        r0 = R.id.product_price_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.product_price_tv);
        if (r11 == null) goto L25;
        r0 = R.id.product_time_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.product_time_tv);
        if (r12 == null) goto L25;
        r0 = R.id.timeOutText;
        DressItemTimeout r13 = (DressItemTimeout) androidx.viewbinding.b.a(r14, R.id.timeOutText);
        if (r13 == null) goto L25;
        return new x1((ConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_shopping_history_item_view, r3, false);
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
