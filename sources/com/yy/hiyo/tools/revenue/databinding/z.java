package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.tools.revenue.giftmenuv2.quick.GiftGradientTextView;
import com.yy.weight.rclayout.RCLinearLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final RCLinearLayout j;

    @NonNull
    public final GiftGradientTextView k;

    @NonNull
    public final GiftGradientTextView l;

    private z(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYConstraintLayout r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYView r8, @NonNull RCLinearLayout r9, @NonNull GiftGradientTextView r10, @NonNull GiftGradientTextView r11) {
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
    public static z a(@NonNull View r14) {
        int r0 = R.id.bgImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.bgImg);
        if (r4 == null) goto L25;
        r0 = R.id.container;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.container);
        if (r5 == null) goto L25;
        r0 = R.id.diamondImg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.diamondImg);
        if (r6 == null) goto L25;
        r0 = R.id.giftImg;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.giftImg);
        if (r7 == null) goto L25;
        r0 = R.id.priceTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.priceTv);
        if (r8 == null) goto L25;
        r0 = R.id.progress;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.progress);
        if (r9 == null) goto L25;
        r0 = R.id.progressBg;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r14, R.id.progressBg);
        if (r10 == null) goto L25;
        r0 = R.id.progressContainer;
        RCLinearLayout r11 = (RCLinearLayout) androidx.viewbinding.b.a(r14, R.id.progressContainer);
        if (r11 == null) goto L25;
        r0 = R.id.progressCountTv;
        GiftGradientTextView r12 = (GiftGradientTextView) androidx.viewbinding.b.a(r14, R.id.progressCountTv);
        if (r12 == null) goto L25;
        r0 = R.id.progressTv;
        GiftGradientTextView r13 = (GiftGradientTextView) androidx.viewbinding.b.a(r14, R.id.progressTv);
        if (r13 == null) goto L25;
        return new z((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_quick_gift_menu_item, r3, false);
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
