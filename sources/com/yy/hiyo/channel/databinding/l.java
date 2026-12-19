package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.module.main.game.NoTouchMaxHeightRecyclerView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final NoTouchMaxHeightRecyclerView h;

    @NonNull
    public final YYTextView i;

    private l(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull CircleImageView r6, @NonNull NoTouchMaxHeightRecyclerView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static l a(@NonNull View r11) {
        int r0 = R.id.ball_mic_icon;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.ball_mic_icon);
        if (r4 == null) goto L17;
        YYConstraintLayout r5 = (YYConstraintLayout) r11;
        r0 = R.id.bg_float_ball;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.bg_float_ball);
        if (r6 == null) goto L17;
        r0 = R.id.icon_online;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.icon_online);
        if (r7 == null) goto L17;
        r0 = R.id.mask;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.mask);
        if (r8 == null) goto L17;
        r0 = R.id.msg_list;
        NoTouchMaxHeightRecyclerView r9 = (NoTouchMaxHeightRecyclerView) androidx.viewbinding.b.a(r11, R.id.msg_list);
        if (r9 == null) goto L17;
        r0 = R.id.tv_online;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_online);
        if (r10 == null) goto L17;
        return new l(r5, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_game_float_win_layout, r3, false);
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
