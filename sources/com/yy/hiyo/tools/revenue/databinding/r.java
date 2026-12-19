package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYSvgaImageView c;

    private r(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYSvgaImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static r a(@NonNull View r3) {
        int r0 = R.id.bgImg;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.bgImg);
        if (r1 == null) goto L9;
        r0 = R.id.cpMicSvga;
        YYSvgaImageView r2 = (YYSvgaImageView) androidx.viewbinding.b.a(r3, R.id.cpMicSvga);
        if (r2 == null) goto L9;
        return new r(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_cp_mic_effect_preview, r2);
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
