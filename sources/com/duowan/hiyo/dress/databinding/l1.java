package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.mall.detail.desc.DressProductIntroView;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressDiscountView;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.duowan.hiyo.dress.innner.widget.DressPriceView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.MaxHeightScrollView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes2.dex */
public final class l1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final DressAutoRenewalView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final DressDiscountView j;

    @NonNull
    public final DressLabelView k;

    @NonNull
    public final DressPriceView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYConstraintLayout n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYView p;

    @NonNull
    public final DressProductIntroView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYView u;

    @NonNull
    public final MaxHeightScrollView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYPlaceHolderView y;

    @NonNull
    public final YYViewPager z;

    private l1(@NonNull YYLinearLayout r3, @NonNull DressAutoRenewalView r4, @NonNull YYView r5, @NonNull YYLinearLayout r6, @NonNull YYConstraintLayout r7, @NonNull YYImageView r8, @NonNull YYConstraintLayout r9, @NonNull YYTextView r10, @NonNull DressDiscountView r11, @NonNull DressLabelView r12, @NonNull DressPriceView r13, @NonNull YYImageView r14, @NonNull YYConstraintLayout r15, @NonNull YYTextView r16, @NonNull YYView r17, @NonNull DressProductIntroView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYView r22, @NonNull MaxHeightScrollView r23, @NonNull YYTextView r24, @NonNull YYTextView r25, @NonNull YYPlaceHolderView r26, @NonNull YYViewPager r27) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
        this.y = r26;
        this.z = r27;
    }

    @NonNull
    public static l1 a(@NonNull View r29) {
        int r1 = R.id.autoRenewal;
        DressAutoRenewalView r5 = (DressAutoRenewalView) androidx.viewbinding.b.a(r29, R.id.autoRenewal);
        if (r5 == null) goto L53;
        r1 = R.id.bottomDivider;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r29, R.id.bottomDivider);
        if (r6 == null) goto L53;
        r1 = R.id.btnArea;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r29, R.id.btnArea);
        if (r7 == null) goto L53;
        r1 = R.id.collect_border_layout;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.collect_border_layout);
        if (r8 == null) goto L53;
        r1 = R.id.collect_btn;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.collect_btn);
        if (r9 == null) goto L53;
        r1 = R.id.collect_layout;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.collect_layout);
        if (r10 == null) goto L53;
        r1 = R.id.collect_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.collect_tv);
        if (r11 == null) goto L53;
        r1 = R.id.discountText;
        DressDiscountView r12 = (DressDiscountView) androidx.viewbinding.b.a(r29, R.id.discountText);
        if (r12 == null) goto L53;
        r1 = R.id.label;
        DressLabelView r13 = (DressLabelView) androidx.viewbinding.b.a(r29, R.id.label);
        if (r13 == null) goto L53;
        r1 = R.id.priceView;
        DressPriceView r14 = (DressPriceView) androidx.viewbinding.b.a(r29, R.id.priceView);
        if (r14 == null) goto L53;
        r1 = R.id.product_image;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r29, R.id.product_image);
        if (r15 == null) goto L53;
        r1 = R.id.product_info_layout;
        YYConstraintLayout r16 = (YYConstraintLayout) androidx.viewbinding.b.a(r29, R.id.product_info_layout);
        if (r16 == null) goto L53;
        r1 = R.id.product_info_title_tv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.product_info_title_tv);
        if (r17 == null) goto L53;
        r1 = R.id.product_intro_banner_divide;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r29, R.id.product_intro_banner_divide);
        if (r18 == null) goto L53;
        r1 = R.id.product_intro_view;
        DressProductIntroView r19 = (DressProductIntroView) androidx.viewbinding.b.a(r29, R.id.product_intro_view);
        if (r19 == null) goto L53;
        r1 = R.id.product_limit_count_tv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.product_limit_count_tv);
        if (r20 == null) goto L53;
        r1 = R.id.product_limit_time_tv;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.product_limit_time_tv);
        if (r21 == null) goto L53;
        r1 = R.id.product_name_tv;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.product_name_tv);
        if (r22 == null) goto L53;
        r1 = R.id.product_price_divide;
        YYView r23 = (YYView) androidx.viewbinding.b.a(r29, R.id.product_price_divide);
        if (r23 == null) goto L53;
        r1 = R.id.scrollView;
        MaxHeightScrollView r24 = (MaxHeightScrollView) androidx.viewbinding.b.a(r29, R.id.scrollView);
        if (r24 == null) goto L53;
        r1 = R.id.tv_btn_buy;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tv_btn_buy);
        if (r25 == null) goto L53;
        r1 = R.id.tv_btn_send;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r29, R.id.tv_btn_send);
        if (r26 == null) goto L53;
        r1 = R.id.validDay;
        YYPlaceHolderView r27 = (YYPlaceHolderView) androidx.viewbinding.b.a(r29, R.id.validDay);
        if (r27 == null) goto L53;
        r1 = R.id.vp_product_banner;
        YYViewPager r28 = (YYViewPager) androidx.viewbinding.b.a(r29, R.id.vp_product_banner);
        if (r28 == null) goto L53;
        return new l1((YYLinearLayout) r29, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28);
    L53:
        throw new NullPointerException("Missing required view with ID: ".concat(r29.getResources().getResourceName(r1)));
    }

    @NonNull
    public static l1 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static l1 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_product_info, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
