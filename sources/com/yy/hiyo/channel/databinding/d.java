package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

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

    private d(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYLinearLayout r3, @NonNull YYLinearLayout r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    public static d a(@NonNull View r15) {
        int r0 = R.id.img_challenge_question;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.img_challenge_question);
        if (r4 == null) goto L27;
        r0 = R.id.ll_one;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.ll_one);
        if (r5 == null) goto L27;
        r0 = R.id.ll_three;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.ll_three);
        if (r6 == null) goto L27;
        r0 = R.id.ll_two;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.ll_two);
        if (r7 == null) goto L27;
        r0 = R.id.ok_btn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.ok_btn);
        if (r8 == null) goto L27;
        r0 = R.id.tv_one;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_one);
        if (r9 == null) goto L27;
        r0 = R.id.tv_streak_one;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_streak_one);
        if (r10 == null) goto L27;
        r0 = R.id.tv_streak_three;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_streak_three);
        if (r11 == null) goto L27;
        r0 = R.id.tv_streak_two;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_streak_two);
        if (r12 == null) goto L27;
        r0 = R.id.tv_three;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_three);
        if (r13 == null) goto L27;
        r0 = R.id.tv_two;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_two);
        if (r14 == null) goto L27;
        return new d(r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.challenge_setting_panel, r2);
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
