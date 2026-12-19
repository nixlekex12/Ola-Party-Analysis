package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    private l(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static l a(@NonNull View r9) {
        int r0 = R.id.originPriceText;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.originPriceText);
        if (r4 == null) goto L15;
        r0 = R.id.priceIcon;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.priceIcon);
        if (r5 == null) goto L15;
        r0 = R.id.priceText;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.priceText);
        if (r6 == null) goto L15;
        r0 = R.id.selectIcon;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.selectIcon);
        if (r7 == null) goto L15;
        r0 = R.id.validDay;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.validDay);
        if (r8 == null) goto L15;
        return new l((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dress_detail_mount_valid_time_price_item, r3, false);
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
