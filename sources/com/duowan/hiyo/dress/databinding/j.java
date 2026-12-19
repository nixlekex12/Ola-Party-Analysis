package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final DressAutoRenewalView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final DressLabelView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private j(@NonNull YYConstraintLayout r1, @NonNull DressAutoRenewalView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull DressLabelView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static j a(@NonNull View r13) {
        int r0 = R.id.autoRenewal;
        DressAutoRenewalView r4 = (DressAutoRenewalView) androidx.viewbinding.b.a(r13, R.id.autoRenewal);
        if (r4 == null) goto L23;
        r0 = R.id.checkIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.checkIcon);
        if (r5 == null) goto L23;
        r0 = R.id.dressIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.dressIcon);
        if (r6 == null) goto L23;
        r0 = R.id.labelIcon;
        DressLabelView r7 = (DressLabelView) androidx.viewbinding.b.a(r13, R.id.labelIcon);
        if (r7 == null) goto L23;
        r0 = R.id.originPriceText;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.originPriceText);
        if (r8 == null) goto L23;
        r0 = R.id.priceIcon;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.priceIcon);
        if (r9 == null) goto L23;
        r0 = R.id.priceText;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.priceText);
        if (r10 == null) goto L23;
        r0 = R.id.title;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.title);
        if (r11 == null) goto L23;
        r0 = R.id.validDay;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.validDay);
        if (r12 == null) goto L23;
        return new j((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dress_cart_item, r3, false);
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
