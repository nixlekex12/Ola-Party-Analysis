package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class y0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    private y0(@NonNull YYLinearLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static y0 a(@NonNull View r3) {
        int r0 = R.id.tv_banner_content;
        RoundImageView r1 = (RoundImageView) androidx.viewbinding.b.a(r3, R.id.tv_banner_content);
        if (r1 == null) goto L9;
        r0 = R.id.tv_banner_name;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tv_banner_name);
        if (r2 == null) goto L9;
        return new y0((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_mall_product_banner, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
