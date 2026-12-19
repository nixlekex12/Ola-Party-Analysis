package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final RecycleImageView f;

    private h(@NonNull YYRelativeLayout r1, @NonNull RecycleImageView r2, @NonNull CircleImageView r3, @NonNull YYRelativeLayout r4, @NonNull RecycleImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h a(@NonNull View r8) {
        int r0 = R.id.avatarEndTopIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.avatarEndTopIv);
        if (r4 == null) goto L11;
        r0 = R.id.avatarIv;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.avatarIv);
        if (r5 == null) goto L11;
        YYRelativeLayout r6 = (YYRelativeLayout) r8;
        r0 = R.id.avatarStartTopIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.avatarStartTopIv);
        if (r7 == null) goto L11;
        return new h(r6, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_audio_pk_ranking_item, r3, false);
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
