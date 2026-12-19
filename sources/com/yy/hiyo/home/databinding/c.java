package com.yy.hiyo.home.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RoundConerImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final RoundConerImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    private c(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull RoundConerImageView r5, @NonNull YYImageView r6, @NonNull RoundConerImageView r7, @NonNull YYImageView r8, @NonNull YYView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    public static c a(@NonNull View r15) {
        int r0 = R.id.bg_avatar;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.bg_avatar);
        if (r4 == null) goto L27;
        r0 = R.id.bg_chat;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.bg_chat);
        if (r5 == null) goto L27;
        r0 = R.id.btnChallenge;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.btnChallenge);
        if (r6 == null) goto L27;
        r0 = R.id.ivAvatar;
        RoundConerImageView r7 = (RoundConerImageView) androidx.viewbinding.b.a(r15, R.id.ivAvatar);
        if (r7 == null) goto L27;
        r0 = R.id.ivClose;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivClose);
        if (r8 == null) goto L27;
        r0 = R.id.ivGameIcon;
        RoundConerImageView r9 = (RoundConerImageView) androidx.viewbinding.b.a(r15, R.id.ivGameIcon);
        if (r9 == null) goto L27;
        r0 = R.id.iv_top_bg;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_top_bg);
        if (r10 == null) goto L27;
        r0 = R.id.main_bg;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r15, R.id.main_bg);
        if (r11 == null) goto L27;
        r0 = R.id.tvGameDesc;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvGameDesc);
        if (r12 == null) goto L27;
        r0 = R.id.tvGameName;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvGameName);
        if (r13 == null) goto L27;
        r0 = R.id.tvInviteInfo;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvInviteInfo);
        if (r14 == null) goto L27;
        return new c(r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_no_action_user_active_game, r2);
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
