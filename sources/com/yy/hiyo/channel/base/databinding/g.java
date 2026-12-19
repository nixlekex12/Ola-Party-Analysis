package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.widget.LoopMicLabelView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final LoopMicLabelView j;

    @NonNull
    public final YYTextView k;

    private g(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4, @NonNull YYConstraintLayout r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull LoopMicLabelView r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static g a(@NonNull View r13) {
        int r0 = R.id.avatarCircleIv;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.avatarCircleIv);
        if (r4 == null) goto L23;
        r0 = R.id.avatarRoundIv;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.avatarRoundIv);
        if (r5 == null) goto L23;
        r0 = R.id.channelIdTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.channelIdTv);
        if (r6 == null) goto L23;
        r0 = R.id.channelInfoContainer;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.channelInfoContainer);
        if (r7 == null) goto L23;
        r0 = R.id.channelNameTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.channelNameTv);
        if (r8 == null) goto L23;
        r0 = R.id.familyIv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.familyIv);
        if (r9 == null) goto L23;
        r0 = R.id.oldChannelTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.oldChannelTv);
        if (r10 == null) goto L23;
        r0 = R.id.tvCarousel;
        LoopMicLabelView r11 = (LoopMicLabelView) androidx.viewbinding.b.a(r13, R.id.tvCarousel);
        if (r11 == null) goto L23;
        r0 = R.id.tvGameLabel;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvGameLabel);
        if (r12 == null) goto L23;
        return new g((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_my_channel_list, r3, false);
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
