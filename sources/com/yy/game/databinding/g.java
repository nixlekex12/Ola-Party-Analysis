package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.game.gamemodule.pkgame.gameresult.pkevent.PkEventResultProgressBar;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final AppCompatTextView d;

    @NonNull
    public final TextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final AppCompatTextView i;

    @NonNull
    public final SVGAImageView j;

    @NonNull
    public final PkEventResultProgressBar k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYPlaceHolderView m;

    @NonNull
    public final AppCompatTextView n;

    @NonNull
    public final TextView o;

    @NonNull
    public final RecycleImageView p;

    @NonNull
    public final BubbleTextView q;

    @NonNull
    public final TextView r;

    @NonNull
    public final Space s;

    private g(@NonNull ConstraintLayout r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5, @NonNull AppCompatTextView r6, @NonNull TextView r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull AppCompatTextView r10, @NonNull SVGAImageView r11, @NonNull PkEventResultProgressBar r12, @NonNull RecycleImageView r13, @NonNull YYPlaceHolderView r14, @NonNull AppCompatTextView r15, @NonNull TextView r16, @NonNull RecycleImageView r17, @NonNull BubbleTextView r18, @NonNull TextView r19, @NonNull Space r20) {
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
    public static g a(@NonNull View r22) {
        int r1 = R.id.addPointsText;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.addPointsText);
        if (r5 == null) goto L39;
        r1 = R.id.backIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.backIcon);
        if (r6 == null) goto L39;
        r1 = R.id.changeGameBtn;
        AppCompatTextView r7 = (AppCompatTextView) androidx.viewbinding.b.a(r22, R.id.changeGameBtn);
        if (r7 == null) goto L39;
        r1 = R.id.daoju_text;
        TextView r8 = (TextView) androidx.viewbinding.b.a(r22, R.id.daoju_text);
        if (r8 == null) goto L39;
        r1 = R.id.levelIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.levelIcon);
        if (r9 == null) goto L39;
        r1 = R.id.levelIconBg;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.levelIconBg);
        if (r10 == null) goto L39;
        r1 = R.id.levelName;
        AppCompatTextView r11 = (AppCompatTextView) androidx.viewbinding.b.a(r22, R.id.levelName);
        if (r11 == null) goto L39;
        r1 = R.id.levelSvga;
        SVGAImageView r12 = (SVGAImageView) androidx.viewbinding.b.a(r22, R.id.levelSvga);
        if (r12 == null) goto L39;
        r1 = R.id.pk_progress_bar;
        PkEventResultProgressBar r13 = (PkEventResultProgressBar) androidx.viewbinding.b.a(r22, R.id.pk_progress_bar);
        if (r13 == null) goto L39;
        r1 = R.id.pk_result_icon;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.pk_result_icon);
        if (r14 == null) goto L39;
        r1 = R.id.pk_tools_holder;
        YYPlaceHolderView r15 = (YYPlaceHolderView) androidx.viewbinding.b.a(r22, R.id.pk_tools_holder);
        if (r15 == null) goto L39;
        r1 = R.id.playAgainBtn;
        AppCompatTextView r16 = (AppCompatTextView) androidx.viewbinding.b.a(r22, R.id.playAgainBtn);
        if (r16 == null) goto L39;
        r1 = R.id.progressText;
        TextView r17 = (TextView) androidx.viewbinding.b.a(r22, R.id.progressText);
        if (r17 == null) goto L39;
        r1 = R.id.shareBtn;
        RecycleImageView r18 = (RecycleImageView) androidx.viewbinding.b.a(r22, R.id.shareBtn);
        if (r18 == null) goto L39;
        r1 = R.id.share_bubble;
        BubbleTextView r19 = (BubbleTextView) androidx.viewbinding.b.a(r22, R.id.share_bubble);
        if (r19 == null) goto L39;
        r1 = R.id.winStreakText;
        TextView r20 = (TextView) androidx.viewbinding.b.a(r22, R.id.winStreakText);
        if (r20 == null) goto L39;
        r1 = R.id.winStreakTextPoint;
        Space r21 = (Space) androidx.viewbinding.b.a(r22, R.id.winStreakTextPoint);
        if (r21 == null) goto L39;
        return new g((ConstraintLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_result_pk_event, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
