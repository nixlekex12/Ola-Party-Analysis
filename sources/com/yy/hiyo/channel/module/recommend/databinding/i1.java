package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class i1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final GameDownloadingView d;

    private i1(@NonNull YYLinearLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull GameDownloadingView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static i1 a(@NonNull View r4) {
        int r0 = R.id.iv_game;
        RoundImageView r1 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.iv_game);
        if (r1 == null) goto L11;
        r0 = R.id.tv_game;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_game);
        if (r2 == null) goto L11;
        r0 = R.id.viewGameDownloading;
        GameDownloadingView r3 = (GameDownloadingView) androidx.viewbinding.b.a(r4, R.id.viewGameDownloading);
        if (r3 == null) goto L11;
        return new i1((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_quick_game_layout, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
