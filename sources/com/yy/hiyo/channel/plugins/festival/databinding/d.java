package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final Banner b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private d(@NonNull ConstraintLayout r1, @NonNull Banner r2, @NonNull YYTextView r3, @NonNull YYConstraintLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static d a(@NonNull View r10) {
        int r0 = R.id.banner;
        Banner r4 = (Banner) androidx.viewbinding.b.a(r10, R.id.banner);
        if (r4 == null) goto L17;
        r0 = R.id.btnPurchase;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btnPurchase);
        if (r5 == null) goto L17;
        r0 = R.id.expireLayout;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.expireLayout);
        if (r6 == null) goto L17;
        r0 = R.id.tvDesc;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvDesc);
        if (r7 == null) goto L17;
        r0 = R.id.tvExpireDesc;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvExpireDesc);
        if (r8 == null) goto L17;
        r0 = R.id.tvTitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvTitle);
        if (r9 == null) goto L17;
        return new d((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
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
