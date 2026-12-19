package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RoundImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYPlaceHolderView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    private a(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull RoundImageView r5, @NonNull RecycleImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYConstraintLayout r8, @NonNull RecycleImageView r9, @NonNull RoundImageView r10, @NonNull RecycleImageView r11, @NonNull RecycleImageView r12, @NonNull RecycleImageView r13, @NonNull RecycleImageView r14, @NonNull RecycleImageView r15, @NonNull YYPlaceHolderView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20) {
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
    public static a a(@NonNull View r22) {
        int r1 = R.id.bg_all;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.bg_all);
        if (r5 == null) goto L37;
        r1 = R.id.bg_blur_album;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r22, R.id.bg_blur_album);
        if (r6 == null) goto L37;
        r1 = R.id.bg_cd;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.bg_cd);
        if (r7 == null) goto L37;
        YYConstraintLayout r8 = (YYConstraintLayout) r22;
        r1 = R.id.flBottom;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.flBottom);
        if (r9 == null) goto L37;
        r1 = R.id.iv_back;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.iv_back);
        if (r10 == null) goto L37;
        r1 = R.id.iv_cover;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r22, R.id.iv_cover);
        if (r11 == null) goto L37;
        r1 = R.id.iv_next;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.iv_next);
        if (r12 == null) goto L37;
        r1 = R.id.iv_play;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.iv_play);
        if (r13 == null) goto L37;
        r1 = R.id.iv_prev;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.iv_prev);
        if (r14 == null) goto L37;
        r1 = R.id.progress;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.progress);
        if (r15 == null) goto L37;
        r1 = R.id.progress_wave;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.progress_wave);
        if (r16 == null) goto L37;
        r1 = R.id.pvBottomOther;
        YYPlaceHolderView r17 = (YYPlaceHolderView) androidx.viewbinding.b.a(r22, R.id.pvBottomOther);
        if (r17 == null) goto L37;
        r1 = R.id.tv_audio_name;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_audio_name);
        if (r18 == null) goto L37;
        r1 = R.id.tv_author;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_author);
        if (r19 == null) goto L37;
        r1 = R.id.tv_duration;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_duration);
        if (r20 == null) goto L37;
        r1 = R.id.tv_progress;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tv_progress);
        if (r21 == null) goto L37;
        return new a(r8, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.activity_audio_play, r3, false);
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
