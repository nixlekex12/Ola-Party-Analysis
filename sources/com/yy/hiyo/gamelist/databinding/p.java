package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.hiyo.gamelist.home.videogame.widge.VideoPlayerWithProgressLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final NewGameDownloadingLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final VideoPlayerWithProgressLayout k;

    private p(@NonNull View r1, @NonNull NewGameDownloadingLayout r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull RoundImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull VideoPlayerWithProgressLayout r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static p a(@NonNull View r13) {
        int r0 = R.id.mDownloadLayout;
        NewGameDownloadingLayout r4 = (NewGameDownloadingLayout) androidx.viewbinding.b.a(r13, R.id.mDownloadLayout);
        if (r4 == null) goto L23;
        r0 = R.id.mIvBtnBack;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mIvBtnBack);
        if (r5 == null) goto L23;
        r0 = R.id.mIvBtnRetry;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mIvBtnRetry);
        if (r6 == null) goto L23;
        r0 = R.id.mIvDownloadShadow;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mIvDownloadShadow);
        if (r7 == null) goto L23;
        r0 = R.id.mIvGameCover;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.mIvGameCover);
        if (r8 == null) goto L23;
        r0 = R.id.mTvGameDesc;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvGameDesc);
        if (r9 == null) goto L23;
        r0 = R.id.mTvGameName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvGameName);
        if (r10 == null) goto L23;
        r0 = R.id.mTvPlayerNum;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvPlayerNum);
        if (r11 == null) goto L23;
        r0 = R.id.mVideoPlayerLayout;
        VideoPlayerWithProgressLayout r12 = (VideoPlayerWithProgressLayout) androidx.viewbinding.b.a(r13, R.id.mVideoPlayerLayout);
        if (r12 == null) goto L23;
        return new p(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.home_video_game_download_page, r2);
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
