package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final Space i;

    @NonNull
    public final YYTextView j;

    private u(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull YYConstraintLayout r4, @NonNull YYView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull Space r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static u a(@NonNull View r12) {
        int r0 = R.id.adVideoBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.adVideoBtn);
        if (r4 == null) goto L19;
        r0 = R.id.bgImg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r12, R.id.bgImg);
        if (r5 == null) goto L19;
        YYConstraintLayout r6 = (YYConstraintLayout) r12;
        r0 = R.id.decsTvShadow;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r12, R.id.decsTvShadow);
        if (r7 == null) goto L19;
        r0 = R.id.imgLeft;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.imgLeft);
        if (r8 == null) goto L19;
        r0 = R.id.progressTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.progressTv);
        if (r9 == null) goto L19;
        r0 = R.id.space;
        Space r10 = (Space) androidx.viewbinding.b.a(r12, R.id.space);
        if (r10 == null) goto L19;
        r0 = R.id.tvDesc;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvDesc);
        if (r11 == null) goto L19;
        return new u(r6, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_ad_decs, r3, false);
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
