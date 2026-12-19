package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class i0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYProgressBar g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private i0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYProgressBar r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static i0 a(@NonNull View r12) {
        int r0 = R.id.arrowTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.arrowTv);
        if (r4 == null) goto L21;
        r0 = R.id.bgView;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r12, R.id.bgView);
        if (r5 == null) goto L21;
        r0 = R.id.giftImg;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.giftImg);
        if (r6 == null) goto L21;
        r0 = R.id.imgLeft;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.imgLeft);
        if (r7 == null) goto L21;
        r0 = R.id.progressBar;
        YYProgressBar r8 = (YYProgressBar) androidx.viewbinding.b.a(r12, R.id.progressBar);
        if (r8 == null) goto L21;
        r0 = R.id.progressTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.progressTv);
        if (r9 == null) goto L21;
        r0 = R.id.timeDownTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.timeDownTv);
        if (r10 == null) goto L21;
        r0 = R.id.tv_desc;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_desc);
        if (r11 == null) goto L21;
        return new i0((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_upgrade_decs, r3, false);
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
