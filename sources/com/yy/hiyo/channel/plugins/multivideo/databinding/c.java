package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final DotProgressBar c;

    @NonNull
    public final YYRecyclerView d;

    private c(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull DotProgressBar r3, @NonNull YYRecyclerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static c a(@NonNull View r4) {
        int r0 = R.id.mCloseIv;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.mCloseIv);
        if (r1 == null) goto L11;
        r0 = R.id.mLightLoadingView;
        DotProgressBar r2 = (DotProgressBar) androidx.viewbinding.b.a(r4, R.id.mLightLoadingView);
        if (r2 == null) goto L11;
        r0 = R.id.mLightRcv;
        YYRecyclerView r3 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.mLightRcv);
        if (r3 == null) goto L11;
        return new c(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_multi_video_light_view, r2);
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
