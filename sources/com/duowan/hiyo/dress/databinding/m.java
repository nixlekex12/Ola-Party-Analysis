package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private m(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static m a(@NonNull View r4) {
        int r0 = R.id.product_price;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.product_price);
        if (r1 == null) goto L11;
        r0 = R.id.product_price_icon;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.product_price_icon);
        if (r2 == null) goto L11;
        r0 = R.id.product_price_title;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.product_price_title);
        if (r3 == null) goto L11;
        return new m(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.dress_detail_valid_time, r2);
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
