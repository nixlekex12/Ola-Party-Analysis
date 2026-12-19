package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class z1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final BubbleTextView f;

    @NonNull
    public final RoundConerImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final YYTextView j;

    private z1(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull BubbleTextView r5, @NonNull RoundConerImageView r6, @NonNull YYTextView r7, @NonNull YYLinearLayout r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static z1 a(@NonNull View r12) {
        int r0 = R.id.avatar1Iv;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.avatar1Iv);
        if (r4 == null) goto L21;
        r0 = R.id.avatar2Iv;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.avatar2Iv);
        if (r5 == null) goto L21;
        r0 = R.id.avatar3Iv;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.avatar3Iv);
        if (r6 == null) goto L21;
        r0 = R.id.cardBgTv;
        BubbleTextView r7 = (BubbleTextView) androidx.viewbinding.b.a(r12, R.id.cardBgTv);
        if (r7 == null) goto L21;
        r0 = R.id.channelAvatarIv;
        RoundConerImageView r8 = (RoundConerImageView) androidx.viewbinding.b.a(r12, R.id.channelAvatarIv);
        if (r8 == null) goto L21;
        r0 = R.id.channelNameTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.channelNameTv);
        if (r9 == null) goto L21;
        r0 = R.id.onlineContainer;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.onlineContainer);
        if (r10 == null) goto L21;
        r0 = R.id.onlineCountsTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.onlineCountsTv);
        if (r11 == null) goto L21;
        return new z1((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_friends_channel_item, r3, false);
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
