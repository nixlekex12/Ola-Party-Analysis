package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYSvgaImageView c;

    private l(@NonNull View r1, @NonNull YYView r2, @NonNull YYSvgaImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static l a(@NonNull View r3) {
        int r0 = R.id.bottom_cover;
        YYView r1 = (YYView) androidx.viewbinding.b.a(r3, R.id.bottom_cover);
        if (r1 == null) goto L9;
        r0 = R.id.svga_sound;
        YYSvgaImageView r2 = (YYSvgaImageView) androidx.viewbinding.b.a(r3, R.id.svga_sound);
        if (r2 == null) goto L9;
        return new l(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_singer_singing_video_preview, r2);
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
