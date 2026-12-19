package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    private h(@NonNull View r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h a(@NonNull View r4) {
        int r0 = R.id.forecast_anchor_avatar_iv;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.forecast_anchor_avatar_iv);
        if (r1 == null) goto L11;
        r0 = R.id.forecast_anchor_bg_iv;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.forecast_anchor_bg_iv);
        if (r2 == null) goto L11;
        r0 = R.id.forecast_anchor_bg_shadow_iv;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.forecast_anchor_bg_shadow_iv);
        if (r3 == null) goto L11;
        return new h(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_forecast_live_page, r2);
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
