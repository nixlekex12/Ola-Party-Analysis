package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.innner.business.coupons.widget.DressCouponCardLeftView;
import com.duowan.hiyo.dress.innner.business.coupons.widget.DressCouponCardRightView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final DressCouponCardLeftView c;

    @NonNull
    public final DressCouponCardRightView d;

    private k0(@NonNull View r1, @NonNull YYTextView r2, @NonNull DressCouponCardLeftView r3, @NonNull DressCouponCardRightView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static k0 a(@NonNull View r4) {
        int r0 = R.id.expireSoon;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.expireSoon);
        if (r1 == null) goto L11;
        r0 = R.id.leftView;
        DressCouponCardLeftView r2 = (DressCouponCardLeftView) androidx.viewbinding.b.a(r4, R.id.leftView);
        if (r2 == null) goto L11;
        r0 = R.id.rightView;
        DressCouponCardRightView r3 = (DressCouponCardRightView) androidx.viewbinding.b.a(r4, R.id.rightView);
        if (r3 == null) goto L11;
        return new k0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_coupon_grant_card, r2);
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
