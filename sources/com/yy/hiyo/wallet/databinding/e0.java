package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes9.dex */
public final class e0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYViewPager i;

    @NonNull
    public final SlidingTabLayout j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final CommonStatusLayout m;

    @NonNull
    public final YYView n;

    @NonNull
    public final YYTextView o;

    private e0(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull YYLinearLayout r6, @NonNull YYLinearLayout r7, @NonNull YYViewPager r8, @NonNull SlidingTabLayout r9, @NonNull YYImageView r10, @NonNull YYView r11, @NonNull CommonStatusLayout r12, @NonNull YYView r13, @NonNull YYTextView r14) {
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
        this.o = r14;
    }

    @NonNull
    public static e0 a(@NonNull View r16) {
        int r0 = R.id.balance;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.balance);
        if (r2 == null) goto L31;
        r0 = R.id.blank;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r16, R.id.blank);
        if (r3 == null) goto L31;
        r0 = R.id.bottomBg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r16, R.id.bottomBg);
        if (r4 == null) goto L31;
        r0 = R.id.btnSend;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.btnSend);
        if (r5 == null) goto L31;
        r0 = R.id.countContainer;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r16, R.id.countContainer);
        if (r6 == null) goto L31;
        r0 = R.id.crystalContainer;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r16, R.id.crystalContainer);
        if (r7 == null) goto L31;
        r0 = R.id.giftPager;
        YYViewPager r8 = (YYViewPager) androidx.viewbinding.b.a(r16, R.id.giftPager);
        if (r8 == null) goto L31;
        r0 = R.id.giftTabs;
        SlidingTabLayout r9 = (SlidingTabLayout) androidx.viewbinding.b.a(r16, R.id.giftTabs);
        if (r9 == null) goto L31;
        r0 = R.id.ivArrow;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.ivArrow);
        if (r10 == null) goto L31;
        r0 = R.id.panelBg;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r16, R.id.panelBg);
        if (r11 == null) goto L31;
        r0 = R.id.statusLayout;
        CommonStatusLayout r12 = (CommonStatusLayout) androidx.viewbinding.b.a(r16, R.id.statusLayout);
        if (r12 == null) goto L31;
        r0 = R.id.tabDivide;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r16, R.id.tabDivide);
        if (r13 == null) goto L31;
        r0 = R.id.tvAmount;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.tvAmount);
        if (r14 == null) goto L31;
        return new e0(r16, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r16.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gift_panel_im, r2);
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
