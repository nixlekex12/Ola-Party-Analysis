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
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemTimeout;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class j2 implements androidx.viewbinding.a {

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
    public final DressLabelView h;

    @NonNull
    public final DressItemTimeout i;

    private j2(@NonNull ConstraintLayout r1, @NonNull Space r2, @NonNull DressItemBottomLabel r3, @NonNull DressDiscountView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull DressLabelView r7, @NonNull DressItemTimeout r8) {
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
    public static j2 a(@NonNull View r11) {
        int r0 = R.id.bottomHeight;
        Space r4 = (Space) androidx.viewbinding.b.a(r11, R.id.bottomHeight);
        if (r4 == null) goto L19;
        r0 = R.id.bottomLabel;
        DressItemBottomLabel r5 = (DressItemBottomLabel) androidx.viewbinding.b.a(r11, R.id.bottomLabel);
        if (r5 == null) goto L19;
        r0 = R.id.discountText;
        DressDiscountView r6 = (DressDiscountView) androidx.viewbinding.b.a(r11, R.id.discountText);
        if (r6 == null) goto L19;
        r0 = R.id.dressIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.dressIcon);
        if (r7 == null) goto L19;
        r0 = R.id.isBuyIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.isBuyIcon);
        if (r8 == null) goto L19;
        r0 = R.id.label;
        DressLabelView r9 = (DressLabelView) androidx.viewbinding.b.a(r11, R.id.label);
        if (r9 == null) goto L19;
        r0 = R.id.timeOutText;
        DressItemTimeout r10 = (DressItemTimeout) androidx.viewbinding.b.a(r11, R.id.timeOutText);
        if (r10 == null) goto L19;
        return new j2((ConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.wardrobe_mount_item_view, r3, false);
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
