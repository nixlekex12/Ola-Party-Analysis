package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class w0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final YYFrameLayout g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final RoundImageView k;

    @NonNull
    public final RoundImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    private w0(@NonNull YYConstraintLayout r3, @NonNull YYFrameLayout r4, @NonNull YYFrameLayout r5, @NonNull YYFrameLayout r6, @NonNull YYFrameLayout r7, @NonNull YYFrameLayout r8, @NonNull RoundImageView r9, @NonNull RoundImageView r10, @NonNull RoundImageView r11, @NonNull RoundImageView r12, @NonNull RoundImageView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
    }

    @NonNull
    public static w0 a(@NonNull View r20) {
        int r1 = R.id.flChatContainer;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r20, R.id.flChatContainer);
        if (r5 == null) goto L35;
        r1 = R.id.flChatContainerSmall;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r20, R.id.flChatContainerSmall);
        if (r6 == null) goto L35;
        r1 = R.id.flRadioContainer;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r20, R.id.flRadioContainer);
        if (r7 == null) goto L35;
        r1 = R.id.flRadioContainerSmall;
        YYFrameLayout r8 = (YYFrameLayout) androidx.viewbinding.b.a(r20, R.id.flRadioContainerSmall);
        if (r8 == null) goto L35;
        r1 = R.id.flVideoChatContainerSmall;
        YYFrameLayout r9 = (YYFrameLayout) androidx.viewbinding.b.a(r20, R.id.flVideoChatContainerSmall);
        if (r9 == null) goto L35;
        r1 = R.id.ivChatWithMe;
        RoundImageView r10 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.ivChatWithMe);
        if (r10 == null) goto L35;
        r1 = R.id.ivChatWithMeSmall;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.ivChatWithMeSmall);
        if (r11 == null) goto L35;
        r1 = R.id.ivRadio;
        RoundImageView r12 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.ivRadio);
        if (r12 == null) goto L35;
        r1 = R.id.ivRadioSmall;
        RoundImageView r13 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.ivRadioSmall);
        if (r13 == null) goto L35;
        r1 = R.id.ivVideoChatSmall;
        RoundImageView r14 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.ivVideoChatSmall);
        if (r14 == null) goto L35;
        r1 = R.id.tvChatWithMe;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvChatWithMe);
        if (r15 == null) goto L35;
        r1 = R.id.tvChatWithMeSmall;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvChatWithMeSmall);
        if (r16 == null) goto L35;
        r1 = R.id.tvRadio;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvRadio);
        if (r17 == null) goto L35;
        r1 = R.id.tvRadioSmall;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvRadioSmall);
        if (r18 == null) goto L35;
        r1 = R.id.tvVideoChatSmall;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvVideoChatSmall);
        if (r19 == null) goto L35;
        return new w0((YYConstraintLayout) r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static w0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_multi_quick_join, r3, false);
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
