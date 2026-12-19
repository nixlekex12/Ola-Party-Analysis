package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.LoadingView;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final LoadingView d;

    @NonNull
    public final YYProgressBar f;

    @NonNull
    public final YYFrameLayout g;

    @NonNull
    public final YYView h;

    private d0(@NonNull View r1, @NonNull YYImageView r2, @NonNull RecycleImageView r3, @NonNull LoadingView r4, @NonNull YYProgressBar r5, @NonNull YYFrameLayout r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static d0 a(@NonNull View r10) {
        int r0 = R.id.mIvBtnPlay;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.mIvBtnPlay);
        if (r4 == null) goto L17;
        r0 = R.id.mIvVideoCover;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.mIvVideoCover);
        if (r5 == null) goto L17;
        r0 = R.id.mLoadingView;
        LoadingView r6 = (LoadingView) androidx.viewbinding.b.a(r10, R.id.mLoadingView);
        if (r6 == null) goto L17;
        r0 = R.id.mPb;
        YYProgressBar r7 = (YYProgressBar) androidx.viewbinding.b.a(r10, R.id.mPb);
        if (r7 == null) goto L17;
        r0 = R.id.mVideoContainer;
        YYFrameLayout r8 = (YYFrameLayout) androidx.viewbinding.b.a(r10, R.id.mVideoContainer);
        if (r8 == null) goto L17;
        r0 = R.id.white_divider;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.white_divider);
        if (r9 == null) goto L17;
        return new d0(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.video_player_with_progress_layout, r2);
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
