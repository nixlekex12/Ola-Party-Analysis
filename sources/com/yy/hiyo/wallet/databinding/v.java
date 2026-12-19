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
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final Space g;

    @NonNull
    public final YYTextView h;

    private v(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull YYConstraintLayout r4, @NonNull YYImageView r5, @NonNull Space r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static v a(@NonNull View r10) {
        int r0 = R.id.adVideoBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.adVideoBtn);
        if (r4 == null) goto L15;
        r0 = R.id.bgImg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r10, R.id.bgImg);
        if (r5 == null) goto L15;
        YYConstraintLayout r6 = (YYConstraintLayout) r10;
        r0 = R.id.imgLeft;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.imgLeft);
        if (r7 == null) goto L15;
        r0 = R.id.space;
        Space r8 = (Space) androidx.viewbinding.b.a(r10, R.id.space);
        if (r8 == null) goto L15;
        r0 = R.id.tvDesc;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvDesc);
        if (r9 == null) goto L15;
        return new v(r6, r4, r5, r6, r7, r8, r9);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_ad_decs_new, r3, false);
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
