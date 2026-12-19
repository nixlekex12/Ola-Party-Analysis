package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final CircleImageView b;

    private f(@NonNull YYFrameLayout r1, @NonNull CircleImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static f a(@NonNull View r2) {
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r2, R.id.avatarIv);
        if (r1 == null) goto L7;
        return new f((YYFrameLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.avatarIv)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_multi_video_mini_audio_seat, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
