package com.yy.hiyo.game.framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.framework.container.ui.loading.GameTipsView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundConerImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYProgressBar d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final GameTipsView h;

    @NonNull
    public final YYTextView i;

    private h(@NonNull YYConstraintLayout r1, @NonNull RoundConerImageView r2, @NonNull YYTextView r3, @NonNull YYProgressBar r4, @NonNull RecycleImageView r5, @NonNull YYConstraintLayout r6, @NonNull GameTipsView r7, @NonNull YYTextView r8) {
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
    public static h a(@NonNull View r11) {
        int r0 = R.id.gameIcon;
        RoundConerImageView r4 = (RoundConerImageView) androidx.viewbinding.b.a(r11, R.id.gameIcon);
        if (r4 == null) goto L17;
        r0 = R.id.gameName;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.gameName);
        if (r5 == null) goto L17;
        r0 = R.id.gameProgress;
        YYProgressBar r6 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.gameProgress);
        if (r6 == null) goto L17;
        r0 = R.id.iconClose;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.iconClose);
        if (r7 == null) goto L17;
        YYConstraintLayout r8 = (YYConstraintLayout) r11;
        r0 = R.id.tipsFlipper;
        GameTipsView r9 = (GameTipsView) androidx.viewbinding.b.a(r11, R.id.tipsFlipper);
        if (r9 == null) goto L17;
        r0 = R.id.tvLoadPercent;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvLoadPercent);
        if (r10 == null) goto L17;
        return new h(r8, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.match_game_loading_layout, r3, false);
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
