package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private w(@NonNull View r1, @NonNull Barrier r2, @NonNull CircleImageView r3, @NonNull YYLinearLayout r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull CircleImageView r7, @NonNull YYSvgaImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static w a(@NonNull View r13) {
        int r0 = R.id.activity_barrier;
        Barrier r4 = (Barrier) androidx.viewbinding.b.a(r13, R.id.activity_barrier);
        if (r4 == null) goto L23;
        r0 = R.id.civ_user_avatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.civ_user_avatar);
        if (r5 == null) goto L23;
        r0 = R.id.layout_coin;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.layout_coin);
        if (r6 == null) goto L23;
        r0 = R.id.red_point;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.red_point);
        if (r7 == null) goto L23;
        r0 = R.id.riv_activity;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.riv_activity);
        if (r8 == null) goto L23;
        r0 = R.id.riv_game_icon;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.riv_game_icon);
        if (r9 == null) goto L23;
        r0 = R.id.svga_activity;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.svga_activity);
        if (r10 == null) goto L23;
        r0 = R.id.tv_coin_num;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_coin_num);
        if (r11 == null) goto L23;
        r0 = R.id.tv_nickname;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_nickname);
        if (r12 == null) goto L23;
        return new w(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_game_list_top, r2);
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
