package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.adapter.item.minirank.widget.FloatRatingBar;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final NewGameDownloadingLayout c;

    @NonNull
    public final FloatRatingBar d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private l(@NonNull YYRelativeLayout r1, @NonNull RoundImageView r2, @NonNull NewGameDownloadingLayout r3, @NonNull FloatRatingBar r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
        int r0 = R.id.mIvCover;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.mIvCover);
        if (r4 == null) goto L19;
        r0 = R.id.mLayoutGameDownloading;
        NewGameDownloadingLayout r5 = (NewGameDownloadingLayout) androidx.viewbinding.b.a(r11, R.id.mLayoutGameDownloading);
        if (r5 == null) goto L19;
        r0 = R.id.mRatingBar;
        FloatRatingBar r6 = (FloatRatingBar) androidx.viewbinding.b.a(r11, R.id.mRatingBar);
        if (r6 == null) goto L19;
        r0 = R.id.mTvBtnPlay;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mTvBtnPlay);
        if (r7 == null) goto L19;
        r0 = R.id.mTvGameName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mTvGameName);
        if (r8 == null) goto L19;
        r0 = R.id.mTvRank;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mTvRank);
        if (r9 == null) goto L19;
        r0 = R.id.mTvScore;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mTvScore);
        if (r10 == null) goto L19;
        return new l((YYRelativeLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.home_mini_rank_game_layout, r3, false);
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
