package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.innner.business.mall.detail.desc.DressProductIntroBanner;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final DressProductIntroBanner c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    private a1(@NonNull View r1, @NonNull YYLinearLayout r2, @NonNull DressProductIntroBanner r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static a1 a(@NonNull View r11) {
        int r0 = R.id.product_info_intro_top_tabs;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.product_info_intro_top_tabs);
        if (r4 == null) goto L19;
        r0 = R.id.product_intro_banner;
        DressProductIntroBanner r5 = (DressProductIntroBanner) androidx.viewbinding.b.a(r11, R.id.product_intro_banner);
        if (r5 == null) goto L19;
        r0 = R.id.product_intro_tab1;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.product_intro_tab1);
        if (r6 == null) goto L19;
        r0 = R.id.product_intro_tab2;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.product_intro_tab2);
        if (r7 == null) goto L19;
        r0 = R.id.product_intro_tab3;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.product_intro_tab3);
        if (r8 == null) goto L19;
        r0 = R.id.product_intro_tab4;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.product_intro_tab4);
        if (r9 == null) goto L19;
        r0 = R.id.product_intro_tab5;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.product_intro_tab5);
        if (r10 == null) goto L19;
        return new a1(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_mall_product_info_view, r2);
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
