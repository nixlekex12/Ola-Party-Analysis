package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final GameDownloadingView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    private r(@NonNull YYRelativeLayout r1, @NonNull GameDownloadingView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static r a(@NonNull View r9) {
        int r0 = R.id.game_download_view_holder;
        GameDownloadingView r4 = (GameDownloadingView) androidx.viewbinding.b.a(r9, R.id.game_download_view_holder);
        if (r4 == null) goto L15;
        r0 = R.id.iv_coin;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iv_coin);
        if (r5 == null) goto L15;
        r0 = R.id.iv_favourite;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iv_favourite);
        if (r6 == null) goto L15;
        r0 = R.id.riv_game_icon;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.riv_game_icon);
        if (r7 == null) goto L15;
        r0 = R.id.tv_game_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_game_name);
        if (r8 == null) goto L15;
        return new r((YYRelativeLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_my_game_list, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
