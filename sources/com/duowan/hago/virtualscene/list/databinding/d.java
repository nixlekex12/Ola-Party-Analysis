package com.duowan.hago.virtualscene.list.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.viewpager.ViewPagerFixed;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final MoveSpotLayout h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final ViewPagerFixed l;

    private d(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYConstraintLayout r4, @NonNull YYImageView r5, @NonNull YYView r6, @NonNull MoveSpotLayout r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull ViewPagerFixed r11) {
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
    }

    @NonNull
    public static d a(@NonNull View r14) {
        int r0 = R.id.back;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.back);
        if (r4 == null) goto L25;
        r0 = R.id.balance;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.balance);
        if (r5 == null) goto L25;
        r0 = R.id.currencyBg;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.currencyBg);
        if (r6 == null) goto L25;
        r0 = R.id.currencyIcon;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.currencyIcon);
        if (r7 == null) goto L25;
        r0 = R.id.ivCover;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r14, R.id.ivCover);
        if (r8 == null) goto L25;
        r0 = R.id.llyt_spots_container;
        MoveSpotLayout r9 = (MoveSpotLayout) androidx.viewbinding.b.a(r14, R.id.llyt_spots_container);
        if (r9 == null) goto L25;
        r0 = R.id.rechargeAdd;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.rechargeAdd);
        if (r10 == null) goto L25;
        r0 = R.id.tvBtn;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvBtn);
        if (r11 == null) goto L25;
        r0 = R.id.tv_page_title;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_page_title);
        if (r12 == null) goto L25;
        r0 = R.id.vpPreview;
        ViewPagerFixed r13 = (ViewPagerFixed) androidx.viewbinding.b.a(r14, R.id.vpPreview);
        if (r13 == null) goto L25;
        return new d((ConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_virtual_scene_preview, r3, false);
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
