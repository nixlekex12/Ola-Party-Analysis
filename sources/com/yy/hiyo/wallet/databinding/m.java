package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.edit.FixEditTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final FixEditTextView i;

    @NonNull
    public final YYView j;

    private m(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull YYConstraintLayout r7, @NonNull FixEditTextView r8, @NonNull YYView r9) {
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
    public static m a(@NonNull View r12) {
        int r0 = R.id.diy_gift_content_bg_iv;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_bg_iv);
        if (r4 == null) goto L21;
        r0 = R.id.diy_gift_content_from_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_from_tv);
        if (r5 == null) goto L21;
        r0 = R.id.diy_gift_content_limit_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_limit_tv);
        if (r6 == null) goto L21;
        r0 = R.id.diy_gift_content_nick_iv;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_nick_iv);
        if (r7 == null) goto L21;
        r0 = R.id.diy_gift_content_nick_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_nick_tv);
        if (r8 == null) goto L21;
        r0 = R.id.diy_gift_content_text_ly;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_text_ly);
        if (r9 == null) goto L21;
        r0 = R.id.diy_gift_content_tv;
        FixEditTextView r10 = (FixEditTextView) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_tv);
        if (r10 == null) goto L21;
        r0 = R.id.diy_gift_content_v;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.diy_gift_content_v);
        if (r11 == null) goto L21;
        return new m(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_diy_gift_edit_content, r2);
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
