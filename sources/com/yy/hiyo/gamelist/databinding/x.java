package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final YYSvgaImageView g;

    private x(@NonNull View r1, @NonNull Barrier r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull YYSvgaImageView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static x a(@NonNull View r9) {
        int r0 = R.id.activity_barrier;
        Barrier r4 = (Barrier) androidx.viewbinding.b.a(r9, R.id.activity_barrier);
        if (r4 == null) goto L15;
        r0 = R.id.red_point;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.red_point);
        if (r5 == null) goto L15;
        r0 = R.id.riv_activity;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.riv_activity);
        if (r6 == null) goto L15;
        r0 = R.id.riv_game_icon;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.riv_game_icon);
        if (r7 == null) goto L15;
        r0 = R.id.svga_activity;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.svga_activity);
        if (r8 == null) goto L15;
        return new x(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_game_list_top_h5_entry_icon, r2);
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
