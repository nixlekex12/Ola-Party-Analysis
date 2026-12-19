package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private h0(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h0 a(@NonNull View r4) {
        int r0 = R.id.crystalIcon;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.crystalIcon);
        if (r1 == null) goto L11;
        r0 = R.id.discountText;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.discountText);
        if (r2 == null) goto L11;
        r0 = R.id.offText;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.offText);
        if (r3 == null) goto L11;
        return new h0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_coupon_card_left, r2);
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
