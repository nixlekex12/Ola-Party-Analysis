package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class r1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CardView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private r1(@NonNull YYConstraintLayout r1, @NonNull CardView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull RoundImageView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static r1 a(@NonNull View r12) {
        int r0 = R.id.bg;
        CardView r4 = (CardView) androidx.viewbinding.b.a(r12, R.id.bg);
        if (r4 == null) goto L21;
        r0 = R.id.civAvatar1;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.civAvatar1);
        if (r5 == null) goto L21;
        r0 = R.id.civAvatar2;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.civAvatar2);
        if (r6 == null) goto L21;
        r0 = R.id.civAvatar3;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.civAvatar3);
        if (r7 == null) goto L21;
        r0 = R.id.ivChannelAvatar;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.ivChannelAvatar);
        if (r8 == null) goto L21;
        r0 = R.id.ivOnlineIcon;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivOnlineIcon);
        if (r9 == null) goto L21;
        r0 = R.id.tvChannelName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvChannelName);
        if (r10 == null) goto L21;
        r0 = R.id.tvOnlineCount;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvOnlineCount);
        if (r11 == null) goto L21;
        return new r1((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_group_style_9, r3, false);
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
