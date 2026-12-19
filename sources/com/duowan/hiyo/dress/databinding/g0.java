package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.innner.business.coupons.widget.DressCouponCardLeftView;
import com.duowan.hiyo.dress.innner.business.coupons.widget.DressCouponCardRightView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final DressCouponCardLeftView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final DressCouponCardRightView g;

    @NonNull
    public final YYImageView h;

    private g0(@NonNull View r1, @NonNull YYTextView r2, @NonNull DressCouponCardLeftView r3, @NonNull YYImageView r4, @NonNull YYFrameLayout r5, @NonNull DressCouponCardRightView r6, @NonNull YYImageView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static g0 a(@NonNull View r10) {
        int r0 = R.id.expireSoon;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.expireSoon);
        if (r4 == null) goto L17;
        r0 = R.id.leftView;
        DressCouponCardLeftView r5 = (DressCouponCardLeftView) androidx.viewbinding.b.a(r10, R.id.leftView);
        if (r5 == null) goto L17;
        r0 = R.id.moreDetail;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.moreDetail);
        if (r6 == null) goto L17;
        r0 = R.id.rightIconContainer;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r10, R.id.rightIconContainer);
        if (r7 == null) goto L17;
        r0 = R.id.rightView;
        DressCouponCardRightView r8 = (DressCouponCardRightView) androidx.viewbinding.b.a(r10, R.id.rightView);
        if (r8 == null) goto L17;
        r0 = R.id.stateIcon;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.stateIcon);
        if (r9 == null) goto L17;
        return new g0(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_coupon_card, r2);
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
