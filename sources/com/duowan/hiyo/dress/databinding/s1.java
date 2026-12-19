package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.legacy.widget.Space;
import com.duowan.hiyo.dress.innner.business.mall.widget.NoSwipeAnimViewPager;
import com.duowan.hiyo.dress.innner.business.paint.ui.widget.PaletteUnlockBtnPanel;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class s1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final DressAutoRenewalView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final PaletteUnlockBtnPanel f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final PaletteUnlockBtnPanel h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final SlidingTabLayout k;

    @NonNull
    public final Space l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final NoSwipeAnimViewPager n;

    private s1(@NonNull YYConstraintLayout r1, @NonNull DressAutoRenewalView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull PaletteUnlockBtnPanel r5, @NonNull YYTextView r6, @NonNull PaletteUnlockBtnPanel r7, @NonNull YYImageView r8, @NonNull YYView r9, @NonNull SlidingTabLayout r10, @NonNull Space r11, @NonNull YYTextView r12, @NonNull NoSwipeAnimViewPager r13) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static s1 a(@NonNull View r17) {
        int r1 = R.id.autoRenewal;
        DressAutoRenewalView r5 = (DressAutoRenewalView) androidx.viewbinding.b.a(r17, R.id.autoRenewal);
        if (r5 == null) goto L29;
        r1 = R.id.bg_btn;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r17, R.id.bg_btn);
        if (r6 == null) goto L29;
        r1 = R.id.btn_confirm;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.btn_confirm);
        if (r7 == null) goto L29;
        r1 = R.id.btn_long_buy;
        PaletteUnlockBtnPanel r8 = (PaletteUnlockBtnPanel) androidx.viewbinding.b.a(r17, R.id.btn_long_buy);
        if (r8 == null) goto L29;
        r1 = R.id.btn_renewal;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.btn_renewal);
        if (r9 == null) goto L29;
        r1 = R.id.btn_short_buy;
        PaletteUnlockBtnPanel r10 = (PaletteUnlockBtnPanel) androidx.viewbinding.b.a(r17, R.id.btn_short_buy);
        if (r10 == null) goto L29;
        r1 = R.id.icon_back;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.icon_back);
        if (r11 == null) goto L29;
        r1 = R.id.icon_palette;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r17, R.id.icon_palette);
        if (r12 == null) goto L29;
        r1 = R.id.layout_top_tab;
        SlidingTabLayout r13 = (SlidingTabLayout) androidx.viewbinding.b.a(r17, R.id.layout_top_tab);
        if (r13 == null) goto L29;
        r1 = R.id.space_bottom;
        Space r14 = (Space) androidx.viewbinding.b.a(r17, R.id.space_bottom);
        if (r14 == null) goto L29;
        r1 = R.id.tv_palette_countdown;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_palette_countdown);
        if (r15 == null) goto L29;
        r1 = R.id.vp_color_list;
        NoSwipeAnimViewPager r16 = (NoSwipeAnimViewPager) androidx.viewbinding.b.a(r17, R.id.vp_color_list);
        if (r16 == null) goto L29;
        return new s1((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static s1 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static s1 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_paint_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
