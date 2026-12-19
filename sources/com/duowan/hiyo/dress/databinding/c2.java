package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class c2 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final DressLabelView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private c2(@NonNull ConstraintLayout r1, @NonNull YYView r2, @NonNull DressLabelView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static c2 a(@NonNull View r9) {
        int r0 = R.id.containerBg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.containerBg);
        if (r4 == null) goto L15;
        r0 = R.id.label;
        DressLabelView r5 = (DressLabelView) androidx.viewbinding.b.a(r9, R.id.label);
        if (r5 == null) goto L15;
        r0 = R.id.priceIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.priceIcon);
        if (r6 == null) goto L15;
        r0 = R.id.priceText;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.priceText);
        if (r7 == null) goto L15;
        r0 = R.id.validityTxt;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.validityTxt);
        if (r8 == null) goto L15;
        return new c2((ConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.mall_mount_price_item_view, r3, false);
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
