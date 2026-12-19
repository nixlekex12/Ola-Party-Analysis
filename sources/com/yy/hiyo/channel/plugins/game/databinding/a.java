package com.yy.hiyo.channel.plugins.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.game.loading.PokerGameDownloadingView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CommonEffectsPlayer c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final PokerGameDownloadingView f;

    private a(@NonNull View r1, @NonNull YYImageView r2, @NonNull CommonEffectsPlayer r3, @NonNull YYImageView r4, @NonNull PokerGameDownloadingView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a a(@NonNull View r8) {
        int r0 = R.id.downloadingGameCloseIcon;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.downloadingGameCloseIcon);
        if (r4 == null) goto L13;
        r0 = R.id.downloadingGameEffectV;
        CommonEffectsPlayer r5 = (CommonEffectsPlayer) androidx.viewbinding.b.a(r8, R.id.downloadingGameEffectV);
        if (r5 == null) goto L13;
        r0 = R.id.downloadingTextView;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.downloadingTextView);
        if (r6 == null) goto L13;
        r0 = R.id.downloadingView;
        PokerGameDownloadingView r7 = (PokerGameDownloadingView) androidx.viewbinding.b.a(r8, R.id.downloadingView);
        if (r7 == null) goto L13;
        return new a(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.bocai_game_prepare_loading, r2);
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
