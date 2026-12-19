package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYLinearLayout g;

    private a(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYSvgaImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYLinearLayout r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a a(@NonNull View r9) {
        int r0 = R.id.avatarIcon;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.avatarIcon);
        if (r4 == null) goto L15;
        r0 = R.id.avatarSvga;
        YYSvgaImageView r5 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.avatarSvga);
        if (r5 == null) goto L15;
        r0 = R.id.linkMicIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.linkMicIcon);
        if (r6 == null) goto L15;
        r0 = R.id.waitCountText;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.waitCountText);
        if (r7 == null) goto L15;
        r0 = R.id.waitCountTextLy;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.waitCountTextLy);
        if (r8 == null) goto L15;
        return new a((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_bottom_link_mic_anim, r3, false);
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
