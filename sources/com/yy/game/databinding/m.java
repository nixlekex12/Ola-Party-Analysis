package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final RoundImageView m;

    private m(@NonNull YYConstraintLayout r1, @NonNull YYSvgaImageView r2, @NonNull RoundImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull RoundImageView r6, @NonNull RoundImageView r7, @NonNull CircleImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull RoundImageView r12) {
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
        this.m = r12;
    }

    @NonNull
    public static m a(@NonNull View r15) {
        int r0 = R.id.apertureSvgaImageView;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.apertureSvgaImageView);
        if (r4 == null) goto L27;
        r0 = R.id.mIvBg;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.mIvBg);
        if (r5 == null) goto L27;
        r0 = R.id.mIvChannelTag;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.mIvChannelTag);
        if (r6 == null) goto L27;
        r0 = R.id.mIvChannelTagCenter;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.mIvChannelTagCenter);
        if (r7 == null) goto L27;
        r0 = R.id.mIvChannelTypeBg;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.mIvChannelTypeBg);
        if (r8 == null) goto L27;
        r0 = R.id.mIvMask;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.mIvMask);
        if (r9 == null) goto L27;
        r0 = R.id.mIvUserIcon;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.mIvUserIcon);
        if (r10 == null) goto L27;
        r0 = R.id.mTvPlayNum;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvPlayNum);
        if (r11 == null) goto L27;
        r0 = R.id.mTvRoomName;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvRoomName);
        if (r12 == null) goto L27;
        r0 = R.id.mTvRoomSlogan;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvRoomSlogan);
        if (r13 == null) goto L27;
        r0 = R.id.rivGameIcon;
        RoundImageView r14 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.rivGameIcon);
        if (r14 == null) goto L27;
        return new m((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_recommend_channel_list, r3, false);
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
