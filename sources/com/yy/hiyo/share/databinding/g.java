package com.yy.hiyo.share.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYView m;

    private g(@NonNull View r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYView r8, @NonNull YYView r9, @NonNull YYView r10, @NonNull YYView r11, @NonNull YYView r12) {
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
    public static g a(@NonNull View r15) {
        int r0 = R.id.civMyAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.civMyAvatar);
        if (r4 == null) goto L27;
        r0 = R.id.civOtherAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.civOtherAvatar);
        if (r5 == null) goto L27;
        r0 = R.id.imgVs;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.imgVs);
        if (r6 == null) goto L27;
        r0 = R.id.ivChallengers;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivChallengers);
        if (r7 == null) goto L27;
        r0 = R.id.tvOtherName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvOtherName);
        if (r8 == null) goto L27;
        r0 = R.id.tvPkNum;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvPkNum);
        if (r9 == null) goto L27;
        r0 = R.id.viewBg;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewBg);
        if (r10 == null) goto L27;
        r0 = R.id.viewMyFrame;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewMyFrame);
        if (r11 == null) goto L27;
        r0 = R.id.viewOtherAvatar;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewOtherAvatar);
        if (r12 == null) goto L27;
        r0 = R.id.viewOtherFrame;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewOtherFrame);
        if (r13 == null) goto L27;
        r0 = R.id.viewPkNum;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewPkNum);
        if (r14 == null) goto L27;
        return new g(r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_game_share_card_guest, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
