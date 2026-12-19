package com.yy.hiyo.home.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RoundConerImageView i;

    @NonNull
    public final RoundConerImageView j;

    @NonNull
    public final RoundConerImageView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    private d(@NonNull View r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull RoundConerImageView r8, @NonNull RoundConerImageView r9, @NonNull RoundConerImageView r10, @NonNull RecycleImageView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15) {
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
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static d a(@NonNull View r17) {
        int r0 = R.id.btnChat;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.btnChat);
        if (r2 == null) goto L33;
        r0 = R.id.ivAvatarFirstBg;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivAvatarFirstBg);
        if (r3 == null) goto L33;
        r0 = R.id.ivAvatarSecondBg;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivAvatarSecondBg);
        if (r4 == null) goto L33;
        r0 = R.id.ivBg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivBg);
        if (r5 == null) goto L33;
        r0 = R.id.ivClose;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivClose);
        if (r6 == null) goto L33;
        r0 = R.id.ivLocation;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivLocation);
        if (r7 == null) goto L33;
        r0 = R.id.ivMyAvatar;
        RoundConerImageView r8 = (RoundConerImageView) androidx.viewbinding.b.a(r17, R.id.ivMyAvatar);
        if (r8 == null) goto L33;
        r0 = R.id.ivOtherAvatar;
        RoundConerImageView r9 = (RoundConerImageView) androidx.viewbinding.b.a(r17, R.id.ivOtherAvatar);
        if (r9 == null) goto L33;
        r0 = R.id.ivOtherAvatarCover;
        RoundConerImageView r10 = (RoundConerImageView) androidx.viewbinding.b.a(r17, R.id.ivOtherAvatarCover);
        if (r10 == null) goto L33;
        r0 = R.id.ivRibbon;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivRibbon);
        if (r11 == null) goto L33;
        r0 = R.id.tvDesc;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvDesc);
        if (r12 == null) goto L33;
        r0 = R.id.tvDistance;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvDistance);
        if (r13 == null) goto L33;
        r0 = R.id.tvMatchTitle;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvMatchTitle);
        if (r14 == null) goto L33;
        r0 = R.id.tvNear;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvNear);
        if (r15 == null) goto L33;
        return new d(r17, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_no_action_user_active_social, r2);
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
