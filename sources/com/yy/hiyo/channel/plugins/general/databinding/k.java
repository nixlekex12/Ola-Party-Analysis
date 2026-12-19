package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    private k(@NonNull View r1, @NonNull CircleImageView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static k a(@NonNull View r4) {
        int r0 = R.id.iv_avatar;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.iv_avatar);
        if (r1 == null) goto L11;
        r0 = R.id.iv_game_icon;
        RoundImageView r2 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.iv_game_icon);
        if (r2 == null) goto L11;
        r0 = R.id.tv_text;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_text);
        if (r3 == null) goto L11;
        return new k(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_group_bubble_pannel_view, r2);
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
