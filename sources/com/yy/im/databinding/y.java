package com.yy.im.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.rclayout.RCRelativeLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RCRelativeLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final CircleImageView l;

    @NonNull
    public final YYTextView m;

    private y(@NonNull YYFrameLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull RCRelativeLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull CircleImageView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull CircleImageView r11, @NonNull YYTextView r12) {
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
    public static y a(@NonNull View r15) {
        int r0 = R.id.gameBg;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.gameBg);
        if (r4 == null) goto L27;
        r0 = R.id.gameName;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.gameName);
        if (r5 == null) goto L27;
        r0 = R.id.gameResultAndScoreRoot;
        RCRelativeLayout r6 = (RCRelativeLayout) androidx.viewbinding.b.a(r15, R.id.gameResultAndScoreRoot);
        if (r6 == null) goto L27;
        r0 = R.id.gameState;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.gameState);
        if (r7 == null) goto L27;
        r0 = R.id.launchBattleBtn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.launchBattleBtn);
        if (r8 == null) goto L27;
        r0 = R.id.myselfAvatar;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.myselfAvatar);
        if (r9 == null) goto L27;
        r0 = R.id.myself_crown;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.myself_crown);
        if (r10 == null) goto L27;
        r0 = R.id.myselfScore;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.myselfScore);
        if (r11 == null) goto L27;
        r0 = R.id.scoreSplit;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.scoreSplit);
        if (r12 == null) goto L27;
        r0 = R.id.themselfAvatar;
        CircleImageView r13 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.themselfAvatar);
        if (r13 == null) goto L27;
        r0 = R.id.themselfScore;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.themselfScore);
        if (r14 == null) goto L27;
        return new y((YYFrameLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
