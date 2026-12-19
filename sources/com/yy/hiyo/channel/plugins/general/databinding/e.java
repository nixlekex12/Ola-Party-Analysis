package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYSvgaImageView f;

    private e(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYSvgaImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static e a(@NonNull View r8) {
        int r0 = R.id.ivAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.ivAvatar);
        if (r4 == null) goto L13;
        r0 = R.id.ivInGame;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.ivInGame);
        if (r5 == null) goto L13;
        r0 = R.id.ivOnline;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.ivOnline);
        if (r6 == null) goto L13;
        r0 = R.id.onlineSvga;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r8, R.id.onlineSvga);
        if (r7 == null) goto L13;
        return new e((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.general_online_item_vh, r3, false);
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
