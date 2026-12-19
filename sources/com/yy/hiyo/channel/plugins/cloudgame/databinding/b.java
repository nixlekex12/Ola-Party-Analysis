package com.yy.hiyo.channel.plugins.cloudgame.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYRelativeLayout c;

    @NonNull
    public final RecycleImageView d;

    private b(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull YYRelativeLayout r3, @NonNull RecycleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static b a(@NonNull View r4) {
        int r0 = R.id.vcgl_click_layout;
        YYRelativeLayout r1 = (YYRelativeLayout) androidx.viewbinding.b.a(r4, R.id.vcgl_click_layout);
        if (r1 == null) goto L10;
        YYRelativeLayout r2 = (YYRelativeLayout) r4;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.vcgl_image);
        if (r3 != null) goto L7;
        r0 = R.id.vcgl_image;
        goto L10
    L7:
        return new b(r2, r1, r2, r3);
    L10:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_cloud_game_like, r3, false);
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
