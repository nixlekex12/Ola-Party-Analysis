package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    private o(@NonNull View r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static o a(@NonNull View r3) {
        int r0 = R.id.discount;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.discount);
        if (r1 == null) goto L9;
        r0 = R.id.discountTopRightIcon;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.discountTopRightIcon);
        if (r2 == null) goto L9;
        return new o(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.dress_mall_discount_label, r2);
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
