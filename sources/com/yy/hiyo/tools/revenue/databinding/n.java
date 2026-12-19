package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;

    private n(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYConstraintLayout r3, @NonNull YYLinearLayout r4, @NonNull YYSvgaImageView r5, @NonNull YYSvgaImageView r6, @NonNull TextView r7, @NonNull TextView r8, @NonNull TextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static n a(@NonNull View r12) {
        int r0 = R.id.iv_bg;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.iv_bg);
        if (r4 == null) goto L21;
        r0 = R.id.layout_content;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.layout_content);
        if (r5 == null) goto L21;
        r0 = R.id.layout_item_container;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.layout_item_container);
        if (r6 == null) goto L21;
        r0 = R.id.svga_anim;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.svga_anim);
        if (r7 == null) goto L21;
        r0 = R.id.svga_bg;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.svga_bg);
        if (r8 == null) goto L21;
        r0 = R.id.tv_card_desc;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r12, R.id.tv_card_desc);
        if (r9 == null) goto L21;
        r0 = R.id.tv_gift_desc;
        TextView r10 = (TextView) androidx.viewbinding.b.a(r12, R.id.tv_gift_desc);
        if (r10 == null) goto L21;
        r0 = R.id.tv_title;
        TextView r11 = (TextView) androidx.viewbinding.b.a(r12, R.id.tv_title);
        if (r11 == null) goto L21;
        return new n(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.gift_wall_card_layout, r2);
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
