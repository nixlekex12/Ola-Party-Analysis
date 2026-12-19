package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.wallet.prop.gift.ui.diy.view.BigEffectUserInfoView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final BigEffectUserInfoView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYSvgaImageView i;

    private p(@NonNull View r1, @NonNull RoundImageView r2, @NonNull YYConstraintLayout r3, @NonNull BigEffectUserInfoView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYSvgaImageView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static p a(@NonNull View r11) {
        int r0 = R.id.avatar;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.avatar);
        if (r4 == null) goto L19;
        r0 = R.id.contentContainer;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r11, R.id.contentContainer);
        if (r5 == null) goto L19;
        r0 = R.id.diy_gift_flase_v;
        BigEffectUserInfoView r6 = (BigEffectUserInfoView) androidx.viewbinding.b.a(r11, R.id.diy_gift_flase_v);
        if (r6 == null) goto L19;
        r0 = R.id.from;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.from);
        if (r7 == null) goto L19;
        r0 = R.id.message;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.message);
        if (r8 == null) goto L19;
        r0 = R.id.nickname;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.nickname);
        if (r9 == null) goto L19;
        r0 = R.id.svgaView;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r11, R.id.svgaView);
        if (r10 == null) goto L19;
        return new p(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_diy_gift_effect_view, r2);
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
