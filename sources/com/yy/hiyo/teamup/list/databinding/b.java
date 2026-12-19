package com.yy.hiyo.teamup.list.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull CircleImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static b a(@NonNull View r17) {
        int r1 = R.id.divider;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.divider);
        if (r5 == null) goto L29;
        r1 = R.id.iv_avatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.iv_avatar);
        if (r6 == null) goto L29;
        r1 = R.id.iv_gender;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iv_gender);
        if (r7 == null) goto L29;
        r1 = R.id.iv_label;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iv_label);
        if (r8 == null) goto L29;
        r1 = R.id.iv_online;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iv_online);
        if (r9 == null) goto L29;
        r1 = R.id.label_layout;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.label_layout);
        if (r10 == null) goto L29;
        r1 = R.id.tv_age;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_age);
        if (r11 == null) goto L29;
        r1 = R.id.tv_city;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_city);
        if (r12 == null) goto L29;
        r1 = R.id.tv_game;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_game);
        if (r13 == null) goto L29;
        r1 = R.id.tv_hi;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_hi);
        if (r14 == null) goto L29;
        r1 = R.id.tv_name;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_name);
        if (r15 == null) goto L29;
        r1 = R.id.tv_rank;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_rank);
        if (r16 == null) goto L29;
        return new b((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.teamup_item_player_vh, r3, false);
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
