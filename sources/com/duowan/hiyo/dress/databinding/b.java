package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    private b(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b a(@NonNull View r8) {
        int r0 = R.id.product_icon_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.product_icon_iv);
        if (r4 == null) goto L13;
        r0 = R.id.product_name_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.product_name_tv);
        if (r5 == null) goto L13;
        r0 = R.id.product_price_icon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.product_price_icon);
        if (r6 == null) goto L13;
        r0 = R.id.product_price_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.product_price_tv);
        if (r7 == null) goto L13;
        return new b((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.adapter_dress_mall_received_commodity_item, r3, false);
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
