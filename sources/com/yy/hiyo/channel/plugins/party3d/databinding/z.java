package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final ImageView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final YYTextView f;

    private z(@NonNull YYConstraintLayout r1, @NonNull ImageView r2, @NonNull ImageView r3, @NonNull YYSvgaImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static z a(@NonNull View r8) {
        int r0 = R.id.vmg_area_bg;
        ImageView r4 = (ImageView) androidx.viewbinding.b.a(r8, R.id.vmg_area_bg);
        if (r4 == null) goto L13;
        r0 = R.id.vmg_area_icon;
        ImageView r5 = (ImageView) androidx.viewbinding.b.a(r8, R.id.vmg_area_icon);
        if (r5 == null) goto L13;
        r0 = R.id.vmg_svga;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r8, R.id.vmg_svga);
        if (r6 == null) goto L13;
        r0 = R.id.vmg_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.vmg_text);
        if (r7 == null) goto L13;
        return new z((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_party_action_guide, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
