package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.coupons.widget.DressCouponCardView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class o0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final DressCouponCardView b;

    @NonNull
    public final YYImageView c;

    private o0(@NonNull YYLinearLayout r1, @NonNull DressCouponCardView r2, @NonNull YYImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static o0 a(@NonNull View r3) {
        int r0 = R.id.cardView;
        DressCouponCardView r1 = (DressCouponCardView) androidx.viewbinding.b.a(r3, R.id.cardView);
        if (r1 == null) goto L9;
        r0 = R.id.selectIcon;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.selectIcon);
        if (r2 == null) goto L9;
        return new o0((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_coupon_select_card_holder, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
