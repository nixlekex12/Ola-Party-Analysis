package com.yy.hiyo.game.framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.game.loading.PokerGameDownloadingView;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final CommonEffectsPlayer c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final PokerGameDownloadingView f;

    private d(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull CommonEffectsPlayer r3, @NonNull YYImageView r4, @NonNull PokerGameDownloadingView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.downloadingGameBg;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.downloadingGameBg);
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
        return new d((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_poker_loading_layout, r3, false);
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
