package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.wallet.prop.common.pannel.ui.decs.GradientLightUpTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final GradientLightUpTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private z(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYSvgaImageView r3, @NonNull YYRecyclerView r4, @NonNull GradientLightUpTextView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static z a(@NonNull View r11) {
        int r0 = R.id.arrowImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.arrowImg);
        if (r4 == null) goto L19;
        r0 = R.id.bgImg;
        YYSvgaImageView r5 = (YYSvgaImageView) androidx.viewbinding.b.a(r11, R.id.bgImg);
        if (r5 == null) goto L19;
        r0 = R.id.giftRecy;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.giftRecy);
        if (r6 == null) goto L19;
        r0 = R.id.gradientView;
        GradientLightUpTextView r7 = (GradientLightUpTextView) androidx.viewbinding.b.a(r11, R.id.gradientView);
        if (r7 == null) goto L19;
        r0 = R.id.leftImg;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.leftImg);
        if (r8 == null) goto L19;
        r0 = R.id.progressTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.progressTv);
        if (r9 == null) goto L19;
        r0 = R.id.tittleTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tittleTv);
        if (r10 == null) goto L19;
        return new z((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_light_up_decs, r3, false);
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
