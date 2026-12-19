package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundConerImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private u(@NonNull View r1, @NonNull RoundConerImageView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static u a(@NonNull View r10) {
        int r0 = R.id.bg_image;
        RoundConerImageView r4 = (RoundConerImageView) androidx.viewbinding.b.a(r10, R.id.bg_image);
        if (r4 == null) goto L17;
        r0 = R.id.close_icon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.close_icon);
        if (r5 == null) goto L17;
        r0 = R.id.game_name;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.game_name);
        if (r6 == null) goto L17;
        r0 = R.id.player_count;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.player_count);
        if (r7 == null) goto L17;
        r0 = R.id.rule_icon;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.rule_icon);
        if (r8 == null) goto L17;
        r0 = R.id.tips;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tips);
        if (r9 == null) goto L17;
        return new u(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_uncompatible_panel, r2);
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
