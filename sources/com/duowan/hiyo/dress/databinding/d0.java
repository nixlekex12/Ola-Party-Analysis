package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final Space b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final DressLabelView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private d0(@NonNull ConstraintLayout r1, @NonNull Space r2, @NonNull YYImageView r3, @NonNull DressLabelView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static d0 a(@NonNull View r13) {
        int r0 = R.id.mallCenterSp;
        Space r4 = (Space) androidx.viewbinding.b.a(r13, R.id.mallCenterSp);
        if (r4 == null) goto L23;
        r0 = R.id.mallItemIv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mallItemIv);
        if (r5 == null) goto L23;
        r0 = R.id.mallTagIv;
        DressLabelView r6 = (DressLabelView) androidx.viewbinding.b.a(r13, R.id.mallTagIv);
        if (r6 == null) goto L23;
        r0 = R.id.product_auto_pay_switch_btn;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.product_auto_pay_switch_btn);
        if (r7 == null) goto L23;
        r0 = R.id.product_desc_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.product_desc_tv);
        if (r8 == null) goto L23;
        r0 = R.id.product_name_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.product_name_tv);
        if (r9 == null) goto L23;
        r0 = R.id.product_price_icon;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.product_price_icon);
        if (r10 == null) goto L23;
        r0 = R.id.product_price_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.product_price_tv);
        if (r11 == null) goto L23;
        r0 = R.id.validityTxt;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.validityTxt);
        if (r12 == null) goto L23;
        return new d0((ConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_auto_pay_manager_item, r3, false);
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
