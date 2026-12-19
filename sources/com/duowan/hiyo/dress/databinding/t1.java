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
public final class t1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final DressLabelView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYImageView i;

    private t1(@NonNull View r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYView r5, @NonNull DressLabelView r6, @NonNull YYTextView r7, @NonNull YYImageView r8) {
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
    public static t1 a(@NonNull View r11) {
        int r0 = R.id.bg_btn;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r11, R.id.bg_btn);
        if (r4 == null) goto L19;
        r0 = R.id.btn_price;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.btn_price);
        if (r5 == null) goto L19;
        r0 = R.id.btn_time;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.btn_time);
        if (r6 == null) goto L19;
        r0 = R.id.icon_gap;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r11, R.id.icon_gap);
        if (r7 == null) goto L19;
        r0 = R.id.label;
        DressLabelView r8 = (DressLabelView) androidx.viewbinding.b.a(r11, R.id.label);
        if (r8 == null) goto L19;
        r0 = R.id.originPriceText;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.originPriceText);
        if (r9 == null) goto L19;
        r0 = R.id.priceIcon;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.priceIcon);
        if (r10 == null) goto L19;
        return new t1(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_palette_btn, r2);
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
