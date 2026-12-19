package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final Barrier c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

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

    private u(@NonNull YYConstraintLayout r1, @NonNull Barrier r2, @NonNull Barrier r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    public static u a(@NonNull View r15) {
        int r0 = R.id.barrierEnd;
        Barrier r4 = (Barrier) androidx.viewbinding.b.a(r15, R.id.barrierEnd);
        if (r4 == null) goto L27;
        r0 = R.id.barrierStart;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r15, R.id.barrierStart);
        if (r5 == null) goto L27;
        r0 = R.id.ivSelect360;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivSelect360);
        if (r6 == null) goto L27;
        r0 = R.id.ivSelect540;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivSelect540);
        if (r7 == null) goto L27;
        r0 = R.id.ivSelect720;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivSelect720);
        if (r8 == null) goto L27;
        r0 = R.id.ivSelectAuto;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivSelectAuto);
        if (r9 == null) goto L27;
        r0 = R.id.tv360;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv360);
        if (r10 == null) goto L27;
        r0 = R.id.tv540;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv540);
        if (r11 == null) goto L27;
        r0 = R.id.tv720;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv720);
        if (r12 == null) goto L27;
        r0 = R.id.tvAuto;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvAuto);
        if (r13 == null) goto L27;
        r0 = R.id.tvTitle;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvTitle);
        if (r14 == null) goto L27;
        return new u((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_cloud_game_resolution_panel, r3, false);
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
