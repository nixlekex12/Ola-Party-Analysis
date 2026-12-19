package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    private i(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static i a(@NonNull View r9) {
        int r0 = R.id.gift_comboX_img;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.gift_comboX_img);
        if (r4 == null) goto L15;
        r0 = R.id.gift_comboX_num_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.gift_comboX_num_tv);
        if (r5 == null) goto L15;
        r0 = R.id.gift_copy_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.gift_copy_tv);
        if (r6 == null) goto L15;
        r0 = R.id.gift_num_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.gift_num_tv);
        if (r7 == null) goto L15;
        r0 = R.id.gift_ripple;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.gift_ripple);
        if (r8 == null) goto L15;
        return new i(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_combo_view, r2);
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
