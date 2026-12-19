package com.yy.hiyo.channel.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.bubble.BubbleLinearLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final BubbleLinearLayout a;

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
    public final YYFrameLayout h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYFrameLayout m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    private j(@NonNull BubbleLinearLayout r3, @NonNull YYFrameLayout r4, @NonNull YYFrameLayout r5, @NonNull YYFrameLayout r6, @NonNull YYFrameLayout r7, @NonNull YYFrameLayout r8, @NonNull YYFrameLayout r9, @NonNull YYView r10, @NonNull YYImageView r11, @NonNull YYFrameLayout r12, @NonNull RecycleImageView r13, @NonNull YYFrameLayout r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20) {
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
        this.r = r19;
        this.s = r20;
    }

    @NonNull
    public static j a(@NonNull View r22) {
        int r1 = R.id.container_close;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.container_close);
        if (r5 == null) goto L39;
        r1 = R.id.container_copy;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.container_copy);
        if (r6 == null) goto L39;
        r1 = R.id.container_feedback;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.container_feedback);
        if (r7 == null) goto L39;
        r1 = R.id.container_open;
        YYFrameLayout r8 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.container_open);
        if (r8 == null) goto L39;
        r1 = R.id.container_publicscreen;
        YYFrameLayout r9 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.container_publicscreen);
        if (r9 == null) goto L39;
        r1 = R.id.container_screen_live;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.container_screen_live);
        if (r10 == null) goto L39;
        r1 = R.id.divider;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r22, R.id.divider);
        if (r11 == null) goto L39;
        r1 = R.id.ic_sound;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.ic_sound);
        if (r12 == null) goto L39;
        r1 = R.id.mic_container;
        YYFrameLayout r13 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.mic_container);
        if (r13 == null) goto L39;
        r1 = R.id.mic_icon;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.mic_icon);
        if (r14 == null) goto L39;
        r1 = R.id.sound_container;
        YYFrameLayout r15 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.sound_container);
        if (r15 == null) goto L39;
        r1 = R.id.tv_close;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_close);
        if (r16 == null) goto L39;
        r1 = R.id.tv_copy;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_copy);
        if (r17 == null) goto L39;
        r1 = R.id.tv_feedback;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_feedback);
        if (r18 == null) goto L39;
        r1 = R.id.tv_open_hago;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_open_hago);
        if (r19 == null) goto L39;
        r1 = R.id.tv_publicscreen;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_publicscreen);
        if (r20 == null) goto L39;
        r1 = R.id.tv_screen_live;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_screen_live);
        if (r21 == null) goto L39;
        return new j((BubbleLinearLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public BubbleLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
