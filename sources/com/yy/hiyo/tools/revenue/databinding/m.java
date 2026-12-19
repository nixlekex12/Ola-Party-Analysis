package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final TextView g;

    private m(@NonNull View r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYSvgaImageView r5, @NonNull TextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static m a(@NonNull View r9) {
        int r0 = R.id.civ_avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.civ_avatar);
        if (r4 == null) goto L15;
        r0 = R.id.iv_bg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.iv_bg);
        if (r5 == null) goto L15;
        r0 = R.id.iv_gift_icon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.iv_gift_icon);
        if (r6 == null) goto L15;
        r0 = R.id.svga_bg;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.svga_bg);
        if (r7 == null) goto L15;
        r0 = R.id.tv_name;
        TextView r8 = (TextView) androidx.viewbinding.b.a(r9, R.id.tv_name);
        if (r8 == null) goto L15;
        return new m(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.gift_wall_card_gift_item_view, r2);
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
