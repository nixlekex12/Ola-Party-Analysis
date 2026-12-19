package com.yy.hiyo.channel.plugins.cp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.ClipLayout;
import com.yy.weight.ClipMask;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final ClipLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final ClipMask c;

    @NonNull
    public final YYSvgaImageView d;

    private d(@NonNull ClipLayout r1, @NonNull YYView r2, @NonNull ClipMask r3, @NonNull YYSvgaImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d a(@NonNull View r4) {
        int r0 = R.id.bgView;
        YYView r1 = (YYView) androidx.viewbinding.b.a(r4, R.id.bgView);
        if (r1 == null) goto L11;
        r0 = R.id.heartClip;
        ClipMask r2 = (ClipMask) androidx.viewbinding.b.a(r4, R.id.heartClip);
        if (r2 == null) goto L11;
        r0 = R.id.progressSvga;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.progressSvga);
        if (r3 == null) goto L11;
        return new d((ClipLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_heart_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ClipLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
