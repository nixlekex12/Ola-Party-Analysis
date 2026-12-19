package com.yy.hiyo.linkmic.databinding;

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

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private k(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYLinearLayout r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static k a(@NonNull View r17) {
        int r1 = R.id.audioLinkBtn;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.audioLinkBtn);
        if (r5 == null) goto L29;
        r1 = R.id.audioLinkBtnTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.audioLinkBtnTv);
        if (r6 == null) goto L29;
        r1 = R.id.audioPriceTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.audioPriceTv);
        if (r7 == null) goto L29;
        r1 = R.id.avatarLeft;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.avatarLeft);
        if (r8 == null) goto L29;
        r1 = R.id.avatarRight;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.avatarRight);
        if (r9 == null) goto L29;
        r1 = R.id.linkWaveBg;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.linkWaveBg);
        if (r10 == null) goto L29;
        r1 = R.id.rejectBtn;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.rejectBtn);
        if (r11 == null) goto L29;
        r1 = R.id.subTitle;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.subTitle);
        if (r12 == null) goto L29;
        r1 = R.id.title;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.title);
        if (r13 == null) goto L29;
        r1 = R.id.videoLinkBtn;
        YYLinearLayout r14 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.videoLinkBtn);
        if (r14 == null) goto L29;
        r1 = R.id.videoLinkBtnTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.videoLinkBtnTv);
        if (r15 == null) goto L29;
        r1 = R.id.videoPriceTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.videoPriceTv);
        if (r16 == null) goto L29;
        return new k((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.link_mic_receive_invite_dialog, r3, false);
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
