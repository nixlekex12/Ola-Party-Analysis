package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.innner.business.mall.detail.desc.DressProductIntroViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.MoveSpotLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class z0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final DressProductIntroViewPager b;

    @NonNull
    public final MoveSpotLayout c;

    private z0(@NonNull View r1, @NonNull DressProductIntroViewPager r2, @NonNull MoveSpotLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static z0 a(@NonNull View r3) {
        int r0 = R.id.vp_product_intro_banner;
        DressProductIntroViewPager r1 = (DressProductIntroViewPager) androidx.viewbinding.b.a(r3, R.id.vp_product_intro_banner);
        if (r1 == null) goto L9;
        r0 = R.id.vp_product_intro_banner_spot;
        MoveSpotLayout r2 = (MoveSpotLayout) androidx.viewbinding.b.a(r3, R.id.vp_product_intro_banner_spot);
        if (r2 == null) goto L9;
        return new z0(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_mall_product_info_banner, r2);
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
