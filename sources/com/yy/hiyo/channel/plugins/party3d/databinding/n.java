package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final Space d;

    private n(@NonNull YYConstraintLayout r1, @NonNull YYSvgaImageView r2, @NonNull YYTextView r3, @NonNull Space r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static n a(@NonNull View r4) {
        int r0 = R.id.sv_send_guide;
        YYSvgaImageView r1 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.sv_send_guide);
        if (r1 == null) goto L11;
        r0 = R.id.tv_dress_guide;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_dress_guide);
        if (r2 == null) goto L11;
        r0 = R.id.v_send_guide_center;
        Space r3 = (Space) androidx.viewbinding.b.a(r4, R.id.v_send_guide_center);
        if (r3 == null) goto L11;
        return new n((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party3d_send_dress_guide, r3, false);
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
