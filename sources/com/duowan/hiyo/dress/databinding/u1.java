package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class u1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final DressLabelView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    private u1(@NonNull View r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull DressLabelView r5, @NonNull YYTextView r6, @NonNull YYImageView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static u1 a(@NonNull View r10) {
        int r0 = R.id.bg_btn;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r10, R.id.bg_btn);
        if (r4 == null) goto L17;
        r0 = R.id.btn_price;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btn_price);
        if (r5 == null) goto L17;
        r0 = R.id.btn_time;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btn_time);
        if (r6 == null) goto L17;
        r0 = R.id.label;
        DressLabelView r7 = (DressLabelView) androidx.viewbinding.b.a(r10, R.id.label);
        if (r7 == null) goto L17;
        r0 = R.id.originPriceText;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.originPriceText);
        if (r8 == null) goto L17;
        r0 = R.id.priceIcon;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.priceIcon);
        if (r9 == null) goto L17;
        return new u1(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_palette_btn_panel, r2);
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
