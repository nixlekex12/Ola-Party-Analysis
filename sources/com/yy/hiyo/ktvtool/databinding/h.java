package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.LoadingView;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final LoadingView c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYSvgaImageView f;

    private h(@NonNull View r1, @NonNull YYView r2, @NonNull LoadingView r3, @NonNull YYFrameLayout r4, @NonNull YYSvgaImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h a(@NonNull View r8) {
        int r0 = R.id.bottom_cover;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.bottom_cover);
        if (r4 == null) goto L13;
        r0 = R.id.loading_view;
        LoadingView r5 = (LoadingView) androidx.viewbinding.b.a(r8, R.id.loading_view);
        if (r5 == null) goto L13;
        r0 = R.id.player_view;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r8, R.id.player_view);
        if (r6 == null) goto L13;
        r0 = R.id.svga_sound;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r8, R.id.svga_sound);
        if (r7 == null) goto L13;
        return new h(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_audience_video_panel, r2);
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
