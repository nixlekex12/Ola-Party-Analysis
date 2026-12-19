package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class i1 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    private i1(@NonNull YYFrameLayout r1, @NonNull YYImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static i1 a(@NonNull View r2) {
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r2, R.id.goodsIcon);
        if (r1 == null) goto L7;
        return new i1((YYFrameLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.goodsIcon)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_my_coupon_detail_holder, r3, false);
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
