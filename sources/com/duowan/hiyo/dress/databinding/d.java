package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.mall.detail.desc.DressProductIntroBanner;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final DressProductIntroBanner b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private d(@NonNull YYFrameLayout r1, @NonNull DressProductIntroBanner r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.dialog_intro_banner;
        DressProductIntroBanner r4 = (DressProductIntroBanner) androidx.viewbinding.b.a(r8, R.id.dialog_intro_banner);
        if (r4 == null) goto L13;
        r0 = R.id.dialog_intro_desc;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.dialog_intro_desc);
        if (r5 == null) goto L13;
        r0 = R.id.dialog_intro_title;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.dialog_intro_title);
        if (r6 == null) goto L13;
        r0 = R.id.dialog_intro_to_view;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.dialog_intro_to_view);
        if (r7 == null) goto L13;
        return new d((YYFrameLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_dress_mall_product_info_intro, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
