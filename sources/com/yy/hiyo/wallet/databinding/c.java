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
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final YYTextView g;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4, @NonNull YYSvgaImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static c a(@NonNull View r9) {
        int r0 = R.id.crystalIcon;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.crystalIcon);
        if (r4 == null) goto L15;
        r0 = R.id.giftIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.giftIcon);
        if (r5 == null) goto L15;
        r0 = R.id.giftName;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.giftName);
        if (r6 == null) goto L15;
        r0 = R.id.giftSvga;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.giftSvga);
        if (r7 == null) goto L15;
        r0 = R.id.price;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.price);
        if (r8 == null) goto L15;
        return new c((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_gift_im, r3, false);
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
