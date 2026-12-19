package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final FrameLayout d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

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

    private a(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYConstraintLayout r3, @NonNull FrameLayout r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    public static a a(@NonNull View r15) {
        int r0 = R.id.bgBlue;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.bgBlue);
        if (r4 == null) goto L27;
        r0 = R.id.bgRed;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.bgRed);
        if (r5 == null) goto L27;
        r0 = R.id.close;
        FrameLayout r6 = (FrameLayout) androidx.viewbinding.b.a(r15, R.id.close);
        if (r6 == null) goto L27;
        r0 = R.id.labelBlue;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.labelBlue);
        if (r7 == null) goto L27;
        r0 = R.id.labelRed;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.labelRed);
        if (r8 == null) goto L27;
        r0 = R.id.tvBlueMaxNum;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvBlueMaxNum);
        if (r9 == null) goto L27;
        r0 = R.id.tvBlueNum;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvBlueNum);
        if (r10 == null) goto L27;
        r0 = R.id.tvOk;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvOk);
        if (r11 == null) goto L27;
        r0 = R.id.tvRedMaxNum;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvRedMaxNum);
        if (r12 == null) goto L27;
        r0 = R.id.tvRedNum;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvRedNum);
        if (r13 == null) goto L27;
        r0 = R.id.tvTitle;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvTitle);
        if (r14 == null) goto L27;
        return new a((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_football_select_team, r3, false);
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
