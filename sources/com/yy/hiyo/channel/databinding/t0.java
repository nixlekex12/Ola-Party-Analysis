package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    private t0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull RoundImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static t0 a(@NonNull View r4) {
        int r0 = R.id.gameDesc;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.gameDesc);
        if (r1 == null) goto L11;
        r0 = R.id.gameName;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.gameName);
        if (r2 == null) goto L11;
        r0 = R.id.ivGame;
        RoundImageView r3 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.ivGame);
        if (r3 == null) goto L11;
        return new t0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_teamup_group, r3, false);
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
