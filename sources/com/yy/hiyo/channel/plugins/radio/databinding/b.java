package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYLinearLayout l;

    private b(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYSvgaImageView r3, @NonNull RecycleImageView r4, @NonNull YYConstraintLayout r5, @NonNull YYImageView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYLinearLayout r11) {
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
        this.l = r11;
    }

    @NonNull
    public static b a(@NonNull View r14) {
        int r0 = R.id.avatarIcon;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.avatarIcon);
        if (r4 == null) goto L25;
        r0 = R.id.avatarSvga;
        YYSvgaImageView r5 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.avatarSvga);
        if (r5 == null) goto L25;
        r0 = R.id.linkMicIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.linkMicIcon);
        if (r6 == null) goto L25;
        r0 = R.id.linkMicIconLy;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.linkMicIconLy);
        if (r7 == null) goto L25;
        r0 = R.id.linkMicPriceSettingIv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.linkMicPriceSettingIv);
        if (r8 == null) goto L25;
        r0 = R.id.linkMicPriceSettingLy;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.linkMicPriceSettingLy);
        if (r9 == null) goto L25;
        r0 = R.id.linkMicPriceSettingTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.linkMicPriceSettingTv);
        if (r10 == null) goto L25;
        r0 = R.id.linkMicSettingsTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.linkMicSettingsTv);
        if (r11 == null) goto L25;
        r0 = R.id.waitCountText;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.waitCountText);
        if (r12 == null) goto L25;
        r0 = R.id.waitCountTextLy;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.waitCountTextLy);
        if (r13 == null) goto L25;
        return new b((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_bottom_pay_room_link_mic_anim, r3, false);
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
