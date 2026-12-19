package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    private h0(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h0 a(@NonNull View r8) {
        int r0 = R.id.background;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r8, R.id.background);
        if (r4 == null) goto L13;
        r0 = R.id.btn_action;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.btn_action);
        if (r5 == null) goto L13;
        r0 = R.id.gift_desc;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.gift_desc);
        if (r6 == null) goto L13;
        r0 = R.id.gift_img;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.gift_img);
        if (r7 == null) goto L13;
        return new h0(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gift_panel_styled_desc, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
