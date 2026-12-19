package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.coupons.widget.DressCouponCardView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class h1 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final DressCouponCardView b;

    private h1(@NonNull YYFrameLayout r1, @NonNull DressCouponCardView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static h1 a(@NonNull View r2) {
        DressCouponCardView r1 = (DressCouponCardView) androidx.viewbinding.b.a(r2, R.id.cardView);
        if (r1 == null) goto L7;
        return new h1((YYFrameLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.cardView)));
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_my_coupon_card_holder, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
