package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    private d0(@NonNull View r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d0 a(@NonNull View r4) {
        int r0 = R.id.background;
        YYView r1 = (YYView) androidx.viewbinding.b.a(r4, R.id.background);
        if (r1 == null) goto L11;
        r0 = R.id.gift_desc;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.gift_desc);
        if (r2 == null) goto L11;
        r0 = R.id.gift_img;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.gift_img);
        if (r3 == null) goto L11;
        return new d0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gift_panel_desc_v2, r2);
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
