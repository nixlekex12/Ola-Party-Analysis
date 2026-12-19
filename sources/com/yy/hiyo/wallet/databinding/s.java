package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.wallet.prop.gift.ui.diy.view.BigEffectUserInfoView;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final BigEffectUserInfoView b;

    @NonNull
    public final CommonEffectsPlayer c;

    @NonNull
    public final YYSvgaImageView d;

    private s(@NonNull View r1, @NonNull BigEffectUserInfoView r2, @NonNull CommonEffectsPlayer r3, @NonNull YYSvgaImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static s a(@NonNull View r4) {
        int r0 = R.id.diy_gift_flase_v;
        BigEffectUserInfoView r1 = (BigEffectUserInfoView) androidx.viewbinding.b.a(r4, R.id.diy_gift_flase_v);
        if (r1 == null) goto L11;
        r0 = R.id.effectBgView;
        CommonEffectsPlayer r2 = (CommonEffectsPlayer) androidx.viewbinding.b.a(r4, R.id.effectBgView);
        if (r2 == null) goto L11;
        r0 = R.id.effectKeyView;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.effectKeyView);
        if (r3 == null) goto L11;
        return new s(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_diy_new_gift_effect_view, r2);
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
