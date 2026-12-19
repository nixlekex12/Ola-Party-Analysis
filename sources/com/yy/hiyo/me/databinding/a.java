package com.yy.hiyo.me.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private a(@NonNull View r1, @NonNull YYLinearLayout r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a a(@NonNull View r9) {
        int r0 = R.id.couponContainer;
        YYLinearLayout r4 = (YYLinearLayout) b.a(r9, R.id.couponContainer);
        if (r4 == null) goto L15;
        r0 = R.id.coupon_icon;
        RecycleImageView r5 = (RecycleImageView) b.a(r9, R.id.coupon_icon);
        if (r5 == null) goto L15;
        r0 = R.id.riv_diamond_icon;
        RecycleImageView r6 = (RecycleImageView) b.a(r9, R.id.riv_diamond_icon);
        if (r6 == null) goto L15;
        r0 = R.id.tv_coupon;
        YYTextView r7 = (YYTextView) b.a(r9, R.id.tv_coupon);
        if (r7 == null) goto L15;
        r0 = R.id.tv_diamond_num;
        YYTextView r8 = (YYTextView) b.a(r9, R.id.tv_diamond_num);
        if (r8 == null) goto L15;
        return new a(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.me_list_item_wallet_balance_layout, r2);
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
