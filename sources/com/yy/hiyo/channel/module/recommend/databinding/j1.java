package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class j1 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYLinearLayout j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final BubbleTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private j1(@NonNull YYRelativeLayout r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull YYImageView r7, @NonNull RecycleImageView r8, @NonNull YYLinearLayout r9, @NonNull RecycleImageView r10, @NonNull BubbleTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
        this.n = r13;
    }

    @NonNull
    public static j1 a(@NonNull View r17) {
        int r1 = R.id.civAvatar1;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar1);
        if (r5 == null) goto L29;
        r1 = R.id.civAvatar2;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar2);
        if (r6 == null) goto L29;
        r1 = R.id.civAvatar3;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar3);
        if (r7 == null) goto L29;
        r1 = R.id.civAvatar4;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar4);
        if (r8 == null) goto L29;
        r1 = R.id.civAvatar5;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.civAvatar5);
        if (r9 == null) goto L29;
        r1 = R.id.ivOnlineIcon;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.ivOnlineIcon);
        if (r10 == null) goto L29;
        r1 = R.id.ivTag;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivTag);
        if (r11 == null) goto L29;
        r1 = R.id.llOnline;
        YYLinearLayout r12 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.llOnline);
        if (r12 == null) goto L29;
        r1 = R.id.rivLabel;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.rivLabel);
        if (r13 == null) goto L29;
        r1 = R.id.tvBubble;
        BubbleTextView r14 = (BubbleTextView) androidx.viewbinding.b.a(r17, R.id.tvBubble);
        if (r14 == null) goto L29;
        r1 = R.id.tvLabel;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvLabel);
        if (r15 == null) goto L29;
        r1 = R.id.tvOnlineCount;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvOnlineCount);
        if (r16 == null) goto L29;
        return new j1((YYRelativeLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static j1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_top_chat, r3, false);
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
